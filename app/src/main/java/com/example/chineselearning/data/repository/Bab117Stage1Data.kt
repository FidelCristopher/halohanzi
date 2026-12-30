package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab117Stage1Part1Exercises = listOf(
    Exercise(
        id = "u117_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这条被子很暖和。",
        targetPinyin = "Zhè tiáo bèizi hěn nuǎnhuo.",
        targetTranslation = "Selimut ini sangat hangat.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("被子:bèizi", "暖和。:nuǎnhuo.", "条:tiáo", "很:hěn", "这:Zhè"),
        correctAnswer = "这,条,被子,很,暖和。",
        audioToSpeak = "这条被子很暖和。"
    ),
    Exercise(
        id = "u117_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请打开那个台灯。",
        targetPinyin = "Qǐng dǎkāi nàge táidēng.",
        targetTranslation = "Tolong nyalakan lampu meja itu.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("打开:dǎkāi", "台灯。:táidēng.", "请:Qǐng", "那个:nàge"),
        correctAnswer = "请,打开,那个,台灯。",
        audioToSpeak = "请打开那个台灯。"
    ),
    Exercise(
        id = "u117_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这条被子很暖和。",
        targetPinyin = "Zhè tiáo bèizi hěn nuǎnhuo.",
        targetTranslation = "Selimut ini sangat hangat.",
        sentenceWithBlank = "____ 条 被子 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "暖和。:nuǎnhuo.", "被子:bèizi", "条:tiáo"),
        correctAnswer = "这,暖和。",
        audioToSpeak = "这条被子很暖和。"
    ),
    Exercise(
        id = "u117_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请打开那个台灯。",
        targetPinyin = "Qǐng dǎkāi nàge táidēng.",
        targetTranslation = "Tolong nyalakan lampu meja itu.",
        sentenceWithBlank = "____ 打开 那个 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "台灯。:táidēng.", "打开:dǎkāi", "那个:nàge"),
        correctAnswer = "请,台灯。",
        audioToSpeak = "请打开那个台灯。"
    ),
    Exercise(
        id = "u117_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "被子",
        targetPinyin = "bèizi",
        targetTranslation = "Selimut",
        correctAnswer = "Selimut",
        audioToSpeak = "被子",
        pictureOptions = listOf(
            PictureOption("u117_s1_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u117_s1_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u117_s1_p1_opt1_1", "Selimut", "", R.drawable.art_child_boy, true),
            PictureOption("u117_s1_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u117_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "床单",
        targetPinyin = "chuángdān",
        targetTranslation = "Sprei",
        correctAnswer = "Sprei",
        audioToSpeak = "床单",
        pictureOptions = listOf(
            PictureOption("u117_s1_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u117_s1_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u117_s1_p1_opt2_1", "Sprei", "", R.drawable.art_edu_notebook, true),
            PictureOption("u117_s1_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u117_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "台灯",
        targetPinyin = "táidēng",
        targetTranslation = "Lampu meja",
        correctAnswer = "Lampu meja",
        audioToSpeak = "台灯",
        pictureOptions = listOf(
            PictureOption("u117_s1_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u117_s1_p1_q3_pc1_opt4", "Lampu meja", "", R.drawable.art_fam_table, true),
            PictureOption("u117_s1_p1_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u117_s1_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u117_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u117_s1_p1_m3_1", "被子", "bèizi", "Selimut"),
            MatchPairItem("u117_s1_p1_m3_2", "床单", "chuángdān", "Sprei"),
            MatchPairItem("u117_s1_p1_m3_3", "台灯", "táidēng", "Lampu meja")
        )
    ),

    Exercise(
        id = "u117_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Selimut",
        sentenceWithBlank = "被子 (________)",
        targetHanzi = "被子",
        targetPinyin = "bèizi",
        correctAnswer = "beizi",
        keyboardKeys = listOf("b", "e", "i", "z", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "被子"
    ),

    Exercise(
        id = "u117_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sprei",
        sentenceWithBlank = "床单 (________)",
        targetHanzi = "床单",
        targetPinyin = "chuángdān",
        correctAnswer = "chuangdan",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "g", "d", "e", "i", "o", "s", "t"),
        audioToSpeak = "床单"
    ),

    Exercise(
        id = "u117_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 条 被子 很 暖和。",
        targetPinyin = "Zhè tiáo bèizi hěn nuǎnhuo.",
        targetTranslation = "Selimut ini sangat hangat.",
        correctAnswer = "Selimut ini sangat hangat.",
        audioToSpeak = "这条被子很暖和。",
        options = listOf(
            "Selimut ini sangat hangat.",
            "Saya sangat suka makan hotpot.",
            "Panci ini sangat besar.",
            "Makan hotpot bersama teman saat musim dingin sungguh menyenangkan."
        )
    ),

    Exercise(
        id = "u117_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 打开 那个 台灯。",
        targetPinyin = "Qǐng dǎkāi nàge táidēng.",
        targetTranslation = "Tolong nyalakan lampu meja itu.",
        correctAnswer = "Tolong nyalakan lampu meja itu.",
        illustrationRes = 0,
        audioToSpeak = "请打开那个台灯。",
        options = listOf(
            "Tolong nyalakan lampu meja itu.",
            "Makan hotpot bersama teman saat musim dingin sungguh menyenangkan.",
            "Dia mencuci banyak buah menggunakan baskom.",
            "Di rumah ada banyak peralatan listrik."
        )
    ),

    Exercise(
        id = "u117_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selimut ini sangat hangat.",
        targetHanzi = "这 条 被子 很 暖和。",
        targetPinyin = "Zhè tiáo bèizi hěn nuǎnhuo.",
        wordChips = listOf("被子:bèizi", "暖和。:nuǎnhuo.", "条:tiáo", "很:hěn", "这:Zhè"),
        correctAnswer = "这,条,被子,很,暖和。",
        illustrationRes = 0,
        audioToSpeak = "这条被子很暖和。"
    ),

    Exercise(
        id = "u117_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong nyalakan lampu meja itu.",
        targetHanzi = "请 打开 那个 台灯。",
        targetPinyin = "Qǐng dǎkāi nàge táidēng.",
        wordChips = listOf("打开:dǎkāi", "台灯。:táidēng.", "请:Qǐng", "那个:nàge"),
        correctAnswer = "请,打开,那个,台灯。",
        audioToSpeak = "请打开那个台灯。"
    )
)

val bab117Stage1Part2Exercises = listOf(
    Exercise(
        id = "u117_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "床单",
        targetPinyin = "chuángdān",
        targetTranslation = "Sprei",
        correctAnswer = "Sprei",
        audioToSpeak = "床单",
        pictureOptions = listOf(
            PictureOption("u117_s1_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u117_s1_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u117_s1_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u117_s1_p2_opt1_1", "Sprei", "", R.drawable.art_edu_notebook, true)
        )
    ),

    Exercise(
        id = "u117_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "台灯",
        targetPinyin = "táidēng",
        targetTranslation = "Lampu meja",
        correctAnswer = "Lampu meja",
        audioToSpeak = "台灯",
        pictureOptions = listOf(
            PictureOption("u117_s1_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u117_s1_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u117_s1_p2_opt2_1", "Lampu meja", "", R.drawable.art_fam_table, true),
            PictureOption("u117_s1_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u117_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "被子",
        targetPinyin = "bèizi",
        targetTranslation = "Selimut",
        correctAnswer = "Selimut",
        audioToSpeak = "被子",
        pictureOptions = listOf(
            PictureOption("u117_s1_p2_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u117_s1_p2_q3_pc1_opt2", "Selimut", "", R.drawable.art_child_boy, true),
            PictureOption("u117_s1_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u117_s1_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u117_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u117_s1_p2_m3_1", "被子", "bèizi", "Selimut"),
            MatchPairItem("u117_s1_p2_m3_2", "床单", "chuángdān", "Sprei"),
            MatchPairItem("u117_s1_p2_m3_3", "台灯", "táidēng", "Lampu meja")
        )
    ),

    Exercise(
        id = "u117_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sprei",
        sentenceWithBlank = "床单 (________)",
        targetHanzi = "床单",
        targetPinyin = "chuángdān",
        correctAnswer = "chuangdan",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "g", "d", "e", "i", "o", "s", "t"),
        audioToSpeak = "床单"
    ),

    Exercise(
        id = "u117_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Lampu meja",
        sentenceWithBlank = "台灯 (________)",
        targetHanzi = "台灯",
        targetPinyin = "táidēng",
        correctAnswer = "taideng",
        keyboardKeys = listOf("t", "a", "i", "d", "e", "n", "g", "o", "u", "h", "s", "l"),
        audioToSpeak = "台灯"
    ),

    Exercise(
        id = "u117_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 今天 换 了 新 床单。",
        targetPinyin = "Māma jīntiān huàn le xīn chuángdān.",
        targetTranslation = "Ibu hari ini mengganti sprei baru.",
        correctAnswer = "Ibu hari ini mengganti sprei baru.",
        audioToSpeak = "妈妈今天换了新床单。",
        options = listOf(
            "Ibu hari ini mengganti sprei baru.",
            "Panci ini sangat besar.",
            "Makan hotpot bersama teman saat musim dingin sungguh menyenangkan.",
            "Dia mencuci banyak buah menggunakan baskom."
        )
    ),

    Exercise(
        id = "u117_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 晚上 在 台灯 下 看书。",
        targetPinyin = "Wǒ wǎnshang zài táidēng xià kànshū.",
        targetTranslation = "Saya membaca buku di bawah lampu meja pada malam hari.",
        correctAnswer = "Saya membaca buku di bawah lampu meja pada malam hari.",
        illustrationRes = 0,
        audioToSpeak = "我晚上在台灯下看书。",
        options = listOf(
            "Saya membaca buku di bawah lampu meja pada malam hari.",
            "Dia mencuci banyak buah menggunakan baskom.",
            "Di rumah ada banyak peralatan listrik.",
            "Nenek sedang menonton berita di TV."
        )
    ),

    Exercise(
        id = "u117_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu hari ini mengganti sprei baru.",
        targetHanzi = "妈妈 今天 换 了 新 床单。",
        targetPinyin = "Māma jīntiān huàn le xīn chuángdān.",
        wordChips = listOf("了:le", "今天:jīntiān", "床单。:chuángdān.", "换:huàn", "妈妈:Māma", "新:xīn"),
        correctAnswer = "妈妈,今天,换,了,新,床单。",
        illustrationRes = 0,
        audioToSpeak = "妈妈今天换了新床单。"
    ),

    Exercise(
        id = "u117_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya membaca buku di bawah lampu meja pada malam hari.",
        targetHanzi = "我 晚上 在 台灯 下 看书。",
        targetPinyin = "Wǒ wǎnshang zài táidēng xià kànshū.",
        wordChips = listOf("下:xià", "晚上:wǎnshang", "我:Wǒ", "台灯:táidēng", "在:zài", "看书。:kànshū."),
        correctAnswer = "我,晚上,在,台灯,下,看书。",
        audioToSpeak = "我晚上在台灯下看书。"
    )
)
