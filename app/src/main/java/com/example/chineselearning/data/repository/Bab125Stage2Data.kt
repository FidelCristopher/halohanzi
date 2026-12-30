package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab125Stage2Part1Exercises = listOf(
    Exercise(
        id = "u125_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "出门别忘锁门。",
        targetPinyin = "Chūmén bié wàng suǒ mén.",
        targetTranslation = "Keluar rumah jangan lupa mengunci pintu.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("别:bié", "出门:Chūmén", "忘:wàng", "门。:mén.", "锁:suǒ"),
        correctAnswer = "出门,别,忘,锁,门。",
        audioToSpeak = "出门别忘锁门。"
    ),
    Exercise(
        id = "u125_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个杯子漏水了。",
        targetPinyin = "Zhège bēizi lòu shuǐ le.",
        targetTranslation = "Gelas ini bocor air.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("水:shuǐ", "杯子:bēizi", "了。:le.", "这个:Zhège", "漏:lòu"),
        correctAnswer = "这个,杯子,漏,水,了。",
        audioToSpeak = "这个杯子漏水了。"
    ),
    Exercise(
        id = "u125_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "出门别忘锁门。",
        targetPinyin = "Chūmén bié wàng suǒ mén.",
        targetTranslation = "Keluar rumah jangan lupa mengunci pintu.",
        sentenceWithBlank = "____ 别 忘 锁 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("出门:Chūmén", "门。:mén.", "别:bié", "忘:wàng"),
        correctAnswer = "出门,门。",
        audioToSpeak = "出门别忘锁门。"
    ),
    Exercise(
        id = "u125_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个杯子漏水了。",
        targetPinyin = "Zhège bēizi lòu shuǐ le.",
        targetTranslation = "Gelas ini bocor air.",
        sentenceWithBlank = "____ 杯子 漏 水 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "了。:le.", "水:shuǐ", "杯子:bēizi"),
        correctAnswer = "这个,了。",
        audioToSpeak = "这个杯子漏水了。"
    ),
    Exercise(
        id = "u125_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "锁",
        targetPinyin = "suǒ",
        targetTranslation = "Kunci / mengunci",
        correctAnswer = "Kunci / mengunci",
        audioToSpeak = "锁",
        pictureOptions = listOf(
            PictureOption("u125_s2_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u125_s2_p1_opt1_1", "Kunci / mengunci", "", R.drawable.art_cal_today, true),
            PictureOption("u125_s2_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u125_s2_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u125_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "漏",
        targetPinyin = "lòu",
        targetTranslation = "Bocor",
        correctAnswer = "Bocor",
        audioToSpeak = "漏",
        pictureOptions = listOf(
            PictureOption("u125_s2_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u125_s2_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u125_s2_p1_opt2_1", "Bocor", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u125_s2_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u125_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "维修",
        targetPinyin = "wéixiū",
        targetTranslation = "Memperbaiki / perawatan",
        correctAnswer = "Memperbaiki / perawatan",
        audioToSpeak = "维修",
        pictureOptions = listOf(
            PictureOption("u125_s2_p1_q3_pc1_opt3", "Memperbaiki / perawatan", "", R.drawable.art_digi_internet, true),
            PictureOption("u125_s2_p1_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u125_s2_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u125_s2_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u125_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u125_s2_p1_m3_1", "锁", "suǒ", "Kunci / mengunci"),
            MatchPairItem("u125_s2_p1_m3_2", "漏", "lòu", "Bocor"),
            MatchPairItem("u125_s2_p1_m3_3", "维修", "wéixiū", "Memperbaiki / perawatan")
        )
    ),

    Exercise(
        id = "u125_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kunci / mengunci",
        sentenceWithBlank = "锁 (________)",
        targetHanzi = "锁",
        targetPinyin = "suǒ",
        correctAnswer = "suo",
        keyboardKeys = listOf("s", "u", "o", "a", "e", "i", "n", "g", "h", "t", "l", "m"),
        audioToSpeak = "锁"
    ),

    Exercise(
        id = "u125_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bocor",
        sentenceWithBlank = "漏 (________)",
        targetHanzi = "漏",
        targetPinyin = "lòu",
        correctAnswer = "lou",
        keyboardKeys = listOf("l", "o", "u", "a", "e", "i", "n", "g", "h", "s", "t", "m"),
        audioToSpeak = "漏"
    ),

    Exercise(
        id = "u125_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出门 别 忘 锁 门。",
        targetPinyin = "Chūmén bié wàng suǒ mén.",
        targetTranslation = "Keluar rumah jangan lupa mengunci pintu.",
        correctAnswer = "Keluar rumah jangan lupa mengunci pintu.",
        audioToSpeak = "出门别忘锁门。",
        options = listOf(
            "Keluar rumah jangan lupa mengunci pintu.",
            "Komputer rusak, perlu dibawa untuk diperbaiki.",
            "Tolong periksa apakah jendela sudah terkunci dengan baik?",
            "Saya memerlukan satu set perkakas."
        )
    ),

    Exercise(
        id = "u125_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 杯子 漏 水 了。",
        targetPinyin = "Zhège bēizi lòu shuǐ le.",
        targetTranslation = "Gelas ini bocor air.",
        correctAnswer = "Gelas ini bocor air.",
        illustrationRes = 0,
        audioToSpeak = "这个杯子漏水了。",
        options = listOf(
            "Gelas ini bocor air.",
            "Akhir pekan saya membantu ibu mengerjakan pekerjaan rumah.",
            "Ayah memperbaiki kursi yang rusak dengan perkakas.",
            "Seluruh keluarga berbagi pekerjaan rumah bersama sangat menyenangkan."
        )
    ),

    Exercise(
        id = "u125_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Keluar rumah jangan lupa mengunci pintu.",
        targetHanzi = "出门 别 忘 锁 门。",
        targetPinyin = "Chūmén bié wàng suǒ mén.",
        wordChips = listOf("别:bié", "出门:Chūmén", "忘:wàng", "门。:mén.", "锁:suǒ"),
        correctAnswer = "出门,别,忘,锁,门。",
        illustrationRes = 0,
        audioToSpeak = "出门别忘锁门。"
    ),

    Exercise(
        id = "u125_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Gelas ini bocor air.",
        targetHanzi = "这个 杯子 漏 水 了。",
        targetPinyin = "Zhège bēizi lòu shuǐ le.",
        wordChips = listOf("水:shuǐ", "杯子:bēizi", "了。:le.", "这个:Zhège", "漏:lòu"),
        correctAnswer = "这个,杯子,漏,水,了。",
        audioToSpeak = "这个杯子漏水了。"
    )
)

val bab125Stage2Part2Exercises = listOf(
    Exercise(
        id = "u125_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "漏",
        targetPinyin = "lòu",
        targetTranslation = "Bocor",
        correctAnswer = "Bocor",
        audioToSpeak = "漏",
        pictureOptions = listOf(
            PictureOption("u125_s2_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u125_s2_p2_opt1_1", "Bocor", "", R.drawable.art_rel_care, true),
            PictureOption("u125_s2_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u125_s2_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u125_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "维修",
        targetPinyin = "wéixiū",
        targetTranslation = "Memperbaiki / perawatan",
        correctAnswer = "Memperbaiki / perawatan",
        audioToSpeak = "维修",
        pictureOptions = listOf(
            PictureOption("u125_s2_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u125_s2_p2_opt2_1", "Memperbaiki / perawatan", "", R.drawable.art_digi_internet, true),
            PictureOption("u125_s2_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u125_s2_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u125_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "锁",
        targetPinyin = "suǒ",
        targetTranslation = "Kunci / mengunci",
        correctAnswer = "Kunci / mengunci",
        audioToSpeak = "锁",
        pictureOptions = listOf(
            PictureOption("u125_s2_p2_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u125_s2_p2_q3_pc1_opt2", "Kunci / mengunci", "", R.drawable.art_cal_today, true),
            PictureOption("u125_s2_p2_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u125_s2_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u125_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u125_s2_p2_m3_1", "锁", "suǒ", "Kunci / mengunci"),
            MatchPairItem("u125_s2_p2_m3_2", "漏", "lòu", "Bocor"),
            MatchPairItem("u125_s2_p2_m3_3", "维修", "wéixiū", "Memperbaiki / perawatan")
        )
    ),

    Exercise(
        id = "u125_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bocor",
        sentenceWithBlank = "漏 (________)",
        targetHanzi = "漏",
        targetPinyin = "lòu",
        correctAnswer = "lou",
        keyboardKeys = listOf("l", "o", "u", "a", "e", "i", "n", "g", "h", "s", "t", "m"),
        audioToSpeak = "漏"
    ),

    Exercise(
        id = "u125_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memperbaiki / perawatan",
        sentenceWithBlank = "维修 (________)",
        targetHanzi = "维修",
        targetPinyin = "wéixiū",
        correctAnswer = "weixiu",
        keyboardKeys = listOf("w", "e", "i", "x", "u", "a", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "维修"
    ),

    Exercise(
        id = "u125_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "电脑 坏 了 需要 送去 维修。",
        targetPinyin = "Diànnǎo huài le xūyào sòngqù wéixiū.",
        targetTranslation = "Komputer rusak, perlu dibawa untuk diperbaiki.",
        correctAnswer = "Komputer rusak, perlu dibawa untuk diperbaiki.",
        audioToSpeak = "电脑坏了需要送去维修。",
        options = listOf(
            "Komputer rusak, perlu dibawa untuk diperbaiki.",
            "Tolong periksa apakah jendela sudah terkunci dengan baik?",
            "Saya memerlukan satu set perkakas.",
            "Akhir pekan saya membantu ibu mengerjakan pekerjaan rumah."
        )
    ),

    Exercise(
        id = "u125_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 检查 一下 窗户 锁好 了吗？",
        targetPinyin = "Qǐng jiǎnchá yíxià chuānghu suǒhǎo lema?",
        targetTranslation = "Tolong periksa apakah jendela sudah terkunci dengan baik?",
        correctAnswer = "Tolong periksa apakah jendela sudah terkunci dengan baik?",
        illustrationRes = 0,
        audioToSpeak = "请检查一下窗户锁好了吗？",
        options = listOf(
            "Tolong periksa apakah jendela sudah terkunci dengan baik?",
            "Ayah memperbaiki kursi yang rusak dengan perkakas.",
            "Seluruh keluarga berbagi pekerjaan rumah bersama sangat menyenangkan.",
            "Kamu punya sebuah paket baru."
        )
    ),

    Exercise(
        id = "u125_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Komputer rusak, perlu dibawa untuk diperbaiki.",
        targetHanzi = "电脑 坏 了 需要 送去 维修。",
        targetPinyin = "Diànnǎo huài le xūyào sòngqù wéixiū.",
        wordChips = listOf("维修。:wéixiū.", "电脑:Diànnǎo", "坏:huài", "了:le", "送去:sòngqù", "需要:xūyào"),
        correctAnswer = "电脑,坏,了,需要,送去,维修。",
        illustrationRes = 0,
        audioToSpeak = "电脑坏了需要送去维修。"
    ),

    Exercise(
        id = "u125_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong periksa apakah jendela sudah terkunci dengan baik?",
        targetHanzi = "请 检查 一下 窗户 锁好 了吗？",
        targetPinyin = "Qǐng jiǎnchá yíxià chuānghu suǒhǎo lema?",
        wordChips = listOf("请:Qǐng", "检查:jiǎnchá", "锁好:suǒhǎo", "一下:yíxià", "窗户:chuānghu", "了吗？:lema?"),
        correctAnswer = "请,检查,一下,窗户,锁好,了吗？",
        audioToSpeak = "请检查一下窗户锁好了吗？"
    )
)
