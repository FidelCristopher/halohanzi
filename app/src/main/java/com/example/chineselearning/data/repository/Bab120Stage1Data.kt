package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab120Stage1Part1Exercises = listOf(
    Exercise(
        id = "u120_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这家服装店很大。",
        targetPinyin = "Zhèjiā fúzhuāng diàn hěn dà.",
        targetTranslation = "Toko pakaian ini sangat besar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("服装:fúzhuāng", "大。:dà.", "很:hěn", "这家:Zhèjiā", "店:diàn"),
        correctAnswer = "这家,服装,店,很,大。",
        audioToSpeak = "这家服装店很大。"
    ),
    Exercise(
        id = "u120_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "进门请换拖鞋。",
        targetPinyin = "Jìn mén qǐng huàn tuōxié.",
        targetTranslation = "Masuk pintu tolong ganti sandal rumah.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("换:huàn", "请:qǐng", "门:mén", "进:Jìn", "拖鞋。:tuōxié."),
        correctAnswer = "进,门,请,换,拖鞋。",
        audioToSpeak = "进门请换拖鞋。"
    ),
    Exercise(
        id = "u120_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这家服装店很大。",
        targetPinyin = "Zhèjiā fúzhuāng diàn hěn dà.",
        targetTranslation = "Toko pakaian ini sangat besar.",
        sentenceWithBlank = "____ 服装 店 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这家:Zhèjiā", "大。:dà.", "服装:fúzhuāng", "很:hěn"),
        correctAnswer = "这家,大。",
        audioToSpeak = "这家服装店很大。"
    ),
    Exercise(
        id = "u120_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "进门请换拖鞋。",
        targetPinyin = "Jìn mén qǐng huàn tuōxié.",
        targetTranslation = "Masuk pintu tolong ganti sandal rumah.",
        sentenceWithBlank = "____ 门 请 换 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("进:Jìn", "拖鞋。:tuōxié.", "换:huàn", "请:qǐng"),
        correctAnswer = "进,拖鞋。",
        audioToSpeak = "进门请换拖鞋。"
    ),
    Exercise(
        id = "u120_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "服装",
        targetPinyin = "fúzhuāng",
        targetTranslation = "Pakaian / busana",
        correctAnswer = "Pakaian / busana",
        audioToSpeak = "服装",
        pictureOptions = listOf(
            PictureOption("u120_s1_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u120_s1_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u120_s1_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u120_s1_p1_opt1_1", "Pakaian / busana", "", R.drawable.art_cloth_shirt, true)
        )
    ),

    Exercise(
        id = "u120_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打扮",
        targetPinyin = "dǎban",
        targetTranslation = "Berdandan / berhias",
        correctAnswer = "Berdandan / berhias",
        audioToSpeak = "打扮",
        pictureOptions = listOf(
            PictureOption("u120_s1_p1_opt2_1", "Berdandan / berhias", "", R.drawable.art_body_face, true),
            PictureOption("u120_s1_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u120_s1_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u120_s1_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u120_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拖鞋",
        targetPinyin = "tuōxié",
        targetTranslation = "Sandal rumah",
        correctAnswer = "Sandal rumah",
        audioToSpeak = "拖鞋",
        pictureOptions = listOf(
            PictureOption("u120_s1_p1_q3_pc1_opt3", "Sandal rumah", "", R.drawable.art_calendar_clock, true),
            PictureOption("u120_s1_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u120_s1_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u120_s1_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u120_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u120_s1_p1_m3_1", "服装", "fúzhuāng", "Pakaian / busana"),
            MatchPairItem("u120_s1_p1_m3_2", "打扮", "dǎban", "Berdandan / berhias"),
            MatchPairItem("u120_s1_p1_m3_3", "拖鞋", "tuōxié", "Sandal rumah")
        )
    ),

    Exercise(
        id = "u120_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pakaian / busana",
        sentenceWithBlank = "服装 (________)",
        targetHanzi = "服装",
        targetPinyin = "fúzhuāng",
        correctAnswer = "fuzhuang",
        keyboardKeys = listOf("f", "u", "z", "h", "a", "n", "g", "e", "i", "o", "s", "t"),
        audioToSpeak = "服装"
    ),

    Exercise(
        id = "u120_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berdandan / berhias",
        sentenceWithBlank = "打扮 (________)",
        targetHanzi = "打扮",
        targetPinyin = "dǎban",
        correctAnswer = "daban",
        keyboardKeys = listOf("d", "a", "b", "n", "e", "i", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "打扮"
    ),

    Exercise(
        id = "u120_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 服装 店 很 大。",
        targetPinyin = "Zhèjiā fúzhuāng diàn hěn dà.",
        targetTranslation = "Toko pakaian ini sangat besar.",
        correctAnswer = "Toko pakaian ini sangat besar.",
        audioToSpeak = "这家服装店很大。",
        options = listOf(
            "Toko pakaian ini sangat besar.",
            "Silakan hubungi nomor ini.",
            "Tolong bungkuskan makanan ini untuk saya.",
            "Saya mau mencari tahu cuaca besok."
        )
    ),

    Exercise(
        id = "u120_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "进 门 请 换 拖鞋。",
        targetPinyin = "Jìn mén qǐng huàn tuōxié.",
        targetTranslation = "Masuk pintu tolong ganti sandal rumah.",
        correctAnswer = "Masuk pintu tolong ganti sandal rumah.",
        illustrationRes = 0,
        audioToSpeak = "进门请换拖鞋。",
        options = listOf(
            "Masuk pintu tolong ganti sandal rumah.",
            "Saya mau mencari tahu cuaca besok.",
            "Jika ada masalah bisa menelepon kapan saja.",
            "Jangan menyela pembicaraan orang lain."
        )
    ),

    Exercise(
        id = "u120_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Toko pakaian ini sangat besar.",
        targetHanzi = "这家 服装 店 很 大。",
        targetPinyin = "Zhèjiā fúzhuāng diàn hěn dà.",
        wordChips = listOf("服装:fúzhuāng", "大。:dà.", "很:hěn", "这家:Zhèjiā", "店:diàn"),
        correctAnswer = "这家,服装,店,很,大。",
        illustrationRes = 0,
        audioToSpeak = "这家服装店很大。"
    ),

    Exercise(
        id = "u120_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Masuk pintu tolong ganti sandal rumah.",
        targetHanzi = "进 门 请 换 拖鞋。",
        targetPinyin = "Jìn mén qǐng huàn tuōxié.",
        wordChips = listOf("换:huàn", "请:qǐng", "门:mén", "进:Jìn", "拖鞋。:tuōxié."),
        correctAnswer = "进,门,请,换,拖鞋。",
        audioToSpeak = "进门请换拖鞋。"
    )
)

val bab120Stage1Part2Exercises = listOf(
    Exercise(
        id = "u120_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打扮",
        targetPinyin = "dǎban",
        targetTranslation = "Berdandan / berhias",
        correctAnswer = "Berdandan / berhias",
        audioToSpeak = "打扮",
        pictureOptions = listOf(
            PictureOption("u120_s1_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u120_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u120_s1_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u120_s1_p2_opt1_1", "Berdandan / berhias", "", R.drawable.art_body_face, true)
        )
    ),

    Exercise(
        id = "u120_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拖鞋",
        targetPinyin = "tuōxié",
        targetTranslation = "Sandal rumah",
        correctAnswer = "Sandal rumah",
        audioToSpeak = "拖鞋",
        pictureOptions = listOf(
            PictureOption("u120_s1_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u120_s1_p2_opt2_1", "Sandal rumah", "", R.drawable.art_calendar_clock, true),
            PictureOption("u120_s1_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u120_s1_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u120_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "服装",
        targetPinyin = "fúzhuāng",
        targetTranslation = "Pakaian / busana",
        correctAnswer = "Pakaian / busana",
        audioToSpeak = "服装",
        pictureOptions = listOf(
            PictureOption("u120_s1_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u120_s1_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u120_s1_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u120_s1_p2_q3_pc1_opt4", "Pakaian / busana", "", R.drawable.art_cloth_shirt, true)
        )
    ),
    Exercise(
        id = "u120_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u120_s1_p2_m3_1", "服装", "fúzhuāng", "Pakaian / busana"),
            MatchPairItem("u120_s1_p2_m3_2", "打扮", "dǎban", "Berdandan / berhias"),
            MatchPairItem("u120_s1_p2_m3_3", "拖鞋", "tuōxié", "Sandal rumah")
        )
    ),

    Exercise(
        id = "u120_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berdandan / berhias",
        sentenceWithBlank = "打扮 (________)",
        targetHanzi = "打扮",
        targetPinyin = "dǎban",
        correctAnswer = "daban",
        keyboardKeys = listOf("d", "a", "b", "n", "e", "i", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "打扮"
    ),

    Exercise(
        id = "u120_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sandal rumah",
        sentenceWithBlank = "拖鞋 (________)",
        targetHanzi = "拖鞋",
        targetPinyin = "tuōxié",
        correctAnswer = "tuoxie",
        keyboardKeys = listOf("t", "u", "o", "x", "i", "e", "a", "n", "g", "h", "s", "l"),
        audioToSpeak = "拖鞋"
    ),

    Exercise(
        id = "u120_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "姐姐 今天 打扮 得 非常 漂亮。",
        targetPinyin = "Jiějie jīntiān dǎban de fēicháng piàoliang.",
        targetTranslation = "Kakak perempuan hari ini berdandan sangat cantik.",
        correctAnswer = "Kakak perempuan hari ini berdandan sangat cantik.",
        audioToSpeak = "姐姐今天打扮得非常漂亮。",
        options = listOf(
            "Kakak perempuan hari ini berdandan sangat cantik.",
            "Tolong bungkuskan makanan ini untuk saya.",
            "Saya mau mencari tahu cuaca besok.",
            "Jika ada masalah bisa menelepon kapan saja."
        )
    ),

    Exercise(
        id = "u120_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 很 喜欢 设计 新的 服装。",
        targetPinyin = "Tā hěn xǐhuan shèjì xīnde fúzhuāng.",
        targetTranslation = "Dia sangat suka merancang busana baru.",
        correctAnswer = "Dia sangat suka merancang busana baru.",
        illustrationRes = 0,
        audioToSpeak = "她很喜欢设计新的服装。",
        options = listOf(
            "Dia sangat suka merancang busana baru.",
            "Jika ada masalah bisa menelepon kapan saja.",
            "Jangan menyela pembicaraan orang lain.",
            "Adik laki-laki memecahkan gelas."
        )
    ),

    Exercise(
        id = "u120_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakak perempuan hari ini berdandan sangat cantik.",
        targetHanzi = "姐姐 今天 打扮 得 非常 漂亮。",
        targetPinyin = "Jiějie jīntiān dǎban de fēicháng piàoliang.",
        wordChips = listOf("得:de", "漂亮。:piàoliang.", "打扮:dǎban", "今天:jīntiān", "非常:fēicháng", "姐姐:Jiějie"),
        correctAnswer = "姐姐,今天,打扮,得,非常,漂亮。",
        illustrationRes = 0,
        audioToSpeak = "姐姐今天打扮得非常漂亮。"
    ),

    Exercise(
        id = "u120_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sangat suka merancang busana baru.",
        targetHanzi = "她 很 喜欢 设计 新的 服装。",
        targetPinyin = "Tā hěn xǐhuan shèjì xīnde fúzhuāng.",
        wordChips = listOf("很:hěn", "服装。:fúzhuāng.", "喜欢:xǐhuan", "她:Tā", "设计:shèjì", "新的:xīnde"),
        correctAnswer = "她,很,喜欢,设计,新的,服装。",
        audioToSpeak = "她很喜欢设计新的服装。"
    )
)
