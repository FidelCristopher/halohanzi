package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab73Stage7Part1Exercises = listOf(
    Exercise(
        id = "u73_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他微笑着点头。",
        targetPinyin = "Tā wēixiàozhe diǎntóu.",
        targetTranslation = "Dia mengangguk sambil tersenyum.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("点头。:diǎntóu.", "微笑着:wēixiàozhe", "他:Tā"),
        correctAnswer = "他,微笑着,点头。",
        audioToSpeak = "他微笑着点头。"
    ),
    Exercise(
        id = "u73_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请往里推。",
        targetPinyin = "Qǐng wǎng lǐ tuī.",
        targetTranslation = "Silakan dorong ke dalam.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("推。:tuī.", "请:Qǐng", "往:wǎng", "里:lǐ"),
        correctAnswer = "请,往,里,推。",
        audioToSpeak = "请往里推。"
    ),
    Exercise(
        id = "u73_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他微笑着点头。",
        targetPinyin = "Tā wēixiàozhe diǎntóu.",
        targetTranslation = "Dia mengangguk sambil tersenyum.",
        sentenceWithBlank = "____ 微笑着 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "点头。:diǎntóu.", "微笑着:wēixiàozhe", "推。:tuī."),
        correctAnswer = "他,点头。",
        audioToSpeak = "他微笑着点头。"
    ),
    Exercise(
        id = "u73_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请往里推。",
        targetPinyin = "Qǐng wǎng lǐ tuī.",
        targetTranslation = "Silakan dorong ke dalam.",
        sentenceWithBlank = "____ 往 里 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "推。:tuī.", "往:wǎng", "里:lǐ"),
        correctAnswer = "请,推。",
        audioToSpeak = "请往里推。"
    ),
    Exercise(
        id = "u73_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "点头",
        targetPinyin = "diǎntóu",
        targetTranslation = "Mengangguk",
        correctAnswer = "Mengangguk",
        audioToSpeak = "点头",
        pictureOptions = listOf(
            PictureOption("u73_s7_p1_opt1_1", "Mengangguk", "", R.drawable.art_time_clock, true),
            PictureOption("u73_s7_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u73_s7_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u73_s7_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u73_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "推",
        targetPinyin = "tuī",
        targetTranslation = "Mendorong",
        correctAnswer = "Mendorong",
        audioToSpeak = "推",
        pictureOptions = listOf(
            PictureOption("u73_s7_p1_opt2_1", "Mendorong", "", R.drawable.art_trans_go, true),
            PictureOption("u73_s7_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u73_s7_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u73_s7_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u73_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u73_s7_p1_m3_1", "点头", "diǎntóu", "Mengangguk"),
            MatchPairItem("u73_s7_p1_m3_2", "推", "tuī", "Mendorong")
        )
    ),

    Exercise(
        id = "u73_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengangguk",
        sentenceWithBlank = "点头 (________)",
        targetHanzi = "点头",
        targetPinyin = "diǎntóu",
        correctAnswer = "diantou",
        keyboardKeys = listOf("d", "i", "a", "n", "t", "o", "u", "e", "g", "h", "s", "l"),
        audioToSpeak = "点头"
    ),

    Exercise(
        id = "u73_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mendorong",
        sentenceWithBlank = "推 (________)",
        targetHanzi = "推",
        targetPinyin = "tuī",
        correctAnswer = "tui",
        keyboardKeys = listOf("t", "u", "i", "a", "e", "o", "n", "g", "h", "s", "l", "m"),
        audioToSpeak = "推"
    ),

    Exercise(
        id = "u73_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 微笑着 点头。",
        targetPinyin = "Tā wēixiàozhe diǎntóu.",
        targetTranslation = "Dia mengangguk sambil tersenyum.",
        correctAnswer = "Dia mengangguk sambil tersenyum.",
        audioToSpeak = "他微笑着点头。",
        options = listOf(
            "Dia mengangguk sambil tersenyum.",
            "Jika tidak menyerah, akhirnya pasti berhasil.",
            "Tiongkok berada di Asia.",
            "Pemuda ini sangat ramah."
        )
    ),

    Exercise(
        id = "u73_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 往 里 推。",
        targetPinyin = "Qǐng wǎng lǐ tuī.",
        targetTranslation = "Silakan dorong ke dalam.",
        correctAnswer = "Silakan dorong ke dalam.",
        illustrationRes = 0,
        audioToSpeak = "请往里推。",
        options = listOf(
            "Silakan dorong ke dalam.",
            "Setelah kelas usai kami bermain bola di lapangan.",
            "Dia mengangguk sambil tersenyum.",
            "Mendengar ucapanku, dia mengangguk setuju."
        )
    ),

    Exercise(
        id = "u73_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia mengangguk sambil tersenyum.",
        targetHanzi = "他 微笑着 点头。",
        targetPinyin = "Tā wēixiàozhe diǎntóu.",
        wordChips = listOf("点头。:diǎntóu.", "微笑着:wēixiàozhe", "他:Tā"),
        correctAnswer = "他,微笑着,点头。",
        illustrationRes = 0,
        audioToSpeak = "他微笑着点头。"
    ),

    Exercise(
        id = "u73_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan dorong ke dalam.",
        targetHanzi = "请 往 里 推。",
        targetPinyin = "Qǐng wǎng lǐ tuī.",
        wordChips = listOf("推。:tuī.", "请:Qǐng", "往:wǎng", "里:lǐ"),
        correctAnswer = "请,往,里,推。",
        audioToSpeak = "请往里推。"
    )
)

val bab73Stage7Part2Exercises = listOf(
    Exercise(
        id = "u73_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "推",
        targetPinyin = "tuī",
        targetTranslation = "Mendorong",
        correctAnswer = "Mendorong",
        audioToSpeak = "推",
        pictureOptions = listOf(
            PictureOption("u73_s7_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u73_s7_p2_opt1_1", "Mendorong", "", R.drawable.art_trans_go, true),
            PictureOption("u73_s7_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u73_s7_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u73_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "点头",
        targetPinyin = "diǎntóu",
        targetTranslation = "Mengangguk",
        correctAnswer = "Mengangguk",
        audioToSpeak = "点头",
        pictureOptions = listOf(
            PictureOption("u73_s7_p2_q2_pc1_opt3", "Mengangguk", "", R.drawable.art_time_clock, true),
            PictureOption("u73_s7_p2_q2_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u73_s7_p2_q2_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u73_s7_p2_q2_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u73_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u73_s7_p2_m2_1", "点头", "diǎntóu", "Mengangguk"),
            MatchPairItem("u73_s7_p2_m2_2", "推", "tuī", "Mendorong")
        )
    ),

    Exercise(
        id = "u73_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mendorong",
        sentenceWithBlank = "推 (________)",
        targetHanzi = "推",
        targetPinyin = "tuī",
        correctAnswer = "tui",
        keyboardKeys = listOf("t", "u", "i", "a", "e", "o", "n", "g", "h", "s", "l", "m"),
        audioToSpeak = "推"
    ),

    Exercise(
        id = "u73_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "听了 我的话， 她 点头 同意 了。",
        targetPinyin = "Tīngle wǒdehuà, tā diǎntóu tóngyì le.",
        targetTranslation = "Mendengar ucapanku, dia mengangguk setuju.",
        correctAnswer = "Mendengar ucapanku, dia mengangguk setuju.",
        audioToSpeak = "听了我的话，她点头同意了。",
        options = listOf(
            "Mendengar ucapanku, dia mengangguk setuju.",
            "Tiongkok berada di Asia.",
            "Pemuda ini sangat ramah.",
            "Kota ini memiliki sejarah yang panjang."
        )
    ),

    Exercise(
        id = "u73_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这扇 门 很重， 要 用力 推。",
        targetPinyin = "Zhèshàn mén hěnzhòng, yào yònglì tuī.",
        targetTranslation = "Pintu ini sangat berat, harus didorong kuat.",
        correctAnswer = "Pintu ini sangat berat, harus didorong kuat.",
        illustrationRes = 0,
        audioToSpeak = "这扇门很重，要用力推。",
        options = listOf(
            "Pintu ini sangat berat, harus didorong kuat.",
            "Dia mengangguk sambil tersenyum.",
            "Silakan dorong ke dalam.",
            "Mendengar ucapanku, dia mengangguk setuju."
        )
    ),

    Exercise(
        id = "u73_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mendengar ucapanku, dia mengangguk setuju.",
        targetHanzi = "听了 我的话， 她 点头 同意 了。",
        targetPinyin = "Tīngle wǒdehuà, tā diǎntóu tóngyì le.",
        wordChips = listOf("点头:diǎntóu", "我的话，:wǒdehuà,", "她:tā", "听了:Tīngle", "同意:tóngyì", "了。:le."),
        correctAnswer = "听了,我的话，,她,点头,同意,了。",
        illustrationRes = 0,
        audioToSpeak = "听了我的话，她点头同意了。"
    ),

    Exercise(
        id = "u73_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pintu ini sangat berat, harus didorong kuat.",
        targetHanzi = "这扇 门 很重， 要 用力 推。",
        targetPinyin = "Zhèshàn mén hěnzhòng, yào yònglì tuī.",
        wordChips = listOf("要:yào", "用力:yònglì", "门:mén", "很重，:hěnzhòng,", "推。:tuī.", "这扇:Zhèshàn"),
        correctAnswer = "这扇,门,很重，,要,用力,推。",
        audioToSpeak = "这扇门很重，要用力推。"
    )
)
