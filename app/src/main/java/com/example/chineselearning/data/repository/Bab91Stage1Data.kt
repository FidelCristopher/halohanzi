package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab91Stage1Part1Exercises = listOf(
    Exercise(
        id = "u91_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "妈妈喜欢看电视剧。",
        targetPinyin = "Māma xǐhuan kàn diànshìjù.",
        targetTranslation = "Ibu suka menonton serial TV.",
        dialogueSpeakerText = "我们去看话剧。",
        dialogueSpeakerPinyin = "Wǒmen qù kàn huàjù.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("电视剧。:diànshìjù.", "看:kàn", "妈妈:Māma", "喜欢:xǐhuan"),
        correctAnswer = "妈妈,喜欢,看,电视剧。",
        audioToSpeak = "妈妈喜欢看电视剧。"
    ),
    Exercise(
        id = "u91_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们去看话剧。",
        targetPinyin = "Wǒmen qù kàn huàjù.",
        targetTranslation = "Kami pergi menonton drama panggung.",
        dialogueSpeakerText = "妈妈喜欢看电视剧。",
        dialogueSpeakerPinyin = "Māma xǐhuan kàn diànshìjù.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我们:Wǒmen", "看:kàn", "去:qù", "话剧。:huàjù."),
        correctAnswer = "我们,去,看,话剧。",
        audioToSpeak = "我们去看话剧。"
    ),
    Exercise(
        id = "u91_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "妈妈喜欢看电视剧。",
        targetPinyin = "Māma xǐhuan kàn diànshìjù.",
        targetTranslation = "Ibu suka menonton serial TV.",
        sentenceWithBlank = "____ 喜欢 看 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("妈妈:Māma", "电视剧。:diànshìjù.", "看:kàn", "喜欢:xǐhuan"),
        correctAnswer = "妈妈,电视剧。",
        audioToSpeak = "妈妈喜欢看电视剧。"
    ),
    Exercise(
        id = "u91_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们去看话剧。",
        targetPinyin = "Wǒmen qù kàn huàjù.",
        targetTranslation = "Kami pergi menonton drama panggung.",
        sentenceWithBlank = "____ 去 看 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "话剧。:huàjù.", "看:kàn", "去:qù"),
        correctAnswer = "我们,话剧。",
        audioToSpeak = "我们去看话剧。"
    ),
    Exercise(
        id = "u91_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电视剧",
        targetPinyin = "diànshìjù",
        targetTranslation = "Serial TV / drama TV",
        correctAnswer = "Serial TV / drama TV",
        audioToSpeak = "电视剧",
        pictureOptions = listOf(
            PictureOption("u91_s1_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u91_s1_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u91_s1_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u91_s1_p1_opt1_1", "Serial TV / drama TV", "", R.drawable.art_hobby_painting, true)
        )
    ),

    Exercise(
        id = "u91_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "话剧",
        targetPinyin = "huàjù",
        targetTranslation = "Drama panggung / teater",
        correctAnswer = "Drama panggung / teater",
        audioToSpeak = "话剧",
        pictureOptions = listOf(
            PictureOption("u91_s1_p1_opt2_1", "Drama panggung / teater", "", R.drawable.art_art_actor, true),
            PictureOption("u91_s1_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u91_s1_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u91_s1_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u91_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "京剧",
        targetPinyin = "jīngjù",
        targetTranslation = "Opera Peking",
        correctAnswer = "Opera Peking",
        audioToSpeak = "京剧",
        pictureOptions = listOf(
            PictureOption("u91_s1_p1_q3_pc1_opt2", "Opera Peking", "", R.drawable.art_art_actor, true),
            PictureOption("u91_s1_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u91_s1_p1_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u91_s1_p1_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u91_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u91_s1_p1_m3_1", "电视剧", "diànshìjù", "Serial TV / drama TV"),
            MatchPairItem("u91_s1_p1_m3_2", "话剧", "huàjù", "Drama panggung / teater"),
            MatchPairItem("u91_s1_p1_m3_3", "京剧", "jīngjù", "Opera Peking")
        )
    ),

    Exercise(
        id = "u91_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Serial TV / drama TV",
        sentenceWithBlank = "电视剧 (________)",
        targetHanzi = "电视剧",
        targetPinyin = "diànshìjù",
        correctAnswer = "dianshiju",
        keyboardKeys = listOf("d", "i", "a", "n", "s", "h", "j", "u", "e", "o", "g", "t"),
        audioToSpeak = "电视剧"
    ),

    Exercise(
        id = "u91_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Drama panggung / teater",
        sentenceWithBlank = "话剧 (________)",
        targetHanzi = "话剧",
        targetPinyin = "huàjù",
        correctAnswer = "huaju",
        keyboardKeys = listOf("h", "u", "a", "j", "e", "i", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "话剧"
    ),

    Exercise(
        id = "u91_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 喜欢 看 电视剧。",
        targetPinyin = "Māma xǐhuan kàn diànshìjù.",
        targetTranslation = "Ibu suka menonton serial TV.",
        correctAnswer = "Ibu suka menonton serial TV.",
        audioToSpeak = "妈妈喜欢看电视剧。",
        options = listOf(
            "Ibu suka menonton serial TV.",
            "Dia berakting dengan sangat baik.",
            "Malam ini ada pertunjukan.",
            "Kakak laki-laki tampil menyanyi lagu baru di sana."
        )
    ),

    Exercise(
        id = "u91_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 去 看 话剧。",
        targetPinyin = "Wǒmen qù kàn huàjù.",
        targetTranslation = "Kami pergi menonton drama panggung.",
        correctAnswer = "Kami pergi menonton drama panggung.",
        illustrationRes = 0,
        audioToSpeak = "我们去看话剧。",
        options = listOf(
            "Kami pergi menonton drama panggung.",
            "Kakak laki-laki tampil menyanyi lagu baru di sana.",
            "Pertunjukan hari ini sungguh luar biasa!",
            "Adik perempuan sedang belajar piano."
        )
    ),

    Exercise(
        id = "u91_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu suka menonton serial TV.",
        targetHanzi = "妈妈 喜欢 看 电视剧。",
        targetPinyin = "Māma xǐhuan kàn diànshìjù.",
        wordChips = listOf("电视剧。:diànshìjù.", "看:kàn", "妈妈:Māma", "喜欢:xǐhuan"),
        correctAnswer = "妈妈,喜欢,看,电视剧。",
        illustrationRes = 0,
        audioToSpeak = "妈妈喜欢看电视剧。"
    ),

    Exercise(
        id = "u91_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami pergi menonton drama panggung.",
        targetHanzi = "我们 去 看 话剧。",
        targetPinyin = "Wǒmen qù kàn huàjù.",
        wordChips = listOf("我们:Wǒmen", "看:kàn", "去:qù", "话剧。:huàjù."),
        correctAnswer = "我们,去,看,话剧。",
        audioToSpeak = "我们去看话剧。"
    )
)

val bab91Stage1Part2Exercises = listOf(
    Exercise(
        id = "u91_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "话剧",
        targetPinyin = "huàjù",
        targetTranslation = "Drama panggung / teater",
        correctAnswer = "Drama panggung / teater",
        audioToSpeak = "话剧",
        pictureOptions = listOf(
            PictureOption("u91_s1_p2_opt1_1", "Drama panggung / teater", "", R.drawable.art_art_actor, true),
            PictureOption("u91_s1_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u91_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u91_s1_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u91_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "京剧",
        targetPinyin = "jīngjù",
        targetTranslation = "Opera Peking",
        correctAnswer = "Opera Peking",
        audioToSpeak = "京剧",
        pictureOptions = listOf(
            PictureOption("u91_s1_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u91_s1_p2_opt2_1", "Opera Peking", "", R.drawable.art_art_actor, true),
            PictureOption("u91_s1_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u91_s1_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u91_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电视剧",
        targetPinyin = "diànshìjù",
        targetTranslation = "Serial TV / drama TV",
        correctAnswer = "Serial TV / drama TV",
        audioToSpeak = "电视剧",
        pictureOptions = listOf(
            PictureOption("u91_s1_p2_q3_pc1_opt2", "Serial TV / drama TV", "", R.drawable.art_hobby_painting, true),
            PictureOption("u91_s1_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u91_s1_p2_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u91_s1_p2_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u91_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u91_s1_p2_m3_1", "电视剧", "diànshìjù", "Serial TV / drama TV"),
            MatchPairItem("u91_s1_p2_m3_2", "话剧", "huàjù", "Drama panggung / teater"),
            MatchPairItem("u91_s1_p2_m3_3", "京剧", "jīngjù", "Opera Peking")
        )
    ),

    Exercise(
        id = "u91_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Drama panggung / teater",
        sentenceWithBlank = "话剧 (________)",
        targetHanzi = "话剧",
        targetPinyin = "huàjù",
        correctAnswer = "huaju",
        keyboardKeys = listOf("h", "u", "a", "j", "e", "i", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "话剧"
    ),

    Exercise(
        id = "u91_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Opera Peking",
        sentenceWithBlank = "京剧 (________)",
        targetHanzi = "京剧",
        targetPinyin = "jīngjù",
        correctAnswer = "jingju",
        keyboardKeys = listOf("j", "i", "n", "g", "u", "a", "e", "o", "h", "s", "t", "l"),
        audioToSpeak = "京剧"
    ),

    Exercise(
        id = "u91_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爷爷 每天 都 看 京剧。",
        targetPinyin = "Yéye měitiān dōu kàn jīngjù.",
        targetTranslation = "Kakek setiap hari menonton Opera Peking.",
        correctAnswer = "Kakek setiap hari menonton Opera Peking.",
        audioToSpeak = "爷爷每天都看京剧。",
        options = listOf(
            "Kakek setiap hari menonton Opera Peking.",
            "Malam ini ada pertunjukan.",
            "Kakak laki-laki tampil menyanyi lagu baru di sana.",
            "Pertunjukan hari ini sungguh luar biasa!"
        )
    ),

    Exercise(
        id = "u91_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 个 电视剧 很 有意思。",
        targetPinyin = "Zhè ge diànshìjù hěn yǒuyìsi.",
        targetTranslation = "Serial TV ini sangat menarik.",
        correctAnswer = "Serial TV ini sangat menarik.",
        illustrationRes = 0,
        audioToSpeak = "这个电视剧很有意思。",
        options = listOf(
            "Serial TV ini sangat menarik.",
            "Pertunjukan hari ini sungguh luar biasa!",
            "Adik perempuan sedang belajar piano.",
            "Suara nyanyiannya sangat merdu."
        )
    ),

    Exercise(
        id = "u91_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakek setiap hari menonton Opera Peking.",
        targetHanzi = "爷爷 每天 都 看 京剧。",
        targetPinyin = "Yéye měitiān dōu kàn jīngjù.",
        wordChips = listOf("看:kàn", "京剧。:jīngjù.", "爷爷:Yéye", "每天:měitiān", "都:dōu"),
        correctAnswer = "爷爷,每天,都,看,京剧。",
        illustrationRes = 0,
        audioToSpeak = "爷爷每天都看京剧。"
    ),

    Exercise(
        id = "u91_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Serial TV ini sangat menarik.",
        targetHanzi = "这 个 电视剧 很 有意思。",
        targetPinyin = "Zhè ge diànshìjù hěn yǒuyìsi.",
        wordChips = listOf("个:ge", "很:hěn", "有意思。:yǒuyìsi.", "电视剧:diànshìjù", "这:Zhè"),
        correctAnswer = "这,个,电视剧,很,有意思。",
        audioToSpeak = "这个电视剧很有意思。"
    )
)
