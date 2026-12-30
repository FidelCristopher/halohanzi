package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab230Stage6Part1Exercises = listOf(
    Exercise(
        id = "u230_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请问各位需要点什么茶水或酒水",
        targetPinyin = "Qǐngwèn gèwèi xūyào diǎn shénme cháshuǐ huò jiǔshuǐ",
        targetTranslation = "Permisi Bapak Ibu ingin memesan teh atau minuman apa?",
        dialogueSpeakerText = "中国跳水队在国际赛场上屡创佳绩",
        dialogueSpeakerPinyin = "Zhōngguó tiàoshuǐ duì zài guójì sàichǎng shàng lǚchuàngjiājì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("茶水:cháshuǐ", "请问:Qǐngwèn", "酒水:jiǔshuǐ", "需要:xūyào", "点:diǎn", "什么:shénme", "或:huò", "各位:gèwèi"),
        correctAnswer = "请问,各位,需要,点,什么,茶水,或,酒水",
        audioToSpeak = "请问各位需要点什么茶水或酒水"
    ),
    Exercise(
        id = "u230_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "中国跳水队在国际赛场上屡创佳绩",
        targetPinyin = "Zhōngguó tiàoshuǐ duì zài guójì sàichǎng shàng lǚchuàngjiājì",
        targetTranslation = "Tim loncat indah Tiongkok berulang kali meraih prestasi gemilang.",
        dialogueSpeakerText = "请问各位需要点什么茶水或酒水",
        dialogueSpeakerPinyin = "Qǐngwèn gèwèi xūyào diǎn shénme cháshuǐ huò jiǔshuǐ",
        dialogueBlankIsFirst = false,
        wordChips = listOf("在:zài", "队:duì", "赛场:sàichǎng", "上:shàng", "中国:Zhōngguó", "屡创佳绩:lǚchuàngjiājì", "跳水:tiàoshuǐ", "国际:guójì"),
        correctAnswer = "中国,跳水,队,在,国际,赛场,上,屡创佳绩",
        audioToSpeak = "中国跳水队在国际赛场上屡创佳绩"
    ),
    Exercise(
        id = "u230_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请问各位需要点什么茶水或酒水",
        targetPinyin = "Qǐngwèn gèwèi xūyào diǎn shénme cháshuǐ huò jiǔshuǐ",
        targetTranslation = "Permisi Bapak Ibu ingin memesan teh atau minuman apa?",
        sentenceWithBlank = "____ 各位 需要 点 什么 茶水 或 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请问:Qǐngwèn", "酒水:jiǔshuǐ", "茶水:cháshuǐ", "需要:xūyào"),
        correctAnswer = "请问,酒水",
        audioToSpeak = "请问各位需要点什么茶水或酒水"
    ),
    Exercise(
        id = "u230_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "中国跳水队在国际赛场上屡创佳绩",
        targetPinyin = "Zhōngguó tiàoshuǐ duì zài guójì sàichǎng shàng lǚchuàngjiājì",
        targetTranslation = "Tim loncat indah Tiongkok berulang kali meraih prestasi gemilang.",
        sentenceWithBlank = "____ 跳水 队 在 国际 赛场 上 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("中国:Zhōngguó", "屡创佳绩:lǚchuàngjiājì", "在:zài", "队:duì"),
        correctAnswer = "中国,屡创佳绩",
        audioToSpeak = "中国跳水队在国际赛场上屡创佳绩"
    ),
    Exercise(
        id = "u230_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "酒水",
        targetPinyin = "jiǔshuǐ",
        targetTranslation = "minuman (di restoran)",
        correctAnswer = "minuman (di restoran)",
        audioToSpeak = "酒水",
        pictureOptions = listOf(
            PictureOption("u230_s6_p1_opt1_1", "minuman (di restoran)", "", R.drawable.art_food_tea, true),
            PictureOption("u230_s6_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u230_s6_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u230_s6_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u230_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "跳水",
        targetPinyin = "tiàoshuǐ",
        targetTranslation = "loncat indah (olahraga)",
        correctAnswer = "loncat indah (olahraga)",
        audioToSpeak = "跳水",
        pictureOptions = listOf(
            PictureOption("u230_s6_p1_opt2_1", "loncat indah (olahraga)", "", R.drawable.art_sport_swim, true),
            PictureOption("u230_s6_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u230_s6_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u230_s6_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u230_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "图像",
        targetPinyin = "túxiàng",
        targetTranslation = "citra / gambar digital",
        correctAnswer = "citra / gambar digital",
        audioToSpeak = "图像",
        pictureOptions = listOf(
            PictureOption("u230_s6_p1_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u230_s6_p1_q3_pc1_opt1", "citra / gambar digital", "", R.drawable.art_digi_camera, true),
            PictureOption("u230_s6_p1_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u230_s6_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u230_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u230_s6_p1_m3_1", "酒水", "jiǔshuǐ", "minuman (di restoran)"),
            MatchPairItem("u230_s6_p1_m3_2", "跳水", "tiàoshuǐ", "loncat indah (olahraga)"),
            MatchPairItem("u230_s6_p1_m3_3", "图像", "túxiàng", "citra / gambar digital")
        )
    ),

    Exercise(
        id = "u230_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "minuman (di restoran)",
        sentenceWithBlank = "酒水 (________)",
        targetHanzi = "酒水",
        targetPinyin = "jiǔshuǐ",
        correctAnswer = "jiushui",
        keyboardKeys = listOf("j", "i", "u", "s", "h", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "酒水"
    ),

    Exercise(
        id = "u230_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "loncat indah (olahraga)",
        sentenceWithBlank = "跳水 (________)",
        targetHanzi = "跳水",
        targetPinyin = "tiàoshuǐ",
        correctAnswer = "tiaoshui",
        keyboardKeys = listOf("t", "i", "a", "o", "s", "h", "u", "e", "n", "g", "l", "m"),
        audioToSpeak = "跳水"
    ),

    Exercise(
        id = "u230_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请问 各位 需要 点 什么 茶水 或 酒水",
        targetPinyin = "Qǐngwèn gèwèi xūyào diǎn shénme cháshuǐ huò jiǔshuǐ",
        targetTranslation = "Permisi Bapak Ibu ingin memesan teh atau minuman apa?",
        correctAnswer = "Permisi Bapak Ibu ingin memesan teh atau minuman apa?",
        audioToSpeak = "请问各位需要点什么茶水或酒水",
        options = listOf(
            "Permisi Bapak Ibu ingin memesan teh atau minuman apa?",
            "Angin sepoi bertiup, permukaan air tenang beriak-riak.",
            "Air limbah kota wajib melalui proses pemurnian sebelum dibuang.",
            "Musim gugur padi yang bernas menyambut musim panen."
        )
    ),

    Exercise(
        id = "u230_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "中国 跳水 队 在 国际 赛场 上 屡创佳绩",
        targetPinyin = "Zhōngguó tiàoshuǐ duì zài guójì sàichǎng shàng lǚchuàngjiājì",
        targetTranslation = "Tim loncat indah Tiongkok berulang kali meraih prestasi gemilang.",
        correctAnswer = "Tim loncat indah Tiongkok berulang kali meraih prestasi gemilang.",
        illustrationRes = 0,
        audioToSpeak = "中国跳水队在国际赛场上屡创佳绩",
        options = listOf(
            "Tim loncat indah Tiongkok berulang kali meraih prestasi gemilang.",
            "Permisi Bapak Ibu ingin memesan teh atau minuman apa?",
            "Warna gambar yang diambil kamera ini sangat nyata.",
            "Final loncat indah tadi malam atlet masuk air nyaris tanpa cipratan."
        )
    ),

    Exercise(
        id = "u230_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Permisi Bapak Ibu ingin memesan teh atau minuman apa?",
        targetHanzi = "请问 各位 需要 点 什么 茶水 或 酒水",
        targetPinyin = "Qǐngwèn gèwèi xūyào diǎn shénme cháshuǐ huò jiǔshuǐ",
        wordChips = listOf("茶水:cháshuǐ", "请问:Qǐngwèn", "酒水:jiǔshuǐ", "需要:xūyào", "点:diǎn", "什么:shénme", "或:huò", "各位:gèwèi"),
        correctAnswer = "请问,各位,需要,点,什么,茶水,或,酒水",
        illustrationRes = 0,
        audioToSpeak = "请问各位需要点什么茶水或酒水"
    ),

    Exercise(
        id = "u230_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tim loncat indah Tiongkok berulang kali meraih prestasi gemilang.",
        targetHanzi = "中国 跳水 队 在 国际 赛场 上 屡创佳绩",
        targetPinyin = "Zhōngguó tiàoshuǐ duì zài guójì sàichǎng shàng lǚchuàngjiājì",
        wordChips = listOf("在:zài", "队:duì", "赛场:sàichǎng", "上:shàng", "中国:Zhōngguó", "屡创佳绩:lǚchuàngjiājì", "跳水:tiàoshuǐ", "国际:guójì"),
        correctAnswer = "中国,跳水,队,在,国际,赛场,上,屡创佳绩",
        audioToSpeak = "中国跳水队在国际赛场上屡创佳绩"
    )
)

val bab230Stage6Part2Exercises = listOf(
    Exercise(
        id = "u230_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "跳水",
        targetPinyin = "tiàoshuǐ",
        targetTranslation = "loncat indah (olahraga)",
        correctAnswer = "loncat indah (olahraga)",
        audioToSpeak = "跳水",
        pictureOptions = listOf(
            PictureOption("u230_s6_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u230_s6_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u230_s6_p2_opt1_1", "loncat indah (olahraga)", "", R.drawable.art_sport_swim, true),
            PictureOption("u230_s6_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u230_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "图像",
        targetPinyin = "túxiàng",
        targetTranslation = "citra / gambar digital",
        correctAnswer = "citra / gambar digital",
        audioToSpeak = "图像",
        pictureOptions = listOf(
            PictureOption("u230_s6_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u230_s6_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u230_s6_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u230_s6_p2_opt2_1", "citra / gambar digital", "", R.drawable.art_digi_camera, true)
        )
    ),

    Exercise(
        id = "u230_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "酒水",
        targetPinyin = "jiǔshuǐ",
        targetTranslation = "minuman (di restoran)",
        correctAnswer = "minuman (di restoran)",
        audioToSpeak = "酒水",
        pictureOptions = listOf(
            PictureOption("u230_s6_p2_q3_pc1_opt4", "minuman (di restoran)", "", R.drawable.art_food_tea, true),
            PictureOption("u230_s6_p2_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u230_s6_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u230_s6_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u230_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u230_s6_p2_m3_1", "酒水", "jiǔshuǐ", "minuman (di restoran)"),
            MatchPairItem("u230_s6_p2_m3_2", "跳水", "tiàoshuǐ", "loncat indah (olahraga)"),
            MatchPairItem("u230_s6_p2_m3_3", "图像", "túxiàng", "citra / gambar digital")
        )
    ),

    Exercise(
        id = "u230_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "loncat indah (olahraga)",
        sentenceWithBlank = "跳水 (________)",
        targetHanzi = "跳水",
        targetPinyin = "tiàoshuǐ",
        correctAnswer = "tiaoshui",
        keyboardKeys = listOf("t", "i", "a", "o", "s", "h", "u", "e", "n", "g", "l", "m"),
        audioToSpeak = "跳水"
    ),

    Exercise(
        id = "u230_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "citra / gambar digital",
        sentenceWithBlank = "图像 (________)",
        targetHanzi = "图像",
        targetPinyin = "túxiàng",
        correctAnswer = "tuxiang",
        keyboardKeys = listOf("t", "u", "x", "i", "a", "n", "g", "e", "o", "h", "s", "l"),
        audioToSpeak = "图像"
    ),

    Exercise(
        id = "u230_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这款 相机 拍摄 的 图像 色彩 还原 非常 真实",
        targetPinyin = "Zhèkuǎn xiàngjī pāishè de túxiàng sècǎi huányuán fēicháng zhēnshí",
        targetTranslation = "Warna gambar yang diambil kamera ini sangat nyata.",
        correctAnswer = "Warna gambar yang diambil kamera ini sangat nyata.",
        audioToSpeak = "这款相机拍摄的图像色彩还原非常真实",
        options = listOf(
            "Warna gambar yang diambil kamera ini sangat nyata.",
            "Air limbah kota wajib melalui proses pemurnian sebelum dibuang.",
            "Musim gugur padi yang bernas menyambut musim panen.",
            "Pekerjaan baru ini bukan hanya gajinya bagus tapi prospeknya juga luas."
        )
    ),

    Exercise(
        id = "u230_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "昨晚 的 跳水 决赛 运动员 入水 几乎 没有 水花",
        targetPinyin = "Zuówǎn de tiàoshuǐ juésài yùndòngyuán rùshuǐ jīhū méiyǒu shuǐhuā",
        targetTranslation = "Final loncat indah tadi malam atlet masuk air nyaris tanpa cipratan.",
        correctAnswer = "Final loncat indah tadi malam atlet masuk air nyaris tanpa cipratan.",
        illustrationRes = 0,
        audioToSpeak = "昨晚的跳水决赛运动员入水几乎没有水花",
        options = listOf(
            "Final loncat indah tadi malam atlet masuk air nyaris tanpa cipratan.",
            "Tim loncat indah Tiongkok berulang kali meraih prestasi gemilang.",
            "Warna gambar yang diambil kamera ini sangat nyata.",
            "Musim gugur jalan setapak taman dipenuhi daun gugur keemasan."
        )
    ),

    Exercise(
        id = "u230_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Warna gambar yang diambil kamera ini sangat nyata.",
        targetHanzi = "这款 相机 拍摄 的 图像 色彩 还原 非常 真实",
        targetPinyin = "Zhèkuǎn xiàngjī pāishè de túxiàng sècǎi huányuán fēicháng zhēnshí",
        wordChips = listOf("相机:xiàngjī", "拍摄:pāishè", "图像:túxiàng", "这款:Zhèkuǎn", "的:de", "真实:zhēnshí", "还原:huányuán", "非常:fēicháng", "色彩:sècǎi"),
        correctAnswer = "这款,相机,拍摄,的,图像,色彩,还原,非常,真实",
        illustrationRes = 0,
        audioToSpeak = "这款相机拍摄的图像色彩还原非常真实"
    ),

    Exercise(
        id = "u230_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Final loncat indah tadi malam atlet masuk air nyaris tanpa cipratan.",
        targetHanzi = "昨晚 的 跳水 决赛 运动员 入水 几乎 没有 水花",
        targetPinyin = "Zuówǎn de tiàoshuǐ juésài yùndòngyuán rùshuǐ jīhū méiyǒu shuǐhuā",
        wordChips = listOf("几乎:jīhū", "运动员:yùndòngyuán", "水花:shuǐhuā", "的:de", "决赛:juésài", "跳水:tiàoshuǐ", "昨晚:Zuówǎn", "入水:rùshuǐ", "没有:méiyǒu"),
        correctAnswer = "昨晚,的,跳水,决赛,运动员,入水,几乎,没有,水花",
        audioToSpeak = "昨晚的跳水决赛运动员入水几乎没有水花"
    )
)
