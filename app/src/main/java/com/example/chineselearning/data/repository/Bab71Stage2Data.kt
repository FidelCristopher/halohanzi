package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab71Stage2Part1Exercises = listOf(
    Exercise(
        id = "u71_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天商场打折。",
        targetPinyin = "Jīntiān shāngchǎng dǎzhé.",
        targetTranslation = "Hari ini mal sedang diskon.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("商场:shāngchǎng", "今天:Jīntiān", "打折。:dǎzhé."),
        correctAnswer = "今天,商场,打折。",
        audioToSpeak = "今天商场打折。"
    ),
    Exercise(
        id = "u71_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个价格很合理。",
        targetPinyin = "Zhège jiàgé hěn hélǐ.",
        targetTranslation = "Harga ini sangat masuk akal.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("合理。:hélǐ.", "这个:Zhège", "价格:jiàgé", "很:hěn"),
        correctAnswer = "这个,价格,很,合理。",
        audioToSpeak = "这个价格很合理。"
    ),
    Exercise(
        id = "u71_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天商场打折。",
        targetPinyin = "Jīntiān shāngchǎng dǎzhé.",
        targetTranslation = "Hari ini mal sedang diskon.",
        sentenceWithBlank = "____ 商场 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "打折。:dǎzhé.", "商场:shāngchǎng", "合理。:hélǐ."),
        correctAnswer = "今天,打折。",
        audioToSpeak = "今天商场打折。"
    ),
    Exercise(
        id = "u71_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个价格很合理。",
        targetPinyin = "Zhège jiàgé hěn hélǐ.",
        targetTranslation = "Harga ini sangat masuk akal.",
        sentenceWithBlank = "____ 价格 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "合理。:hélǐ.", "价格:jiàgé", "很:hěn"),
        correctAnswer = "这个,合理。",
        audioToSpeak = "这个价格很合理。"
    ),
    Exercise(
        id = "u71_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "价格",
        targetPinyin = "jiàgé",
        targetTranslation = "Harga",
        correctAnswer = "Harga",
        audioToSpeak = "价格",
        pictureOptions = listOf(
            PictureOption("u71_s2_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u71_s2_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u71_s2_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u71_s2_p1_opt1_1", "Harga", "", R.drawable.art_yuan_currency, true)
        )
    ),

    Exercise(
        id = "u71_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打折",
        targetPinyin = "dǎzhé",
        targetTranslation = "Memberi diskon",
        correctAnswer = "Memberi diskon",
        audioToSpeak = "打折",
        pictureOptions = listOf(
            PictureOption("u71_s2_p1_opt2_1", "Memberi diskon", "", R.drawable.art_work_clipboard, true),
            PictureOption("u71_s2_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u71_s2_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u71_s2_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u71_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "低价",
        targetPinyin = "dījià",
        targetTranslation = "Harga murah / rendah",
        correctAnswer = "Harga murah / rendah",
        audioToSpeak = "低价",
        pictureOptions = listOf(
            PictureOption("u71_s2_p1_q3_pc1_opt2", "Harga murah / rendah", "", R.drawable.art_yuan_currency, true),
            PictureOption("u71_s2_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u71_s2_p1_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u71_s2_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u71_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u71_s2_p1_m3_1", "价格", "jiàgé", "Harga"),
            MatchPairItem("u71_s2_p1_m3_2", "打折", "dǎzhé", "Memberi diskon"),
            MatchPairItem("u71_s2_p1_m3_3", "低价", "dījià", "Harga murah / rendah")
        )
    ),

    Exercise(
        id = "u71_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Harga",
        sentenceWithBlank = "价格 (________)",
        targetHanzi = "价格",
        targetPinyin = "jiàgé",
        correctAnswer = "jiage",
        keyboardKeys = listOf("j", "i", "a", "g", "e", "o", "u", "n", "h", "s", "t", "l"),
        audioToSpeak = "价格"
    ),

    Exercise(
        id = "u71_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memberi diskon",
        sentenceWithBlank = "打折 (________)",
        targetHanzi = "打折",
        targetPinyin = "dǎzhé",
        correctAnswer = "dazhe",
        keyboardKeys = listOf("d", "a", "z", "h", "e", "i", "o", "u", "n", "g", "s", "t"),
        audioToSpeak = "打折"
    ),

    Exercise(
        id = "u71_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 商场 打折。",
        targetPinyin = "Jīntiān shāngchǎng dǎzhé.",
        targetTranslation = "Hari ini mal sedang diskon.",
        correctAnswer = "Hari ini mal sedang diskon.",
        audioToSpeak = "今天商场打折。",
        options = listOf(
            "Hari ini mal sedang diskon.",
            "Dia membeli mobil bekas dengan harga murah.",
            "Pakaian di toko ini sedang diskon.",
            "Parkir di sini gratis."
        )
    ),

    Exercise(
        id = "u71_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 价格 很 合理。",
        targetPinyin = "Zhège jiàgé hěn hélǐ.",
        targetTranslation = "Harga ini sangat masuk akal.",
        correctAnswer = "Harga ini sangat masuk akal.",
        illustrationRes = 0,
        audioToSpeak = "这个价格很合理。",
        options = listOf(
            "Harga ini sangat masuk akal.",
            "Layanan ini berbayar.",
            "Biaya perjalanan kali ini tidak tinggi.",
            "Museum dibuka gratis untuk pelajar saat akhir pekan."
        )
    ),

    Exercise(
        id = "u71_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari ini mal sedang diskon.",
        targetHanzi = "今天 商场 打折。",
        targetPinyin = "Jīntiān shāngchǎng dǎzhé.",
        wordChips = listOf("商场:shāngchǎng", "今天:Jīntiān", "打折。:dǎzhé."),
        correctAnswer = "今天,商场,打折。",
        illustrationRes = 0,
        audioToSpeak = "今天商场打折。"
    ),

    Exercise(
        id = "u71_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harga ini sangat masuk akal.",
        targetHanzi = "这个 价格 很 合理。",
        targetPinyin = "Zhège jiàgé hěn hélǐ.",
        wordChips = listOf("合理。:hélǐ.", "这个:Zhège", "价格:jiàgé", "很:hěn"),
        correctAnswer = "这个,价格,很,合理。",
        audioToSpeak = "这个价格很合理。"
    )
)

val bab71Stage2Part2Exercises = listOf(
    Exercise(
        id = "u71_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打折",
        targetPinyin = "dǎzhé",
        targetTranslation = "Memberi diskon",
        correctAnswer = "Memberi diskon",
        audioToSpeak = "打折",
        pictureOptions = listOf(
            PictureOption("u71_s2_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u71_s2_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u71_s2_p2_opt1_1", "Memberi diskon", "", R.drawable.art_work_clipboard, true),
            PictureOption("u71_s2_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u71_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "低价",
        targetPinyin = "dījià",
        targetTranslation = "Harga murah / rendah",
        correctAnswer = "Harga murah / rendah",
        audioToSpeak = "低价",
        pictureOptions = listOf(
            PictureOption("u71_s2_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u71_s2_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u71_s2_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u71_s2_p2_opt2_1", "Harga murah / rendah", "", R.drawable.art_yuan_currency, true)
        )
    ),

    Exercise(
        id = "u71_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "价格",
        targetPinyin = "jiàgé",
        targetTranslation = "Harga",
        correctAnswer = "Harga",
        audioToSpeak = "价格",
        pictureOptions = listOf(
            PictureOption("u71_s2_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u71_s2_p2_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u71_s2_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u71_s2_p2_q3_pc1_opt3", "Harga", "", R.drawable.art_yuan_currency, true)
        )
    ),
    Exercise(
        id = "u71_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u71_s2_p2_m3_1", "价格", "jiàgé", "Harga"),
            MatchPairItem("u71_s2_p2_m3_2", "打折", "dǎzhé", "Memberi diskon"),
            MatchPairItem("u71_s2_p2_m3_3", "低价", "dījià", "Harga murah / rendah")
        )
    ),

    Exercise(
        id = "u71_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memberi diskon",
        sentenceWithBlank = "打折 (________)",
        targetHanzi = "打折",
        targetPinyin = "dǎzhé",
        correctAnswer = "dazhe",
        keyboardKeys = listOf("d", "a", "z", "h", "e", "i", "o", "u", "n", "g", "s", "t"),
        audioToSpeak = "打折"
    ),

    Exercise(
        id = "u71_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Harga murah / rendah",
        sentenceWithBlank = "低价 (________)",
        targetHanzi = "低价",
        targetPinyin = "dījià",
        correctAnswer = "dijia",
        keyboardKeys = listOf("d", "i", "j", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "低价"
    ),

    Exercise(
        id = "u71_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 用 低价 买了 一辆 二手车。",
        targetPinyin = "Tā yòng dījià mǎile yīliàng èrshǒuchē.",
        targetTranslation = "Dia membeli mobil bekas dengan harga murah.",
        correctAnswer = "Dia membeli mobil bekas dengan harga murah.",
        audioToSpeak = "他用低价买了一辆二手车。",
        options = listOf(
            "Dia membeli mobil bekas dengan harga murah.",
            "Pakaian di toko ini sedang diskon.",
            "Parkir di sini gratis.",
            "Layanan ini berbayar."
        )
    ),

    Exercise(
        id = "u71_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这家 店 的 衣服 正在 打折。",
        targetPinyin = "Zhèjiā diàn de yīfu zhèngzài dǎzhé.",
        targetTranslation = "Pakaian di toko ini sedang diskon.",
        correctAnswer = "Pakaian di toko ini sedang diskon.",
        illustrationRes = 0,
        audioToSpeak = "这家店的衣服正在打折。",
        options = listOf(
            "Pakaian di toko ini sedang diskon.",
            "Biaya perjalanan kali ini tidak tinggi.",
            "Museum dibuka gratis untuk pelajar saat akhir pekan.",
            "Pelayan, tolong bayar tagihannya."
        )
    ),

    Exercise(
        id = "u71_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia membeli mobil bekas dengan harga murah.",
        targetHanzi = "他 用 低价 买了 一辆 二手车。",
        targetPinyin = "Tā yòng dījià mǎile yīliàng èrshǒuchē.",
        wordChips = listOf("他:Tā", "用:yòng", "二手车。:èrshǒuchē.", "一辆:yīliàng", "低价:dījià", "买了:mǎile"),
        correctAnswer = "他,用,低价,买了,一辆,二手车。",
        illustrationRes = 0,
        audioToSpeak = "他用低价买了一辆二手车。"
    ),

    Exercise(
        id = "u71_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pakaian di toko ini sedang diskon.",
        targetHanzi = "这家 店 的 衣服 正在 打折。",
        targetPinyin = "Zhèjiā diàn de yīfu zhèngzài dǎzhé.",
        wordChips = listOf("的:de", "衣服:yīfu", "正在:zhèngzài", "店:diàn", "这家:Zhèjiā", "打折。:dǎzhé."),
        correctAnswer = "这家,店,的,衣服,正在,打折。",
        audioToSpeak = "这家店的衣服正在打折。"
    )
)
