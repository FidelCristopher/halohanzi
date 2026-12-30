package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab94Stage5Part1Exercises = listOf(
    Exercise(
        id = "u94_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "衣服已经干了。",
        targetPinyin = "Yīfu yǐjīng gān le.",
        targetTranslation = "Pakaiannya sudah kering.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了。:le.", "衣服:Yīfu", "已经:yǐjīng", "干:gān"),
        correctAnswer = "衣服,已经,干,了。",
        audioToSpeak = "衣服已经干了。"
    ),
    Exercise(
        id = "u94_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "杯子里是空的。",
        targetPinyin = "Bēizi lǐ shì kōng de.",
        targetTranslation = "Di dalam gelas itu kosong.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("空:kōng", "里:lǐ", "是:shì", "杯子:Bēizi", "的。:de."),
        correctAnswer = "杯子,里,是,空,的。",
        audioToSpeak = "杯子里是空的。"
    ),
    Exercise(
        id = "u94_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "衣服已经干了。",
        targetPinyin = "Yīfu yǐjīng gān le.",
        targetTranslation = "Pakaiannya sudah kering.",
        sentenceWithBlank = "____ 已经 干 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("衣服:Yīfu", "了。:le.", "已经:yǐjīng", "干:gān"),
        correctAnswer = "衣服,了。",
        audioToSpeak = "衣服已经干了。"
    ),
    Exercise(
        id = "u94_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "杯子里是空的。",
        targetPinyin = "Bēizi lǐ shì kōng de.",
        targetTranslation = "Di dalam gelas itu kosong.",
        sentenceWithBlank = "____ 里 是 空 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("杯子:Bēizi", "的。:de.", "空:kōng", "里:lǐ"),
        correctAnswer = "杯子,的。",
        audioToSpeak = "杯子里是空的。"
    ),
    Exercise(
        id = "u94_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "土",
        targetPinyin = "tǔ",
        targetTranslation = "Tanah",
        correctAnswer = "Tanah",
        audioToSpeak = "土",
        pictureOptions = listOf(
            PictureOption("u94_s5_p1_opt1_1", "Tanah", "", R.drawable.art_nature_flower, true),
            PictureOption("u94_s5_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u94_s5_p1_opt1_4", "bunga", "", R.drawable.art_food_tea, false),
            PictureOption("u94_s5_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u94_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "干",
        targetPinyin = "gān",
        targetTranslation = "Kering",
        correctAnswer = "Kering",
        audioToSpeak = "干",
        pictureOptions = listOf(
            PictureOption("u94_s5_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u94_s5_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u94_s5_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u94_s5_p1_opt2_1", "Kering", "", R.drawable.art_weather_hot, true)
        )
    ),

    Exercise(
        id = "u94_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "空",
        targetPinyin = "kōng",
        targetTranslation = "Kosong / langit",
        correctAnswer = "Kosong / langit",
        audioToSpeak = "空",
        pictureOptions = listOf(
            PictureOption("u94_s5_p1_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u94_s5_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u94_s5_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u94_s5_p1_q3_pc1_opt4", "Kosong / langit", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u94_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u94_s5_p1_m3_1", "土", "tǔ", "Tanah"),
            MatchPairItem("u94_s5_p1_m3_2", "干", "gān", "Kering"),
            MatchPairItem("u94_s5_p1_m3_3", "空", "kōng", "Kosong / langit")
        )
    ),

    Exercise(
        id = "u94_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tanah",
        sentenceWithBlank = "土 (________)",
        targetHanzi = "土",
        targetPinyin = "tǔ",
        correctAnswer = "tu",
        keyboardKeys = listOf("t", "u", "a", "e", "i", "o", "n", "g", "h", "s", "l", "m"),
        audioToSpeak = "土"
    ),

    Exercise(
        id = "u94_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kering",
        sentenceWithBlank = "干 (________)",
        targetHanzi = "干",
        targetPinyin = "gān",
        correctAnswer = "gan",
        keyboardKeys = listOf("g", "a", "n", "e", "i", "o", "u", "h", "s", "t", "l", "m"),
        audioToSpeak = "干"
    ),

    Exercise(
        id = "u94_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "衣服 已经 干 了。",
        targetPinyin = "Yīfu yǐjīng gān le.",
        targetTranslation = "Pakaiannya sudah kering.",
        correctAnswer = "Pakaiannya sudah kering.",
        audioToSpeak = "衣服已经干了。",
        options = listOf(
            "Pakaiannya sudah kering.",
            "Angin malam hari agak sejuk.",
            "Di langit ada banyak awan putih.",
            "Kami mencintai alam semesta."
        )
    ),

    Exercise(
        id = "u94_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "杯子 里 是 空 的。",
        targetPinyin = "Bēizi lǐ shì kōng de.",
        targetTranslation = "Di dalam gelas itu kosong.",
        correctAnswer = "Di dalam gelas itu kosong.",
        illustrationRes = 0,
        audioToSpeak = "杯子里是空的。",
        options = listOf(
            "Di dalam gelas itu kosong.",
            "Tanah di sini terlalu kering.",
            "Di dalam kelas kosong, tidak ada orang.",
            "Hati-hati jangan bermain api!"
        )
    ),

    Exercise(
        id = "u94_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pakaiannya sudah kering.",
        targetHanzi = "衣服 已经 干 了。",
        targetPinyin = "Yīfu yǐjīng gān le.",
        wordChips = listOf("了。:le.", "衣服:Yīfu", "已经:yǐjīng", "干:gān"),
        correctAnswer = "衣服,已经,干,了。",
        illustrationRes = 0,
        audioToSpeak = "衣服已经干了。"
    ),

    Exercise(
        id = "u94_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam gelas itu kosong.",
        targetHanzi = "杯子 里 是 空 的。",
        targetPinyin = "Bēizi lǐ shì kōng de.",
        wordChips = listOf("空:kōng", "里:lǐ", "是:shì", "杯子:Bēizi", "的。:de."),
        correctAnswer = "杯子,里,是,空,的。",
        audioToSpeak = "杯子里是空的。"
    )
)

val bab94Stage5Part2Exercises = listOf(
    Exercise(
        id = "u94_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "干",
        targetPinyin = "gān",
        targetTranslation = "Kering",
        correctAnswer = "Kering",
        audioToSpeak = "干",
        pictureOptions = listOf(
            PictureOption("u94_s5_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u94_s5_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u94_s5_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u94_s5_p2_opt1_1", "Kering", "", R.drawable.art_weather_hot, true)
        )
    ),

    Exercise(
        id = "u94_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "空",
        targetPinyin = "kōng",
        targetTranslation = "Kosong / langit",
        correctAnswer = "Kosong / langit",
        audioToSpeak = "空",
        pictureOptions = listOf(
            PictureOption("u94_s5_p2_opt2_1", "Kosong / langit", "", R.drawable.art_weather_sunny, true),
            PictureOption("u94_s5_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u94_s5_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u94_s5_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u94_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "土",
        targetPinyin = "tǔ",
        targetTranslation = "Tanah",
        correctAnswer = "Tanah",
        audioToSpeak = "土",
        pictureOptions = listOf(
            PictureOption("u94_s5_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_food_tea, false),
            PictureOption("u94_s5_p2_q3_pc1_opt1", "Tanah", "", R.drawable.art_nature_flower, true),
            PictureOption("u94_s5_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u94_s5_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u94_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u94_s5_p2_m3_1", "土", "tǔ", "Tanah"),
            MatchPairItem("u94_s5_p2_m3_2", "干", "gān", "Kering"),
            MatchPairItem("u94_s5_p2_m3_3", "空", "kōng", "Kosong / langit")
        )
    ),

    Exercise(
        id = "u94_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kering",
        sentenceWithBlank = "干 (________)",
        targetHanzi = "干",
        targetPinyin = "gān",
        correctAnswer = "gan",
        keyboardKeys = listOf("g", "a", "n", "e", "i", "o", "u", "h", "s", "t", "l", "m"),
        audioToSpeak = "干"
    ),

    Exercise(
        id = "u94_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kosong / langit",
        sentenceWithBlank = "空 (________)",
        targetHanzi = "空",
        targetPinyin = "kōng",
        correctAnswer = "kong",
        keyboardKeys = listOf("k", "o", "n", "g", "a", "e", "i", "u", "h", "s", "t", "l"),
        audioToSpeak = "空"
    ),

    Exercise(
        id = "u94_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 的 土 太 干 了。",
        targetPinyin = "Zhèlǐ de tǔ tài gān le.",
        targetTranslation = "Tanah di sini terlalu kering.",
        correctAnswer = "Tanah di sini terlalu kering.",
        audioToSpeak = "这里的土太干了。",
        options = listOf(
            "Tanah di sini terlalu kering.",
            "Di langit ada banyak awan putih.",
            "Kami mencintai alam semesta.",
            "Angin bertiup lembut melewati daun-daun."
        )
    ),

    Exercise(
        id = "u94_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "教室 里 空 了 没有 人。",
        targetPinyin = "Jiàoshì lǐ kōng le méiyǒu rén.",
        targetTranslation = "Di dalam kelas kosong, tidak ada orang.",
        correctAnswer = "Di dalam kelas kosong, tidak ada orang.",
        illustrationRes = 0,
        audioToSpeak = "教室里空了没有人。",
        options = listOf(
            "Di dalam kelas kosong, tidak ada orang.",
            "Tanah di sini terlalu kering.",
            "Hati-hati jangan bermain api!",
            "Di dapur ada banyak asap."
        )
    ),

    Exercise(
        id = "u94_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tanah di sini terlalu kering.",
        targetHanzi = "这里 的 土 太 干 了。",
        targetPinyin = "Zhèlǐ de tǔ tài gān le.",
        wordChips = listOf("干:gān", "的:de", "太:tài", "土:tǔ", "了。:le.", "这里:Zhèlǐ"),
        correctAnswer = "这里,的,土,太,干,了。",
        illustrationRes = 0,
        audioToSpeak = "这里的土太干了。"
    ),

    Exercise(
        id = "u94_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam kelas kosong, tidak ada orang.",
        targetHanzi = "教室 里 空 了 没有 人。",
        targetPinyin = "Jiàoshì lǐ kōng le méiyǒu rén.",
        wordChips = listOf("空:kōng", "人。:rén.", "里:lǐ", "没有:méiyǒu", "教室:Jiàoshì", "了:le"),
        correctAnswer = "教室,里,空,了,没有,人。",
        audioToSpeak = "教室里空了没有人。"
    )
)
