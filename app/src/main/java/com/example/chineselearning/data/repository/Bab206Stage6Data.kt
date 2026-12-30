package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab206Stage6Part1Exercises = listOf(
    Exercise(
        id = "u206_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "有人掉进河里大喊救命路人立刻帮忙",
        targetPinyin = "Yǒurén diàojìn hélǐ dàhǎn jiùmìng lùrén lìkè bāngmáng",
        targetTranslation = "Seseorang jatuh ke sungai berteriak tolong, pejalan kaki segera menolong.",
        dialogueSpeakerText = "港口里停靠着许多运货的船只",
        dialogueSpeakerPinyin = "Gǎngkǒu lǐ tíngkào zhe xǔduō yùnhuò de chuánzhī",
        dialogueBlankIsFirst = true,
        wordChips = listOf("帮忙:bāngmáng", "掉进:diàojìn", "河里:hélǐ", "有人:Yǒurén", "救命:jiùmìng", "路人:lùrén", "立刻:lìkè", "大喊:dàhǎn"),
        correctAnswer = "有人,掉进,河里,大喊,救命,路人,立刻,帮忙",
        audioToSpeak = "有人掉进河里大喊救命路人立刻帮忙"
    ),
    Exercise(
        id = "u206_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "港口里停靠着许多运货的船只",
        targetPinyin = "Gǎngkǒu lǐ tíngkào zhe xǔduō yùnhuò de chuánzhī",
        targetTranslation = "Di pelabuhan berlabuh banyak kapal pengangkut barang.",
        dialogueSpeakerText = "有人掉进河里大喊救命路人立刻帮忙",
        dialogueSpeakerPinyin = "Yǒurén diàojìn hélǐ dàhǎn jiùmìng lùrén lìkè bāngmáng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("里:lǐ", "运货:yùnhuò", "许多:xǔduō", "船只:chuánzhī", "着:zhe", "停靠:tíngkào", "港口:Gǎngkǒu", "的:de"),
        correctAnswer = "港口,里,停靠,着,许多,运货,的,船只",
        audioToSpeak = "港口里停靠着许多运货的船只"
    ),
    Exercise(
        id = "u206_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "有人掉进河里大喊救命路人立刻帮忙",
        targetPinyin = "Yǒurén diàojìn hélǐ dàhǎn jiùmìng lùrén lìkè bāngmáng",
        targetTranslation = "Seseorang jatuh ke sungai berteriak tolong, pejalan kaki segera menolong.",
        sentenceWithBlank = "____ 掉进 河里 大喊 救命 路人 立刻 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("有人:Yǒurén", "帮忙:bāngmáng", "掉进:diàojìn", "河里:hélǐ"),
        correctAnswer = "有人,帮忙",
        audioToSpeak = "有人掉进河里大喊救命路人立刻帮忙"
    ),
    Exercise(
        id = "u206_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "港口里停靠着许多运货的船只",
        targetPinyin = "Gǎngkǒu lǐ tíngkào zhe xǔduō yùnhuò de chuánzhī",
        targetTranslation = "Di pelabuhan berlabuh banyak kapal pengangkut barang.",
        sentenceWithBlank = "____ 里 停靠 着 许多 运货 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("港口:Gǎngkǒu", "船只:chuánzhī", "里:lǐ", "运货:yùnhuò"),
        correctAnswer = "港口,船只",
        audioToSpeak = "港口里停靠着许多运货的船只"
    ),
    Exercise(
        id = "u206_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "救命",
        targetPinyin = "jiùmìng",
        targetTranslation = "tolong!",
        correctAnswer = "tolong!",
        audioToSpeak = "救命",
        pictureOptions = listOf(
            PictureOption("u206_s6_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u206_s6_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u206_s6_p1_opt1_1", "tolong!", "", R.drawable.art_person_dokter, true),
            PictureOption("u206_s6_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u206_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "船只",
        targetPinyin = "chuánzhī",
        targetTranslation = "kapal-kapal",
        correctAnswer = "kapal-kapal",
        audioToSpeak = "船只",
        pictureOptions = listOf(
            PictureOption("u206_s6_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u206_s6_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u206_s6_p1_opt2_1", "kapal-kapal", "", R.drawable.art_trans_train, true),
            PictureOption("u206_s6_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u206_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中旬",
        targetPinyin = "zhōngxún",
        targetTranslation = "pertengahan bulan (tgl 11–2.",
        correctAnswer = "pertengahan bulan (tgl 11–2.",
        audioToSpeak = "中旬",
        pictureOptions = listOf(
            PictureOption("u206_s6_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u206_s6_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u206_s6_p1_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u206_s6_p1_q3_pc1_opt3", "pertengahan bulan (tgl 11–2.", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u206_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u206_s6_p1_m3_1", "救命", "jiùmìng", "tolong!"),
            MatchPairItem("u206_s6_p1_m3_2", "船只", "chuánzhī", "kapal-kapal"),
            MatchPairItem("u206_s6_p1_m3_3", "中旬", "zhōngxún", "pertengahan bulan (tgl 11–2.")
        )
    ),

    Exercise(
        id = "u206_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tolong!",
        sentenceWithBlank = "救命 (________)",
        targetHanzi = "救命",
        targetPinyin = "jiùmìng",
        correctAnswer = "jiuming",
        keyboardKeys = listOf("j", "i", "u", "m", "n", "g", "a", "e", "o", "h", "s", "t"),
        audioToSpeak = "救命"
    ),

    Exercise(
        id = "u206_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kapal-kapal",
        sentenceWithBlank = "船只 (________)",
        targetHanzi = "船只",
        targetPinyin = "chuánzhī",
        correctAnswer = "chuanzhi",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "z", "i", "e", "o", "g", "s", "t"),
        audioToSpeak = "船只"
    ),

    Exercise(
        id = "u206_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "有人 掉进 河里 大喊 救命 路人 立刻 帮忙",
        targetPinyin = "Yǒurén diàojìn hélǐ dàhǎn jiùmìng lùrén lìkè bāngmáng",
        targetTranslation = "Seseorang jatuh ke sungai berteriak tolong, pejalan kaki segera menolong.",
        correctAnswer = "Seseorang jatuh ke sungai berteriak tolong, pejalan kaki segera menolong.",
        audioToSpeak = "有人掉进河里大喊救命路人立刻帮忙",
        options = listOf(
            "Seseorang jatuh ke sungai berteriak tolong, pejalan kaki segera menolong.",
            "Musim dingin sebelum mandi ingat nyalakan pemanas air lebih dulu.",
            "Porselen biru putih Jingdezhen terkenal di seluruh dunia.",
            "Di dinding pintu dapur terpasang dua buah sakelar."
        )
    ),

    Exercise(
        id = "u206_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "港口 里 停靠 着 许多 运货 的 船只",
        targetPinyin = "Gǎngkǒu lǐ tíngkào zhe xǔduō yùnhuò de chuánzhī",
        targetTranslation = "Di pelabuhan berlabuh banyak kapal pengangkut barang.",
        correctAnswer = "Di pelabuhan berlabuh banyak kapal pengangkut barang.",
        illustrationRes = 0,
        audioToSpeak = "港口里停靠着许多运货的船只",
        options = listOf(
            "Di pelabuhan berlabuh banyak kapal pengangkut barang.",
            "Seseorang jatuh ke sungai berteriak tolong, pejalan kaki segera menolong.",
            "Diperkirakan pertengahan bulan depan cuaca akan menghangat.",
            "Sebelum topan tiba semua kapal kembali ke pelabuhan berlindung."
        )
    ),

    Exercise(
        id = "u206_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Seseorang jatuh ke sungai berteriak tolong, pejalan kaki segera menolong.",
        targetHanzi = "有人 掉进 河里 大喊 救命 路人 立刻 帮忙",
        targetPinyin = "Yǒurén diàojìn hélǐ dàhǎn jiùmìng lùrén lìkè bāngmáng",
        wordChips = listOf("帮忙:bāngmáng", "掉进:diàojìn", "河里:hélǐ", "有人:Yǒurén", "救命:jiùmìng", "路人:lùrén", "立刻:lìkè", "大喊:dàhǎn"),
        correctAnswer = "有人,掉进,河里,大喊,救命,路人,立刻,帮忙",
        illustrationRes = 0,
        audioToSpeak = "有人掉进河里大喊救命路人立刻帮忙"
    ),

    Exercise(
        id = "u206_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di pelabuhan berlabuh banyak kapal pengangkut barang.",
        targetHanzi = "港口 里 停靠 着 许多 运货 的 船只",
        targetPinyin = "Gǎngkǒu lǐ tíngkào zhe xǔduō yùnhuò de chuánzhī",
        wordChips = listOf("里:lǐ", "运货:yùnhuò", "许多:xǔduō", "船只:chuánzhī", "着:zhe", "停靠:tíngkào", "港口:Gǎngkǒu", "的:de"),
        correctAnswer = "港口,里,停靠,着,许多,运货,的,船只",
        audioToSpeak = "港口里停靠着许多运货的船只"
    )
)

val bab206Stage6Part2Exercises = listOf(
    Exercise(
        id = "u206_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "船只",
        targetPinyin = "chuánzhī",
        targetTranslation = "kapal-kapal",
        correctAnswer = "kapal-kapal",
        audioToSpeak = "船只",
        pictureOptions = listOf(
            PictureOption("u206_s6_p2_opt1_1", "kapal-kapal", "", R.drawable.art_trans_train, true),
            PictureOption("u206_s6_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u206_s6_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u206_s6_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u206_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中旬",
        targetPinyin = "zhōngxún",
        targetTranslation = "pertengahan bulan (tgl 11–2.",
        correctAnswer = "pertengahan bulan (tgl 11–2.",
        audioToSpeak = "中旬",
        pictureOptions = listOf(
            PictureOption("u206_s6_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u206_s6_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u206_s6_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u206_s6_p2_opt2_1", "pertengahan bulan (tgl 11–2.", "", R.drawable.art_cal_week_cycle, true)
        )
    ),

    Exercise(
        id = "u206_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "救命",
        targetPinyin = "jiùmìng",
        targetTranslation = "tolong!",
        correctAnswer = "tolong!",
        audioToSpeak = "救命",
        pictureOptions = listOf(
            PictureOption("u206_s6_p2_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u206_s6_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u206_s6_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u206_s6_p2_q3_pc1_opt2", "tolong!", "", R.drawable.art_person_dokter, true)
        )
    ),
    Exercise(
        id = "u206_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u206_s6_p2_m3_1", "救命", "jiùmìng", "tolong!"),
            MatchPairItem("u206_s6_p2_m3_2", "船只", "chuánzhī", "kapal-kapal"),
            MatchPairItem("u206_s6_p2_m3_3", "中旬", "zhōngxún", "pertengahan bulan (tgl 11–2.")
        )
    ),

    Exercise(
        id = "u206_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kapal-kapal",
        sentenceWithBlank = "船只 (________)",
        targetHanzi = "船只",
        targetPinyin = "chuánzhī",
        correctAnswer = "chuanzhi",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "z", "i", "e", "o", "g", "s", "t"),
        audioToSpeak = "船只"
    ),

    Exercise(
        id = "u206_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pertengahan bulan (tgl 11–2.",
        sentenceWithBlank = "中旬 (________)",
        targetHanzi = "中旬",
        targetPinyin = "zhōngxún",
        correctAnswer = "zhongxun",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "x", "u", "a", "e", "i", "s", "t"),
        audioToSpeak = "中旬"
    ),

    Exercise(
        id = "u206_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "预计 下 个 月 中旬 天气 就 会 转暖",
        targetPinyin = "Yùjì xià ge yuè zhōngxún tiānqì jiù huì zhuǎnnuǎn",
        targetTranslation = "Diperkirakan pertengahan bulan depan cuaca akan menghangat.",
        correctAnswer = "Diperkirakan pertengahan bulan depan cuaca akan menghangat.",
        audioToSpeak = "预计下个月中旬天气就会转暖",
        options = listOf(
            "Diperkirakan pertengahan bulan depan cuaca akan menghangat.",
            "Porselen biru putih Jingdezhen terkenal di seluruh dunia.",
            "Di dinding pintu dapur terpasang dua buah sakelar.",
            "Hakim mengadili kasus ini dengan adil."
        )
    ),

    Exercise(
        id = "u206_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "台风 来临 前 所有 船只 都 回 港 避风 了",
        targetPinyin = "Táifēng láilín qián suǒyǒu chuánzhī dōu huí gǎng bìfēng le",
        targetTranslation = "Sebelum topan tiba semua kapal kembali ke pelabuhan berlindung.",
        correctAnswer = "Sebelum topan tiba semua kapal kembali ke pelabuhan berlindung.",
        illustrationRes = 0,
        audioToSpeak = "台风来临前所有船只都回港避风了",
        options = listOf(
            "Sebelum topan tiba semua kapal kembali ke pelabuhan berlindung.",
            "Di pelabuhan berlabuh banyak kapal pengangkut barang.",
            "Diperkirakan pertengahan bulan depan cuaca akan menghangat.",
            "Karena faktor cuaca penerbangan hari ini sedikit tertunda."
        )
    ),

    Exercise(
        id = "u206_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Diperkirakan pertengahan bulan depan cuaca akan menghangat.",
        targetHanzi = "预计 下 个 月 中旬 天气 就 会 转暖",
        targetPinyin = "Yùjì xià ge yuè zhōngxún tiānqì jiù huì zhuǎnnuǎn",
        wordChips = listOf("天气:tiānqì", "月:yuè", "就:jiù", "转暖:zhuǎnnuǎn", "预计:Yùjì", "下:xià", "会:huì", "个:ge", "中旬:zhōngxún"),
        correctAnswer = "预计,下,个,月,中旬,天气,就,会,转暖",
        illustrationRes = 0,
        audioToSpeak = "预计下个月中旬天气就会转暖"
    ),

    Exercise(
        id = "u206_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum topan tiba semua kapal kembali ke pelabuhan berlindung.",
        targetHanzi = "台风 来临 前 所有 船只 都 回 港 避风 了",
        targetPinyin = "Táifēng láilín qián suǒyǒu chuánzhī dōu huí gǎng bìfēng le",
        wordChips = listOf("港:gǎng", "避风:bìfēng", "来临:láilín", "回:huí", "所有:suǒyǒu", "都:dōu", "船只:chuánzhī", "了:le", "台风:Táifēng", "前:qián"),
        correctAnswer = "台风,来临,前,所有,船只,都,回,港,避风,了",
        audioToSpeak = "台风来临前所有船只都回港避风了"
    )
)
