package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab77Stage2Part1Exercises = listOf(
    Exercise(
        id = "u77_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我乘坐地铁上班。",
        targetPinyin = "Wǒ chéngzuò dìtiě shàngbān.",
        targetTranslation = "Saya naik kereta bawah tanah ke kantor.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("地铁:dìtiě", "我:Wǒ", "乘坐:chéngzuò", "上班。:shàngbān."),
        correctAnswer = "我,乘坐,地铁,上班。",
        audioToSpeak = "我乘坐地铁上班。"
    ),
    Exercise(
        id = "u77_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "箱子里装满了。",
        targetPinyin = "Xiāngzi lǐ zhuāng mǎn le.",
        targetTranslation = "Di dalam koper sudah dimuat penuh.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了。:le.", "满:mǎn", "装:zhuāng", "箱子:Xiāngzi", "里:lǐ"),
        correctAnswer = "箱子,里,装,满,了。",
        audioToSpeak = "箱子里装满了。"
    ),
    Exercise(
        id = "u77_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我乘坐地铁上班。",
        targetPinyin = "Wǒ chéngzuò dìtiě shàngbān.",
        targetTranslation = "Saya naik kereta bawah tanah ke kantor.",
        sentenceWithBlank = "____ 乘坐 地铁 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "上班。:shàngbān.", "地铁:dìtiě", "乘坐:chéngzuò"),
        correctAnswer = "我,上班。",
        audioToSpeak = "我乘坐地铁上班。"
    ),
    Exercise(
        id = "u77_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "箱子里装满了。",
        targetPinyin = "Xiāngzi lǐ zhuāng mǎn le.",
        targetTranslation = "Di dalam koper sudah dimuat penuh.",
        sentenceWithBlank = "____ 里 装 满 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("箱子:Xiāngzi", "了。:le.", "满:mǎn", "装:zhuāng"),
        correctAnswer = "箱子,了。",
        audioToSpeak = "箱子里装满了。"
    ),
    Exercise(
        id = "u77_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "乘坐",
        targetPinyin = "chéngzuò",
        targetTranslation = "Naik kendaraan",
        correctAnswer = "Naik kendaraan",
        audioToSpeak = "乘坐",
        pictureOptions = listOf(
            PictureOption("u77_s2_p1_opt1_1", "Naik kendaraan", "", R.drawable.art_trans_car, true),
            PictureOption("u77_s2_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u77_s2_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u77_s2_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u77_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "超过",
        targetPinyin = "chāoguò",
        targetTranslation = "Melampaui / melebihi",
        correctAnswer = "Melampaui / melebihi",
        audioToSpeak = "超过",
        pictureOptions = listOf(
            PictureOption("u77_s2_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u77_s2_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u77_s2_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u77_s2_p1_opt2_1", "Melampaui / melebihi", "", R.drawable.art_gram_future, true)
        )
    ),

    Exercise(
        id = "u77_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "装",
        targetPinyin = "zhuāng",
        targetTranslation = "Memuat / memasang",
        correctAnswer = "Memuat / memasang",
        audioToSpeak = "装",
        pictureOptions = listOf(
            PictureOption("u77_s2_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u77_s2_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u77_s2_p1_q3_pc1_opt1", "Memuat / memasang", "", R.drawable.art_eval_trophy, true),
            PictureOption("u77_s2_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u77_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u77_s2_p1_m3_1", "乘坐", "chéngzuò", "Naik kendaraan"),
            MatchPairItem("u77_s2_p1_m3_2", "超过", "chāoguò", "Melampaui / melebihi"),
            MatchPairItem("u77_s2_p1_m3_3", "装", "zhuāng", "Memuat / memasang")
        )
    ),

    Exercise(
        id = "u77_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Naik kendaraan",
        sentenceWithBlank = "乘坐 (________)",
        targetHanzi = "乘坐",
        targetPinyin = "chéngzuò",
        correctAnswer = "chengzuo",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "z", "u", "o", "a", "i", "s", "t"),
        audioToSpeak = "乘坐"
    ),

    Exercise(
        id = "u77_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Melampaui / melebihi",
        sentenceWithBlank = "超过 (________)",
        targetHanzi = "超过",
        targetPinyin = "chāoguò",
        correctAnswer = "chaoguo",
        keyboardKeys = listOf("c", "h", "a", "o", "g", "u", "e", "i", "n", "s", "t", "l"),
        audioToSpeak = "超过"
    ),

    Exercise(
        id = "u77_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 乘坐 地铁 上班。",
        targetPinyin = "Wǒ chéngzuò dìtiě shàngbān.",
        targetTranslation = "Saya naik kereta bawah tanah ke kantor.",
        correctAnswer = "Saya naik kereta bawah tanah ke kantor.",
        audioToSpeak = "我乘坐地铁上班。",
        options = listOf(
            "Saya naik kereta bawah tanah ke kantor.",
            "Suhu hari ini melebihi tiga puluh derajat.",
            "Tas ini bisa memuat banyak barang.",
            "Pertandingan dijeda sementara."
        )
    ),

    Exercise(
        id = "u77_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "箱子 里 装 满 了。",
        targetPinyin = "Xiāngzi lǐ zhuāng mǎn le.",
        targetTranslation = "Di dalam koper sudah dimuat penuh.",
        correctAnswer = "Di dalam koper sudah dimuat penuh.",
        illustrationRes = 0,
        audioToSpeak = "箱子里装满了。",
        options = listOf(
            "Di dalam koper sudah dimuat penuh.",
            "Gerakannya sangat cepat.",
            "Kita perlu membuat ulang rencana ini dari awal.",
            "Tolong jeda sebentar, saya mau istirahat."
        )
    ),

    Exercise(
        id = "u77_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya naik kereta bawah tanah ke kantor.",
        targetHanzi = "我 乘坐 地铁 上班。",
        targetPinyin = "Wǒ chéngzuò dìtiě shàngbān.",
        wordChips = listOf("地铁:dìtiě", "我:Wǒ", "乘坐:chéngzuò", "上班。:shàngbān."),
        correctAnswer = "我,乘坐,地铁,上班。",
        illustrationRes = 0,
        audioToSpeak = "我乘坐地铁上班。"
    ),

    Exercise(
        id = "u77_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam koper sudah dimuat penuh.",
        targetHanzi = "箱子 里 装 满 了。",
        targetPinyin = "Xiāngzi lǐ zhuāng mǎn le.",
        wordChips = listOf("了。:le.", "满:mǎn", "装:zhuāng", "箱子:Xiāngzi", "里:lǐ"),
        correctAnswer = "箱子,里,装,满,了。",
        audioToSpeak = "箱子里装满了。"
    )
)

val bab77Stage2Part2Exercises = listOf(
    Exercise(
        id = "u77_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "超过",
        targetPinyin = "chāoguò",
        targetTranslation = "Melampaui / melebihi",
        correctAnswer = "Melampaui / melebihi",
        audioToSpeak = "超过",
        pictureOptions = listOf(
            PictureOption("u77_s2_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u77_s2_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u77_s2_p2_opt1_1", "Melampaui / melebihi", "", R.drawable.art_gram_future, true),
            PictureOption("u77_s2_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u77_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "装",
        targetPinyin = "zhuāng",
        targetTranslation = "Memuat / memasang",
        correctAnswer = "Memuat / memasang",
        audioToSpeak = "装",
        pictureOptions = listOf(
            PictureOption("u77_s2_p2_opt2_1", "Memuat / memasang", "", R.drawable.art_eval_trophy, true),
            PictureOption("u77_s2_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u77_s2_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u77_s2_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u77_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "乘坐",
        targetPinyin = "chéngzuò",
        targetTranslation = "Naik kendaraan",
        correctAnswer = "Naik kendaraan",
        audioToSpeak = "乘坐",
        pictureOptions = listOf(
            PictureOption("u77_s2_p2_q3_pc1_opt2", "Naik kendaraan", "", R.drawable.art_trans_car, true),
            PictureOption("u77_s2_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u77_s2_p2_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u77_s2_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u77_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u77_s2_p2_m3_1", "乘坐", "chéngzuò", "Naik kendaraan"),
            MatchPairItem("u77_s2_p2_m3_2", "超过", "chāoguò", "Melampaui / melebihi"),
            MatchPairItem("u77_s2_p2_m3_3", "装", "zhuāng", "Memuat / memasang")
        )
    ),

    Exercise(
        id = "u77_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Melampaui / melebihi",
        sentenceWithBlank = "超过 (________)",
        targetHanzi = "超过",
        targetPinyin = "chāoguò",
        correctAnswer = "chaoguo",
        keyboardKeys = listOf("c", "h", "a", "o", "g", "u", "e", "i", "n", "s", "t", "l"),
        audioToSpeak = "超过"
    ),

    Exercise(
        id = "u77_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memuat / memasang",
        sentenceWithBlank = "装 (________)",
        targetHanzi = "装",
        targetPinyin = "zhuāng",
        correctAnswer = "zhuang",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "g", "e", "i", "o", "s", "t", "l"),
        audioToSpeak = "装"
    ),

    Exercise(
        id = "u77_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 的 温度 超过 三十 度。",
        targetPinyin = "Jīntiān de wēndù chāoguò sānshí dù.",
        targetTranslation = "Suhu hari ini melebihi tiga puluh derajat.",
        correctAnswer = "Suhu hari ini melebihi tiga puluh derajat.",
        audioToSpeak = "今天的温度超过三十度。",
        options = listOf(
            "Suhu hari ini melebihi tiga puluh derajat.",
            "Tas ini bisa memuat banyak barang.",
            "Pertandingan dijeda sementara.",
            "Gerakannya sangat cepat."
        )
    ),

    Exercise(
        id = "u77_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 包 可以 装 很多 东西。",
        targetPinyin = "Zhège bāo kěyǐ zhuāng hěnduō dōngxi.",
        targetTranslation = "Tas ini bisa memuat banyak barang.",
        correctAnswer = "Tas ini bisa memuat banyak barang.",
        illustrationRes = 0,
        audioToSpeak = "这个包可以装很多东西。",
        options = listOf(
            "Tas ini bisa memuat banyak barang.",
            "Kita perlu membuat ulang rencana ini dari awal.",
            "Tolong jeda sebentar, saya mau istirahat.",
            "Di sini semuanya baik-baik saja."
        )
    ),

    Exercise(
        id = "u77_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Suhu hari ini melebihi tiga puluh derajat.",
        targetHanzi = "今天 的 温度 超过 三十 度。",
        targetPinyin = "Jīntiān de wēndù chāoguò sānshí dù.",
        wordChips = listOf("温度:wēndù", "超过:chāoguò", "度。:dù.", "三十:sānshí", "的:de", "今天:Jīntiān"),
        correctAnswer = "今天,的,温度,超过,三十,度。",
        illustrationRes = 0,
        audioToSpeak = "今天的温度超过三十度。"
    ),

    Exercise(
        id = "u77_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tas ini bisa memuat banyak barang.",
        targetHanzi = "这个 包 可以 装 很多 东西。",
        targetPinyin = "Zhège bāo kěyǐ zhuāng hěnduō dōngxi.",
        wordChips = listOf("东西。:dōngxi.", "包:bāo", "很多:hěnduō", "可以:kěyǐ", "这个:Zhège", "装:zhuāng"),
        correctAnswer = "这个,包,可以,装,很多,东西。",
        audioToSpeak = "这个包可以装很多东西。"
    )
)
