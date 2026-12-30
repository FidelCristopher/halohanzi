package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab120Stage2Part1Exercises = listOf(
    Exercise(
        id = "u120_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请拨打这个号码。",
        targetPinyin = "Qǐng bōdǎ zhège hàomǎ.",
        targetTranslation = "Silakan hubungi nomor ini.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("拨打:bōdǎ", "号码。:hàomǎ.", "这个:zhège", "请:Qǐng"),
        correctAnswer = "请,拨打,这个,号码。",
        audioToSpeak = "请拨打这个号码。"
    ),
    Exercise(
        id = "u120_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这些菜请帮我打包。",
        targetPinyin = "Zhèxiē cài qǐng bāng wǒdǎbāo.",
        targetTranslation = "Tolong bungkuskan makanan ini untuk saya.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我打包。:wǒdǎbāo.", "菜:cài", "这些:Zhèxiē", "请:qǐng", "帮:bāng"),
        correctAnswer = "这些,菜,请,帮,我打包。",
        audioToSpeak = "这些菜请帮我打包。"
    ),
    Exercise(
        id = "u120_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请拨打这个号码。",
        targetPinyin = "Qǐng bōdǎ zhège hàomǎ.",
        targetTranslation = "Silakan hubungi nomor ini.",
        sentenceWithBlank = "____ 拨打 这个 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "号码。:hàomǎ.", "拨打:bōdǎ", "这个:zhège"),
        correctAnswer = "请,号码。",
        audioToSpeak = "请拨打这个号码。"
    ),
    Exercise(
        id = "u120_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这些菜请帮我打包。",
        targetPinyin = "Zhèxiē cài qǐng bāng wǒdǎbāo.",
        targetTranslation = "Tolong bungkuskan makanan ini untuk saya.",
        sentenceWithBlank = "____ 菜 请 帮 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这些:Zhèxiē", "我打包。:wǒdǎbāo.", "菜:cài", "请:qǐng"),
        correctAnswer = "这些,我打包。",
        audioToSpeak = "这些菜请帮我打包。"
    ),
    Exercise(
        id = "u120_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拨打",
        targetPinyin = "bōdǎ",
        targetTranslation = "Menghubungi / menelepon",
        correctAnswer = "Menghubungi / menelepon",
        audioToSpeak = "拨打",
        pictureOptions = listOf(
            PictureOption("u120_s2_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u120_s2_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u120_s2_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u120_s2_p1_opt1_1", "Menghubungi / menelepon", "", R.drawable.art_cal_week_cycle, true)
        )
    ),

    Exercise(
        id = "u120_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打包",
        targetPinyin = "dǎbāo",
        targetTranslation = "Membungkus / mengemas",
        correctAnswer = "Membungkus / mengemas",
        audioToSpeak = "打包",
        pictureOptions = listOf(
            PictureOption("u120_s2_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u120_s2_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u120_s2_p1_opt2_1", "Membungkus / mengemas", "", R.drawable.art_cloth_bag, true),
            PictureOption("u120_s2_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u120_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打听",
        targetPinyin = "dǎting",
        targetTranslation = "Menanyakan / mencari tahu",
        correctAnswer = "Menanyakan / mencari tahu",
        audioToSpeak = "打听",
        pictureOptions = listOf(
            PictureOption("u120_s2_p1_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u120_s2_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u120_s2_p1_q3_pc1_opt3", "Menanyakan / mencari tahu", "", R.drawable.art_body_ear, true),
            PictureOption("u120_s2_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u120_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u120_s2_p1_m3_1", "拨打", "bōdǎ", "Menghubungi / menelepon"),
            MatchPairItem("u120_s2_p1_m3_2", "打包", "dǎbāo", "Membungkus / mengemas"),
            MatchPairItem("u120_s2_p1_m3_3", "打听", "dǎting", "Menanyakan / mencari tahu")
        )
    ),

    Exercise(
        id = "u120_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menghubungi / menelepon",
        sentenceWithBlank = "拨打 (________)",
        targetHanzi = "拨打",
        targetPinyin = "bōdǎ",
        correctAnswer = "boda",
        keyboardKeys = listOf("b", "o", "d", "a", "e", "i", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "拨打"
    ),

    Exercise(
        id = "u120_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membungkus / mengemas",
        sentenceWithBlank = "打包 (________)",
        targetHanzi = "打包",
        targetPinyin = "dǎbāo",
        correctAnswer = "dabao",
        keyboardKeys = listOf("d", "a", "b", "o", "e", "i", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "打包"
    ),

    Exercise(
        id = "u120_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 拨打 这个 号码。",
        targetPinyin = "Qǐng bōdǎ zhège hàomǎ.",
        targetTranslation = "Silakan hubungi nomor ini.",
        correctAnswer = "Silakan hubungi nomor ini.",
        audioToSpeak = "请拨打这个号码。",
        options = listOf(
            "Silakan hubungi nomor ini.",
            "Saya mau mencari tahu cuaca besok.",
            "Jika ada masalah bisa menelepon kapan saja.",
            "Jangan menyela pembicaraan orang lain."
        )
    ),

    Exercise(
        id = "u120_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这些 菜 请 帮 我打包。",
        targetPinyin = "Zhèxiē cài qǐng bāng wǒdǎbāo.",
        targetTranslation = "Tolong bungkuskan makanan ini untuk saya.",
        correctAnswer = "Tolong bungkuskan makanan ini untuk saya.",
        illustrationRes = 0,
        audioToSpeak = "这些菜请帮我打包。",
        options = listOf(
            "Tolong bungkuskan makanan ini untuk saya.",
            "Adik laki-laki memecahkan gelas.",
            "Dia memecahkan rekor lari sekolah.",
            "Suara dering telepon tiba-tiba menyela obrolan kami."
        )
    ),

    Exercise(
        id = "u120_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan hubungi nomor ini.",
        targetHanzi = "请 拨打 这个 号码。",
        targetPinyin = "Qǐng bōdǎ zhège hàomǎ.",
        wordChips = listOf("拨打:bōdǎ", "号码。:hàomǎ.", "这个:zhège", "请:Qǐng"),
        correctAnswer = "请,拨打,这个,号码。",
        illustrationRes = 0,
        audioToSpeak = "请拨打这个号码。"
    ),

    Exercise(
        id = "u120_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong bungkuskan makanan ini untuk saya.",
        targetHanzi = "这些 菜 请 帮 我打包。",
        targetPinyin = "Zhèxiē cài qǐng bāng wǒdǎbāo.",
        wordChips = listOf("我打包。:wǒdǎbāo.", "菜:cài", "这些:Zhèxiē", "请:qǐng", "帮:bāng"),
        correctAnswer = "这些,菜,请,帮,我打包。",
        audioToSpeak = "这些菜请帮我打包。"
    )
)

val bab120Stage2Part2Exercises = listOf(
    Exercise(
        id = "u120_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打包",
        targetPinyin = "dǎbāo",
        targetTranslation = "Membungkus / mengemas",
        correctAnswer = "Membungkus / mengemas",
        audioToSpeak = "打包",
        pictureOptions = listOf(
            PictureOption("u120_s2_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u120_s2_p2_opt1_1", "Membungkus / mengemas", "", R.drawable.art_cloth_bag, true),
            PictureOption("u120_s2_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u120_s2_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u120_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打听",
        targetPinyin = "dǎting",
        targetTranslation = "Menanyakan / mencari tahu",
        correctAnswer = "Menanyakan / mencari tahu",
        audioToSpeak = "打听",
        pictureOptions = listOf(
            PictureOption("u120_s2_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u120_s2_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u120_s2_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u120_s2_p2_opt2_1", "Menanyakan / mencari tahu", "", R.drawable.art_body_ear, true)
        )
    ),

    Exercise(
        id = "u120_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拨打",
        targetPinyin = "bōdǎ",
        targetTranslation = "Menghubungi / menelepon",
        correctAnswer = "Menghubungi / menelepon",
        audioToSpeak = "拨打",
        pictureOptions = listOf(
            PictureOption("u120_s2_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u120_s2_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u120_s2_p2_q3_pc1_opt2", "Menghubungi / menelepon", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u120_s2_p2_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u120_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u120_s2_p2_m3_1", "拨打", "bōdǎ", "Menghubungi / menelepon"),
            MatchPairItem("u120_s2_p2_m3_2", "打包", "dǎbāo", "Membungkus / mengemas"),
            MatchPairItem("u120_s2_p2_m3_3", "打听", "dǎting", "Menanyakan / mencari tahu")
        )
    ),

    Exercise(
        id = "u120_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membungkus / mengemas",
        sentenceWithBlank = "打包 (________)",
        targetHanzi = "打包",
        targetPinyin = "dǎbāo",
        correctAnswer = "dabao",
        keyboardKeys = listOf("d", "a", "b", "o", "e", "i", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "打包"
    ),

    Exercise(
        id = "u120_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menanyakan / mencari tahu",
        sentenceWithBlank = "打听 (________)",
        targetHanzi = "打听",
        targetPinyin = "dǎting",
        correctAnswer = "dating",
        keyboardKeys = listOf("d", "a", "t", "i", "n", "g", "e", "o", "u", "h", "s", "l"),
        audioToSpeak = "打听"
    ),

    Exercise(
        id = "u120_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 去 打听 一下 明天的 天气。",
        targetPinyin = "Wǒ qù dǎting yíxià míngtiānde tiānqì.",
        targetTranslation = "Saya mau mencari tahu cuaca besok.",
        correctAnswer = "Saya mau mencari tahu cuaca besok.",
        audioToSpeak = "我去打听一下明天的天气。",
        options = listOf(
            "Saya mau mencari tahu cuaca besok.",
            "Jika ada masalah bisa menelepon kapan saja.",
            "Jangan menyela pembicaraan orang lain.",
            "Adik laki-laki memecahkan gelas."
        )
    ),

    Exercise(
        id = "u120_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "有什么 问题 可以 随时 拨打 电话。",
        targetPinyin = "Yǒushénme wèntí kěyǐ suíshí bōdǎ diànhuà.",
        targetTranslation = "Jika ada masalah bisa menelepon kapan saja.",
        correctAnswer = "Jika ada masalah bisa menelepon kapan saja.",
        illustrationRes = 0,
        audioToSpeak = "有什么问题可以随时拨打电话。",
        options = listOf(
            "Jika ada masalah bisa menelepon kapan saja.",
            "Dia memecahkan rekor lari sekolah.",
            "Suara dering telepon tiba-tiba menyela obrolan kami.",
            "Gambar filmnya sangat indah."
        )
    ),

    Exercise(
        id = "u120_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya mau mencari tahu cuaca besok.",
        targetHanzi = "我 去 打听 一下 明天的 天气。",
        targetPinyin = "Wǒ qù dǎting yíxià míngtiānde tiānqì.",
        wordChips = listOf("去:qù", "明天的:míngtiānde", "打听:dǎting", "我:Wǒ", "一下:yíxià", "天气。:tiānqì."),
        correctAnswer = "我,去,打听,一下,明天的,天气。",
        illustrationRes = 0,
        audioToSpeak = "我去打听一下明天的天气。"
    ),

    Exercise(
        id = "u120_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jika ada masalah bisa menelepon kapan saja.",
        targetHanzi = "有什么 问题 可以 随时 拨打 电话。",
        targetPinyin = "Yǒushénme wèntí kěyǐ suíshí bōdǎ diànhuà.",
        wordChips = listOf("随时:suíshí", "电话。:diànhuà.", "有什么:Yǒushénme", "拨打:bōdǎ", "问题:wèntí", "可以:kěyǐ"),
        correctAnswer = "有什么,问题,可以,随时,拨打,电话。",
        audioToSpeak = "有什么问题可以随时拨打电话。"
    )
)
