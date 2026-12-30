package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab125Stage4Part1Exercises = listOf(
    Exercise(
        id = "u125_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你有一个新包裹。",
        targetPinyin = "Nǐ yǒu yígè xīn bāoguǒ.",
        targetTranslation = "Kamu punya sebuah paket baru.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("你:Nǐ", "一个:yígè", "新:xīn", "包裹。:bāoguǒ.", "有:yǒu"),
        correctAnswer = "你,有,一个,新,包裹。",
        audioToSpeak = "你有一个新包裹。"
    ),
    Exercise(
        id = "u125_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个礼物包装很漂亮。",
        targetPinyin = "Zhège lǐwù bāozhuāng hěn piàoliang.",
        targetTranslation = "Kemasan hadiah ini sangat indah.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("包装:bāozhuāng", "这个:Zhège", "漂亮。:piàoliang.", "礼物:lǐwù", "很:hěn"),
        correctAnswer = "这个,礼物,包装,很,漂亮。",
        audioToSpeak = "这个礼物包装很漂亮。"
    ),
    Exercise(
        id = "u125_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你有一个新包裹。",
        targetPinyin = "Nǐ yǒu yígè xīn bāoguǒ.",
        targetTranslation = "Kamu punya sebuah paket baru.",
        sentenceWithBlank = "____ 有 一个 新 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "包裹。:bāoguǒ.", "一个:yígè", "新:xīn"),
        correctAnswer = "你,包裹。",
        audioToSpeak = "你有一个新包裹。"
    ),
    Exercise(
        id = "u125_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个礼物包装很漂亮。",
        targetPinyin = "Zhège lǐwù bāozhuāng hěn piàoliang.",
        targetTranslation = "Kemasan hadiah ini sangat indah.",
        sentenceWithBlank = "____ 礼物 包装 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "漂亮。:piàoliang.", "包装:bāozhuāng", "礼物:lǐwù"),
        correctAnswer = "这个,漂亮。",
        audioToSpeak = "这个礼物包装很漂亮。"
    ),
    Exercise(
        id = "u125_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "包裹",
        targetPinyin = "bāoguǒ",
        targetTranslation = "Paket / membungkus",
        correctAnswer = "Paket / membungkus",
        audioToSpeak = "包裹",
        pictureOptions = listOf(
            PictureOption("u125_s4_p1_opt1_1", "Paket / membungkus", "", R.drawable.art_cloth_bag, true),
            PictureOption("u125_s4_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u125_s4_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u125_s4_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u125_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "包装",
        targetPinyin = "bāozhuāng",
        targetTranslation = "Kemasan / mengemas",
        correctAnswer = "Kemasan / mengemas",
        audioToSpeak = "包装",
        pictureOptions = listOf(
            PictureOption("u125_s4_p1_opt2_1", "Kemasan / mengemas", "", R.drawable.art_cloth_bag, true),
            PictureOption("u125_s4_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u125_s4_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u125_s4_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u125_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "邮寄",
        targetPinyin = "yóujì",
        targetTranslation = "Mengirim lewat pos",
        correctAnswer = "Mengirim lewat pos",
        audioToSpeak = "邮寄",
        pictureOptions = listOf(
            PictureOption("u125_s4_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u125_s4_p1_q3_pc1_opt3", "Mengirim lewat pos", "", R.drawable.art_eval_trophy, true),
            PictureOption("u125_s4_p1_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u125_s4_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u125_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u125_s4_p1_m3_1", "包裹", "bāoguǒ", "Paket / membungkus"),
            MatchPairItem("u125_s4_p1_m3_2", "包装", "bāozhuāng", "Kemasan / mengemas"),
            MatchPairItem("u125_s4_p1_m3_3", "邮寄", "yóujì", "Mengirim lewat pos")
        )
    ),

    Exercise(
        id = "u125_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Paket / membungkus",
        sentenceWithBlank = "包裹 (________)",
        targetHanzi = "包裹",
        targetPinyin = "bāoguǒ",
        correctAnswer = "baoguo",
        keyboardKeys = listOf("b", "a", "o", "g", "u", "e", "i", "n", "h", "s", "t", "l"),
        audioToSpeak = "包裹"
    ),

    Exercise(
        id = "u125_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kemasan / mengemas",
        sentenceWithBlank = "包装 (________)",
        targetHanzi = "包装",
        targetPinyin = "bāozhuāng",
        correctAnswer = "baozhuang",
        keyboardKeys = listOf("b", "a", "o", "z", "h", "u", "n", "g", "e", "i", "s", "t"),
        audioToSpeak = "包装"
    ),

    Exercise(
        id = "u125_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 有 一个 新 包裹。",
        targetPinyin = "Nǐ yǒu yígè xīn bāoguǒ.",
        targetTranslation = "Kamu punya sebuah paket baru.",
        correctAnswer = "Kamu punya sebuah paket baru.",
        audioToSpeak = "你有一个新包裹。",
        options = listOf(
            "Kamu punya sebuah paket baru.",
            "Akhir pekan saya membantu ibu mengerjakan pekerjaan rumah.",
            "Ayah memperbaiki kursi yang rusak dengan perkakas.",
            "Seluruh keluarga berbagi pekerjaan rumah bersama sangat menyenangkan."
        )
    ),

    Exercise(
        id = "u125_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 礼物 包装 很 漂亮。",
        targetPinyin = "Zhège lǐwù bāozhuāng hěn piàoliang.",
        targetTranslation = "Kemasan hadiah ini sangat indah.",
        correctAnswer = "Kemasan hadiah ini sangat indah.",
        illustrationRes = 0,
        audioToSpeak = "这个礼物包装很漂亮。",
        options = listOf(
            "Kemasan hadiah ini sangat indah.",
            "Pegawai toko mengemas kue dengan sangat teliti.",
            "Silakan pindai kode QR ini.",
            "Silakan isi formulir sebentar."
        )
    ),

    Exercise(
        id = "u125_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamu punya sebuah paket baru.",
        targetHanzi = "你 有 一个 新 包裹。",
        targetPinyin = "Nǐ yǒu yígè xīn bāoguǒ.",
        wordChips = listOf("你:Nǐ", "一个:yígè", "新:xīn", "包裹。:bāoguǒ.", "有:yǒu"),
        correctAnswer = "你,有,一个,新,包裹。",
        illustrationRes = 0,
        audioToSpeak = "你有一个新包裹。"
    ),

    Exercise(
        id = "u125_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kemasan hadiah ini sangat indah.",
        targetHanzi = "这个 礼物 包装 很 漂亮。",
        targetPinyin = "Zhège lǐwù bāozhuāng hěn piàoliang.",
        wordChips = listOf("包装:bāozhuāng", "这个:Zhège", "漂亮。:piàoliang.", "礼物:lǐwù", "很:hěn"),
        correctAnswer = "这个,礼物,包装,很,漂亮。",
        audioToSpeak = "这个礼物包装很漂亮。"
    )
)

val bab125Stage4Part2Exercises = listOf(
    Exercise(
        id = "u125_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "包装",
        targetPinyin = "bāozhuāng",
        targetTranslation = "Kemasan / mengemas",
        correctAnswer = "Kemasan / mengemas",
        audioToSpeak = "包装",
        pictureOptions = listOf(
            PictureOption("u125_s4_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u125_s4_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u125_s4_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u125_s4_p2_opt1_1", "Kemasan / mengemas", "", R.drawable.art_cloth_bag, true)
        )
    ),

    Exercise(
        id = "u125_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "邮寄",
        targetPinyin = "yóujì",
        targetTranslation = "Mengirim lewat pos",
        correctAnswer = "Mengirim lewat pos",
        audioToSpeak = "邮寄",
        pictureOptions = listOf(
            PictureOption("u125_s4_p2_opt2_1", "Mengirim lewat pos", "", R.drawable.art_eval_trophy, true),
            PictureOption("u125_s4_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u125_s4_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u125_s4_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u125_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "包裹",
        targetPinyin = "bāoguǒ",
        targetTranslation = "Paket / membungkus",
        correctAnswer = "Paket / membungkus",
        audioToSpeak = "包裹",
        pictureOptions = listOf(
            PictureOption("u125_s4_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u125_s4_p2_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u125_s4_p2_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u125_s4_p2_q3_pc1_opt4", "Paket / membungkus", "", R.drawable.art_cloth_bag, true)
        )
    ),
    Exercise(
        id = "u125_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u125_s4_p2_m3_1", "包裹", "bāoguǒ", "Paket / membungkus"),
            MatchPairItem("u125_s4_p2_m3_2", "包装", "bāozhuāng", "Kemasan / mengemas"),
            MatchPairItem("u125_s4_p2_m3_3", "邮寄", "yóujì", "Mengirim lewat pos")
        )
    ),

    Exercise(
        id = "u125_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kemasan / mengemas",
        sentenceWithBlank = "包装 (________)",
        targetHanzi = "包装",
        targetPinyin = "bāozhuāng",
        correctAnswer = "baozhuang",
        keyboardKeys = listOf("b", "a", "o", "z", "h", "u", "n", "g", "e", "i", "s", "t"),
        audioToSpeak = "包装"
    ),

    Exercise(
        id = "u125_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengirim lewat pos",
        sentenceWithBlank = "邮寄 (________)",
        targetHanzi = "邮寄",
        targetPinyin = "yóujì",
        correctAnswer = "youji",
        keyboardKeys = listOf("y", "o", "u", "j", "i", "a", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "邮寄"
    ),

    Exercise(
        id = "u125_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 下午 去 邮寄 这个 包裹。",
        targetPinyin = "Wǒ xiàwǔ qù yóujì zhège bāoguǒ.",
        targetTranslation = "Sore ini saya pergi mengirim paket ini lewat pos.",
        correctAnswer = "Sore ini saya pergi mengirim paket ini lewat pos.",
        audioToSpeak = "我下午去邮寄这个包裹。",
        options = listOf(
            "Sore ini saya pergi mengirim paket ini lewat pos.",
            "Ayah memperbaiki kursi yang rusak dengan perkakas.",
            "Seluruh keluarga berbagi pekerjaan rumah bersama sangat menyenangkan.",
            "Kamu punya sebuah paket baru."
        )
    ),

    Exercise(
        id = "u125_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "店员 把 蛋糕 包装得 非常 仔细。",
        targetPinyin = "Diànyuán bǎ dàngāo bāozhuāngde fēicháng zǐxì.",
        targetTranslation = "Pegawai toko mengemas kue dengan sangat teliti.",
        correctAnswer = "Pegawai toko mengemas kue dengan sangat teliti.",
        illustrationRes = 0,
        audioToSpeak = "店员把蛋糕包装得非常仔细。",
        options = listOf(
            "Pegawai toko mengemas kue dengan sangat teliti.",
            "Silakan pindai kode QR ini.",
            "Silakan isi formulir sebentar.",
            "Di sini baru dibuka satu jalur kereta bawah tanah."
        )
    ),

    Exercise(
        id = "u125_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sore ini saya pergi mengirim paket ini lewat pos.",
        targetHanzi = "我 下午 去 邮寄 这个 包裹。",
        targetPinyin = "Wǒ xiàwǔ qù yóujì zhège bāoguǒ.",
        wordChips = listOf("下午:xiàwǔ", "去:qù", "这个:zhège", "我:Wǒ", "包裹。:bāoguǒ.", "邮寄:yóujì"),
        correctAnswer = "我,下午,去,邮寄,这个,包裹。",
        illustrationRes = 0,
        audioToSpeak = "我下午去邮寄这个包裹。"
    ),

    Exercise(
        id = "u125_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pegawai toko mengemas kue dengan sangat teliti.",
        targetHanzi = "店员 把 蛋糕 包装得 非常 仔细。",
        targetPinyin = "Diànyuán bǎ dàngāo bāozhuāngde fēicháng zǐxì.",
        wordChips = listOf("包装得:bāozhuāngde", "蛋糕:dàngāo", "把:bǎ", "非常:fēicháng", "仔细。:zǐxì.", "店员:Diànyuán"),
        correctAnswer = "店员,把,蛋糕,包装得,非常,仔细。",
        audioToSpeak = "店员把蛋糕包装得非常仔细。"
    )
)
