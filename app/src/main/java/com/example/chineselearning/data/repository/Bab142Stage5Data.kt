package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab142Stage5Part1Exercises = listOf(
    Exercise(
        id = "u142_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "小鸟自由地飞。",
        targetPinyin = "Xiǎoniǎo zìyóu de fēi.",
        targetTranslation = "Burung kecil terbang dengan bebas.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("自由:zìyóu", "小鸟:Xiǎoniǎo", "飞。:fēi.", "地:de"),
        correctAnswer = "小鸟,自由,地,飞。",
        audioToSpeak = "小鸟自由地飞。"
    ),
    Exercise(
        id = "u142_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "草地一片青绿。",
        targetPinyin = "Cǎodì yīpiàn qīng lǜ.",
        targetTranslation = "Padang rumput hijau segar.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("一片:yīpiàn", "青:qīng", "草地:Cǎodì", "绿。:lǜ."),
        correctAnswer = "草地,一片,青,绿。",
        audioToSpeak = "草地一片青绿。"
    ),
    Exercise(
        id = "u142_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "小鸟自由地飞。",
        targetPinyin = "Xiǎoniǎo zìyóu de fēi.",
        targetTranslation = "Burung kecil terbang dengan bebas.",
        sentenceWithBlank = "____ 自由 地 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("小鸟:Xiǎoniǎo", "飞。:fēi.", "自由:zìyóu", "地:de"),
        correctAnswer = "小鸟,飞。",
        audioToSpeak = "小鸟自由地飞。"
    ),
    Exercise(
        id = "u142_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "草地一片青绿。",
        targetPinyin = "Cǎodì yīpiàn qīng lǜ.",
        targetTranslation = "Padang rumput hijau segar.",
        sentenceWithBlank = "____ 一片 青 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("草地:Cǎodì", "绿。:lǜ.", "一片:yīpiàn", "青:qīng"),
        correctAnswer = "草地,绿。",
        audioToSpeak = "草地一片青绿。"
    ),
    Exercise(
        id = "u142_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "青",
        targetPinyin = "qīng",
        targetTranslation = "hijau muda, biru kehijauan",
        correctAnswer = "hijau muda, biru kehijauan",
        audioToSpeak = "青",
        pictureOptions = listOf(
            PictureOption("u142_s5_p1_opt1_1", "hijau muda, biru kehijauan", "", R.drawable.art_calendar_clock, true),
            PictureOption("u142_s5_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u142_s5_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u142_s5_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u142_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自由",
        targetPinyin = "zìyóu",
        targetTranslation = "bebas; kebebasan",
        correctAnswer = "bebas; kebebasan",
        audioToSpeak = "自由",
        pictureOptions = listOf(
            PictureOption("u142_s5_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u142_s5_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u142_s5_p1_opt2_1", "bebas; kebebasan", "", R.drawable.art_person_single, true),
            PictureOption("u142_s5_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u142_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出自",
        targetPinyin = "chūzì",
        targetTranslation = "berasal dari",
        correctAnswer = "berasal dari",
        audioToSpeak = "出自",
        pictureOptions = listOf(
            PictureOption("u142_s5_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u142_s5_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u142_s5_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u142_s5_p1_q3_pc1_opt2", "berasal dari", "", R.drawable.art_food_rice, true)
        )
    ),
    Exercise(
        id = "u142_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u142_s5_p1_m3_1", "青", "qīng", "hijau muda, biru kehijauan"),
            MatchPairItem("u142_s5_p1_m3_2", "自由", "zìyóu", "bebas; kebebasan"),
            MatchPairItem("u142_s5_p1_m3_3", "出自", "chūzì", "berasal dari")
        )
    ),

    Exercise(
        id = "u142_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hijau muda, biru kehijauan",
        sentenceWithBlank = "青 (________)",
        targetHanzi = "青",
        targetPinyin = "qīng",
        correctAnswer = "qing",
        keyboardKeys = listOf("q", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "青"
    ),

    Exercise(
        id = "u142_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bebas; kebebasan",
        sentenceWithBlank = "自由 (________)",
        targetHanzi = "自由",
        targetPinyin = "zìyóu",
        correctAnswer = "ziyou",
        keyboardKeys = listOf("z", "i", "y", "o", "u", "a", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "自由"
    ),

    Exercise(
        id = "u142_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小鸟 自由 地 飞。",
        targetPinyin = "Xiǎoniǎo zìyóu de fēi.",
        targetTranslation = "Burung kecil terbang dengan bebas.",
        correctAnswer = "Burung kecil terbang dengan bebas.",
        audioToSpeak = "小鸟自由地飞。",
        options = listOf(
            "Burung kecil terbang dengan bebas.",
            "Kota ini memiliki keindahan yang unik.",
            "Ponsel baru fungsinya sangat banyak.",
            "Kakak perempuan sangat terampil."
        )
    ),

    Exercise(
        id = "u142_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "草地 一片 青 绿。",
        targetPinyin = "Cǎodì yīpiàn qīng lǜ.",
        targetTranslation = "Padang rumput hijau segar.",
        correctAnswer = "Padang rumput hijau segar.",
        illustrationRes = 0,
        audioToSpeak = "草地一片青绿。",
        options = listOf(
            "Padang rumput hijau segar.",
            "Lukisan ini berasal dari karya seorang guru.",
            "Kita semua menyukai hidup yang bebas.",
            "Kami kembali ke sekolah malam hari."
        )
    ),

    Exercise(
        id = "u142_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Burung kecil terbang dengan bebas.",
        targetHanzi = "小鸟 自由 地 飞。",
        targetPinyin = "Xiǎoniǎo zìyóu de fēi.",
        wordChips = listOf("自由:zìyóu", "小鸟:Xiǎoniǎo", "飞。:fēi.", "地:de"),
        correctAnswer = "小鸟,自由,地,飞。",
        illustrationRes = 0,
        audioToSpeak = "小鸟自由地飞。"
    ),

    Exercise(
        id = "u142_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Padang rumput hijau segar.",
        targetHanzi = "草地 一片 青 绿。",
        targetPinyin = "Cǎodì yīpiàn qīng lǜ.",
        wordChips = listOf("一片:yīpiàn", "青:qīng", "草地:Cǎodì", "绿。:lǜ."),
        correctAnswer = "草地,一片,青,绿。",
        audioToSpeak = "草地一片青绿。"
    )
)

val bab142Stage5Part2Exercises = listOf(
    Exercise(
        id = "u142_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自由",
        targetPinyin = "zìyóu",
        targetTranslation = "bebas; kebebasan",
        correctAnswer = "bebas; kebebasan",
        audioToSpeak = "自由",
        pictureOptions = listOf(
            PictureOption("u142_s5_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u142_s5_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u142_s5_p2_opt1_1", "bebas; kebebasan", "", R.drawable.art_person_single, true),
            PictureOption("u142_s5_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u142_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出自",
        targetPinyin = "chūzì",
        targetTranslation = "berasal dari",
        correctAnswer = "berasal dari",
        audioToSpeak = "出自",
        pictureOptions = listOf(
            PictureOption("u142_s5_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u142_s5_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u142_s5_p2_opt2_1", "berasal dari", "", R.drawable.art_food_rice, true),
            PictureOption("u142_s5_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u142_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "青",
        targetPinyin = "qīng",
        targetTranslation = "hijau muda, biru kehijauan",
        correctAnswer = "hijau muda, biru kehijauan",
        audioToSpeak = "青",
        pictureOptions = listOf(
            PictureOption("u142_s5_p2_q3_pc1_opt4", "hijau muda, biru kehijauan", "", R.drawable.art_calendar_clock, true),
            PictureOption("u142_s5_p2_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u142_s5_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u142_s5_p2_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u142_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u142_s5_p2_m3_1", "青", "qīng", "hijau muda, biru kehijauan"),
            MatchPairItem("u142_s5_p2_m3_2", "自由", "zìyóu", "bebas; kebebasan"),
            MatchPairItem("u142_s5_p2_m3_3", "出自", "chūzì", "berasal dari")
        )
    ),

    Exercise(
        id = "u142_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bebas; kebebasan",
        sentenceWithBlank = "自由 (________)",
        targetHanzi = "自由",
        targetPinyin = "zìyóu",
        correctAnswer = "ziyou",
        keyboardKeys = listOf("z", "i", "y", "o", "u", "a", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "自由"
    ),

    Exercise(
        id = "u142_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berasal dari",
        sentenceWithBlank = "出自 (________)",
        targetHanzi = "出自",
        targetPinyin = "chūzì",
        correctAnswer = "chuzi",
        keyboardKeys = listOf("c", "h", "u", "z", "i", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "出自"
    ),

    Exercise(
        id = "u142_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这幅 画 出自 一位 老师 之手。",
        targetPinyin = "Zhèfú huà chūzì yīwèi lǎoshī zhīshǒu.",
        targetTranslation = "Lukisan ini berasal dari karya seorang guru.",
        correctAnswer = "Lukisan ini berasal dari karya seorang guru.",
        audioToSpeak = "这幅画出自一位老师之手。",
        options = listOf(
            "Lukisan ini berasal dari karya seorang guru.",
            "Ponsel baru fungsinya sangat banyak.",
            "Kakak perempuan sangat terampil.",
            "Setiap tahap perlu diperiksa dengan teliti."
        )
    ),

    Exercise(
        id = "u142_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 都 喜欢 自由 的 生活。",
        targetPinyin = "Wǒmen dōu xǐhuan zìyóu de shēnghuó.",
        targetTranslation = "Kita semua menyukai hidup yang bebas.",
        correctAnswer = "Kita semua menyukai hidup yang bebas.",
        illustrationRes = 0,
        audioToSpeak = "我们都喜欢自由的生活。",
        options = listOf(
            "Kita semua menyukai hidup yang bebas.",
            "Lukisan ini berasal dari karya seorang guru.",
            "Kami kembali ke sekolah malam hari.",
            "Semua orang kembali ke tempat duduk masing-masing."
        )
    ),

    Exercise(
        id = "u142_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lukisan ini berasal dari karya seorang guru.",
        targetHanzi = "这幅 画 出自 一位 老师 之手。",
        targetPinyin = "Zhèfú huà chūzì yīwèi lǎoshī zhīshǒu.",
        wordChips = listOf("一位:yīwèi", "之手。:zhīshǒu.", "这幅:Zhèfú", "老师:lǎoshī", "画:huà", "出自:chūzì"),
        correctAnswer = "这幅,画,出自,一位,老师,之手。",
        illustrationRes = 0,
        audioToSpeak = "这幅画出自一位老师之手。"
    ),

    Exercise(
        id = "u142_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita semua menyukai hidup yang bebas.",
        targetHanzi = "我们 都 喜欢 自由 的 生活。",
        targetPinyin = "Wǒmen dōu xǐhuan zìyóu de shēnghuó.",
        wordChips = listOf("的:de", "都:dōu", "我们:Wǒmen", "生活。:shēnghuó.", "喜欢:xǐhuan", "自由:zìyóu"),
        correctAnswer = "我们,都,喜欢,自由,的,生活。",
        audioToSpeak = "我们都喜欢自由的生活。"
    )
)
