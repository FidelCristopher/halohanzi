package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab88Stage3Part1Exercises = listOf(
    Exercise(
        id = "u88_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们一起吃烤肉。",
        targetPinyin = "Wǒmen yìqǐ chī kǎo ròu.",
        targetTranslation = "Kami makan daging panggang bersama.",
        dialogueSpeakerText = "这块肉还是生的。",
        dialogueSpeakerPinyin = "Zhèkuài ròu hái shì shēngde.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("肉。:ròu.", "我们:Wǒmen", "烤:kǎo", "吃:chī", "一起:yìqǐ"),
        correctAnswer = "我们,一起,吃,烤,肉。",
        audioToSpeak = "我们一起吃烤肉。"
    ),
    Exercise(
        id = "u88_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这块肉还是生的。",
        targetPinyin = "Zhèkuài ròu hái shì shēngde.",
        targetTranslation = "Potongan daging ini masih mentah.",
        dialogueSpeakerText = "我们一起吃烤肉。",
        dialogueSpeakerPinyin = "Wǒmen yìqǐ chī kǎo ròu.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("肉:ròu", "是:shì", "还:hái", "生的。:shēngde.", "这块:Zhèkuài"),
        correctAnswer = "这块,肉,还,是,生的。",
        audioToSpeak = "这块肉还是生的。"
    ),
    Exercise(
        id = "u88_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们一起吃烤肉。",
        targetPinyin = "Wǒmen yìqǐ chī kǎo ròu.",
        targetTranslation = "Kami makan daging panggang bersama.",
        sentenceWithBlank = "____ 一起 吃 烤 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "肉。:ròu.", "烤:kǎo", "吃:chī"),
        correctAnswer = "我们,肉。",
        audioToSpeak = "我们一起吃烤肉。"
    ),
    Exercise(
        id = "u88_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这块肉还是生的。",
        targetPinyin = "Zhèkuài ròu hái shì shēngde.",
        targetTranslation = "Potongan daging ini masih mentah.",
        sentenceWithBlank = "____ 肉 还 是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这块:Zhèkuài", "生的。:shēngde.", "肉:ròu", "是:shì"),
        correctAnswer = "这块,生的。",
        audioToSpeak = "这块肉还是生的。"
    ),
    Exercise(
        id = "u88_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "烤",
        targetPinyin = "kǎo",
        targetTranslation = "Memanggang",
        correctAnswer = "Memanggang",
        audioToSpeak = "烤",
        pictureOptions = listOf(
            PictureOption("u88_s3_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u88_s3_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u88_s3_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u88_s3_p1_opt1_1", "Memanggang", "", R.drawable.art_rel_couple, true)
        )
    ),

    Exercise(
        id = "u88_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生",
        targetPinyin = "shēng",
        targetTranslation = "Mentah / segar",
        correctAnswer = "Mentah / segar",
        audioToSpeak = "生",
        pictureOptions = listOf(
            PictureOption("u88_s3_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u88_s3_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u88_s3_p1_opt2_1", "Mentah / segar", "", R.drawable.art_person_murid, true),
            PictureOption("u88_s3_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u88_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "葡萄酒",
        targetPinyin = "pútaojiǔ",
        targetTranslation = "Minuman anggur",
        correctAnswer = "Minuman anggur",
        audioToSpeak = "葡萄酒",
        pictureOptions = listOf(
            PictureOption("u88_s3_p1_q3_pc1_opt1", "Minuman anggur", "", R.drawable.art_food_tea, true),
            PictureOption("u88_s3_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u88_s3_p1_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u88_s3_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u88_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u88_s3_p1_m3_1", "烤", "kǎo", "Memanggang"),
            MatchPairItem("u88_s3_p1_m3_2", "生", "shēng", "Mentah / segar"),
            MatchPairItem("u88_s3_p1_m3_3", "葡萄酒", "pútaojiǔ", "Minuman anggur")
        )
    ),

    Exercise(
        id = "u88_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memanggang",
        sentenceWithBlank = "烤 (________)",
        targetHanzi = "烤",
        targetPinyin = "kǎo",
        correctAnswer = "kao",
        keyboardKeys = listOf("k", "a", "o", "e", "i", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "烤"
    ),

    Exercise(
        id = "u88_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mentah / segar",
        sentenceWithBlank = "生 (________)",
        targetHanzi = "生",
        targetPinyin = "shēng",
        correctAnswer = "sheng",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "a", "i", "o", "u", "t", "l", "m"),
        audioToSpeak = "生"
    ),

    Exercise(
        id = "u88_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 一起 吃 烤 肉。",
        targetPinyin = "Wǒmen yìqǐ chī kǎo ròu.",
        targetTranslation = "Kami makan daging panggang bersama.",
        correctAnswer = "Kami makan daging panggang bersama.",
        audioToSpeak = "我们一起吃烤肉。",
        options = listOf(
            "Kami makan daging panggang bersama.",
            "Saya membeli beberapa tomat segar.",
            "Potongan daging ini masih mentah.",
            "Ayah suka minum anggur merah."
        )
    ),

    Exercise(
        id = "u88_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这块 肉 还 是 生的。",
        targetPinyin = "Zhèkuài ròu hái shì shēngde.",
        targetTranslation = "Potongan daging ini masih mentah.",
        correctAnswer = "Potongan daging ini masih mentah.",
        illustrationRes = 0,
        audioToSpeak = "这块肉还是生的。",
        options = listOf(
            "Potongan daging ini masih mentah.",
            "Masakan ini rasanya sangat enak.",
            "Nasinya sungguh harum!",
            "Saya paling suka kue rasa stroberi."
        )
    ),

    Exercise(
        id = "u88_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami makan daging panggang bersama.",
        targetHanzi = "我们 一起 吃 烤 肉。",
        targetPinyin = "Wǒmen yìqǐ chī kǎo ròu.",
        wordChips = listOf("肉。:ròu.", "我们:Wǒmen", "烤:kǎo", "吃:chī", "一起:yìqǐ"),
        correctAnswer = "我们,一起,吃,烤,肉。",
        illustrationRes = 0,
        audioToSpeak = "我们一起吃烤肉。"
    ),

    Exercise(
        id = "u88_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Potongan daging ini masih mentah.",
        targetHanzi = "这块 肉 还 是 生的。",
        targetPinyin = "Zhèkuài ròu hái shì shēngde.",
        wordChips = listOf("肉:ròu", "是:shì", "还:hái", "生的。:shēngde.", "这块:Zhèkuài"),
        correctAnswer = "这块,肉,还,是,生的。",
        audioToSpeak = "这块肉还是生的。"
    )
)

val bab88Stage3Part2Exercises = listOf(
    Exercise(
        id = "u88_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生",
        targetPinyin = "shēng",
        targetTranslation = "Mentah / segar",
        correctAnswer = "Mentah / segar",
        audioToSpeak = "生",
        pictureOptions = listOf(
            PictureOption("u88_s3_p2_opt1_1", "Mentah / segar", "", R.drawable.art_person_murid, true),
            PictureOption("u88_s3_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u88_s3_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u88_s3_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u88_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "葡萄酒",
        targetPinyin = "pútaojiǔ",
        targetTranslation = "Minuman anggur",
        correctAnswer = "Minuman anggur",
        audioToSpeak = "葡萄酒",
        pictureOptions = listOf(
            PictureOption("u88_s3_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u88_s3_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u88_s3_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u88_s3_p2_opt2_1", "Minuman anggur", "", R.drawable.art_food_tea, true)
        )
    ),

    Exercise(
        id = "u88_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "烤",
        targetPinyin = "kǎo",
        targetTranslation = "Memanggang",
        correctAnswer = "Memanggang",
        audioToSpeak = "烤",
        pictureOptions = listOf(
            PictureOption("u88_s3_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u88_s3_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u88_s3_p2_q3_pc1_opt4", "Memanggang", "", R.drawable.art_rel_couple, true),
            PictureOption("u88_s3_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u88_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u88_s3_p2_m3_1", "烤", "kǎo", "Memanggang"),
            MatchPairItem("u88_s3_p2_m3_2", "生", "shēng", "Mentah / segar"),
            MatchPairItem("u88_s3_p2_m3_3", "葡萄酒", "pútaojiǔ", "Minuman anggur")
        )
    ),

    Exercise(
        id = "u88_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mentah / segar",
        sentenceWithBlank = "生 (________)",
        targetHanzi = "生",
        targetPinyin = "shēng",
        correctAnswer = "sheng",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "a", "i", "o", "u", "t", "l", "m"),
        audioToSpeak = "生"
    ),

    Exercise(
        id = "u88_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Minuman anggur",
        sentenceWithBlank = "葡萄酒 (________)",
        targetHanzi = "葡萄酒",
        targetPinyin = "pútaojiǔ",
        correctAnswer = "putaojiu",
        keyboardKeys = listOf("p", "u", "t", "a", "o", "j", "i", "e", "n", "g", "h", "s"),
        audioToSpeak = "葡萄酒"
    ),

    Exercise(
        id = "u88_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爸爸 喜欢 喝 红 葡萄酒。",
        targetPinyin = "Bàba xǐhuan hē hóng pútaojiǔ.",
        targetTranslation = "Ayah suka minum anggur merah.",
        correctAnswer = "Ayah suka minum anggur merah.",
        audioToSpeak = "爸爸喜欢喝红葡萄酒。",
        options = listOf(
            "Ayah suka minum anggur merah.",
            "Kami makan daging panggang bersama.",
            "Potongan daging ini masih mentah.",
            "Ibu sedang memanggang roti di dapur."
        )
    ),

    Exercise(
        id = "u88_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "妈妈 在 厨房 烤 面包。",
        targetPinyin = "Māma zài chúfáng kǎo miànbāo.",
        targetTranslation = "Ibu sedang memanggang roti di dapur.",
        correctAnswer = "Ibu sedang memanggang roti di dapur.",
        illustrationRes = 0,
        audioToSpeak = "妈妈在厨房烤面包。",
        options = listOf(
            "Ibu sedang memanggang roti di dapur.",
            "Nasinya sungguh harum!",
            "Saya paling suka kue rasa stroberi.",
            "Dari dapur tercium aroma harum."
        )
    ),

    Exercise(
        id = "u88_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ayah suka minum anggur merah.",
        targetHanzi = "爸爸 喜欢 喝 红 葡萄酒。",
        targetPinyin = "Bàba xǐhuan hē hóng pútaojiǔ.",
        wordChips = listOf("喝:hē", "红:hóng", "葡萄酒。:pútaojiǔ.", "爸爸:Bàba", "喜欢:xǐhuan"),
        correctAnswer = "爸爸,喜欢,喝,红,葡萄酒。",
        illustrationRes = 0,
        audioToSpeak = "爸爸喜欢喝红葡萄酒。"
    ),

    Exercise(
        id = "u88_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ibu sedang memanggang roti di dapur.",
        targetHanzi = "妈妈 在 厨房 烤 面包。",
        targetPinyin = "Māma zài chúfáng kǎo miànbāo.",
        wordChips = listOf("在:zài", "烤:kǎo", "厨房:chúfáng", "妈妈:Māma", "面包。:miànbāo."),
        correctAnswer = "妈妈,在,厨房,烤,面包。",
        audioToSpeak = "妈妈在厨房烤面包。"
    )
)
