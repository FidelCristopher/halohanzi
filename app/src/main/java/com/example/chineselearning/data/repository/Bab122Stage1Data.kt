package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab122Stage1Part1Exercises = listOf(
    Exercise(
        id = "u122_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "楼下有一家便利店。",
        targetPinyin = "Lóuxià yǒu yìjiā biànlìdiàn.",
        targetTranslation = "Di bawah gedung ada sebuah minimarket.",
        dialogueSpeakerText = "妈妈正在挑选水果。",
        dialogueSpeakerPinyin = "Māma zhèngzài tiāoxuǎn shuǐguǒ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("便利店。:biànlìdiàn.", "一家:yìjiā", "楼下:Lóuxià", "有:yǒu"),
        correctAnswer = "楼下,有,一家,便利店。",
        audioToSpeak = "楼下有一家便利店。"
    ),
    Exercise(
        id = "u122_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "妈妈正在挑选水果。",
        targetPinyin = "Māma zhèngzài tiāoxuǎn shuǐguǒ.",
        targetTranslation = "Ibu sedang memilih buah-buahan.",
        dialogueSpeakerText = "楼下有一家便利店。",
        dialogueSpeakerPinyin = "Lóuxià yǒu yìjiā biànlìdiàn.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("挑选:tiāoxuǎn", "妈妈:Māma", "正在:zhèngzài", "水果。:shuǐguǒ."),
        correctAnswer = "妈妈,正在,挑选,水果。",
        audioToSpeak = "妈妈正在挑选水果。"
    ),
    Exercise(
        id = "u122_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "楼下有一家便利店。",
        targetPinyin = "Lóuxià yǒu yìjiā biànlìdiàn.",
        targetTranslation = "Di bawah gedung ada sebuah minimarket.",
        sentenceWithBlank = "____ 有 一家 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("楼下:Lóuxià", "便利店。:biànlìdiàn.", "一家:yìjiā", "有:yǒu"),
        correctAnswer = "楼下,便利店。",
        audioToSpeak = "楼下有一家便利店。"
    ),
    Exercise(
        id = "u122_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "妈妈正在挑选水果。",
        targetPinyin = "Māma zhèngzài tiāoxuǎn shuǐguǒ.",
        targetTranslation = "Ibu sedang memilih buah-buahan.",
        sentenceWithBlank = "____ 正在 挑选 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("妈妈:Māma", "水果。:shuǐguǒ.", "挑选:tiāoxuǎn", "正在:zhèngzài"),
        correctAnswer = "妈妈,水果。",
        audioToSpeak = "妈妈正在挑选水果。"
    ),
    Exercise(
        id = "u122_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "便利店",
        targetPinyin = "biànlìdiàn",
        targetTranslation = "Minimarket / toko serba ada",
        correctAnswer = "Minimarket / toko serba ada",
        audioToSpeak = "便利店",
        pictureOptions = listOf(
            PictureOption("u122_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u122_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u122_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u122_s1_p1_opt1_1", "Minimarket / toko serba ada", "", R.drawable.art_fam_home, true)
        )
    ),

    Exercise(
        id = "u122_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "买卖",
        targetPinyin = "mǎimai",
        targetTranslation = "Jual beli / bisnis",
        correctAnswer = "Jual beli / bisnis",
        audioToSpeak = "买卖",
        pictureOptions = listOf(
            PictureOption("u122_s1_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u122_s1_p1_opt2_1", "Jual beli / bisnis", "", R.drawable.art_work_office, true),
            PictureOption("u122_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u122_s1_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u122_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "挑选",
        targetPinyin = "tiāoxuǎn",
        targetTranslation = "Memilih",
        correctAnswer = "Memilih",
        audioToSpeak = "挑选",
        pictureOptions = listOf(
            PictureOption("u122_s1_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u122_s1_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u122_s1_p1_q3_pc1_opt1", "Memilih", "", R.drawable.art_food_noodles, true),
            PictureOption("u122_s1_p1_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u122_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u122_s1_p1_m3_1", "便利店", "biànlìdiàn", "Minimarket / toko serba ada"),
            MatchPairItem("u122_s1_p1_m3_2", "买卖", "mǎimai", "Jual beli / bisnis"),
            MatchPairItem("u122_s1_p1_m3_3", "挑选", "tiāoxuǎn", "Memilih")
        )
    ),

    Exercise(
        id = "u122_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Minimarket / toko serba ada",
        sentenceWithBlank = "便利店 (________)",
        targetHanzi = "便利店",
        targetPinyin = "biànlìdiàn",
        correctAnswer = "bianlidian",
        keyboardKeys = listOf("b", "i", "a", "n", "l", "d", "e", "o", "u", "g", "h", "s"),
        audioToSpeak = "便利店"
    ),

    Exercise(
        id = "u122_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jual beli / bisnis",
        sentenceWithBlank = "买卖 (________)",
        targetHanzi = "买卖",
        targetPinyin = "mǎimai",
        correctAnswer = "maimai",
        keyboardKeys = listOf("m", "a", "i", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "买卖"
    ),

    Exercise(
        id = "u122_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "楼下 有 一家 便利店。",
        targetPinyin = "Lóuxià yǒu yìjiā biànlìdiàn.",
        targetTranslation = "Di bawah gedung ada sebuah minimarket.",
        correctAnswer = "Di bawah gedung ada sebuah minimarket.",
        audioToSpeak = "楼下有一家便利店。",
        options = listOf(
            "Di bawah gedung ada sebuah minimarket.",
            "Barang dagangan ini tiba besok.",
            "Harap bawa baik-baik barang milik sendiri.",
            "Toko ini menjual banyak perlengkapan olahraga."
        )
    ),

    Exercise(
        id = "u122_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "妈妈 正在 挑选 水果。",
        targetPinyin = "Māma zhèngzài tiāoxuǎn shuǐguǒ.",
        targetTranslation = "Ibu sedang memilih buah-buahan.",
        correctAnswer = "Ibu sedang memilih buah-buahan.",
        illustrationRes = 0,
        audioToSpeak = "妈妈正在挑选水果。",
        options = listOf(
            "Ibu sedang memilih buah-buahan.",
            "Toko ini menjual banyak perlengkapan olahraga.",
            "Barang dagangan di toko tersusun sangat rapi.",
            "Harga barang di sini tidak terlalu tinggi."
        )
    ),

    Exercise(
        id = "u122_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di bawah gedung ada sebuah minimarket.",
        targetHanzi = "楼下 有 一家 便利店。",
        targetPinyin = "Lóuxià yǒu yìjiā biànlìdiàn.",
        wordChips = listOf("便利店。:biànlìdiàn.", "一家:yìjiā", "楼下:Lóuxià", "有:yǒu"),
        correctAnswer = "楼下,有,一家,便利店。",
        illustrationRes = 0,
        audioToSpeak = "楼下有一家便利店。"
    ),

    Exercise(
        id = "u122_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ibu sedang memilih buah-buahan.",
        targetHanzi = "妈妈 正在 挑选 水果。",
        targetPinyin = "Māma zhèngzài tiāoxuǎn shuǐguǒ.",
        wordChips = listOf("挑选:tiāoxuǎn", "妈妈:Māma", "正在:zhèngzài", "水果。:shuǐguǒ."),
        correctAnswer = "妈妈,正在,挑选,水果。",
        audioToSpeak = "妈妈正在挑选水果。"
    )
)

val bab122Stage1Part2Exercises = listOf(
    Exercise(
        id = "u122_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "买卖",
        targetPinyin = "mǎimai",
        targetTranslation = "Jual beli / bisnis",
        correctAnswer = "Jual beli / bisnis",
        audioToSpeak = "买卖",
        pictureOptions = listOf(
            PictureOption("u122_s1_p2_opt1_1", "Jual beli / bisnis", "", R.drawable.art_work_office, true),
            PictureOption("u122_s1_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u122_s1_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u122_s1_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u122_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "挑选",
        targetPinyin = "tiāoxuǎn",
        targetTranslation = "Memilih",
        correctAnswer = "Memilih",
        audioToSpeak = "挑选",
        pictureOptions = listOf(
            PictureOption("u122_s1_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u122_s1_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u122_s1_p2_opt2_1", "Memilih", "", R.drawable.art_food_noodles, true),
            PictureOption("u122_s1_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u122_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "便利店",
        targetPinyin = "biànlìdiàn",
        targetTranslation = "Minimarket / toko serba ada",
        correctAnswer = "Minimarket / toko serba ada",
        audioToSpeak = "便利店",
        pictureOptions = listOf(
            PictureOption("u122_s1_p2_q3_pc1_opt3", "Minimarket / toko serba ada", "", R.drawable.art_fam_home, true),
            PictureOption("u122_s1_p2_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u122_s1_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u122_s1_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u122_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u122_s1_p2_m3_1", "便利店", "biànlìdiàn", "Minimarket / toko serba ada"),
            MatchPairItem("u122_s1_p2_m3_2", "买卖", "mǎimai", "Jual beli / bisnis"),
            MatchPairItem("u122_s1_p2_m3_3", "挑选", "tiāoxuǎn", "Memilih")
        )
    ),

    Exercise(
        id = "u122_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jual beli / bisnis",
        sentenceWithBlank = "买卖 (________)",
        targetHanzi = "买卖",
        targetPinyin = "mǎimai",
        correctAnswer = "maimai",
        keyboardKeys = listOf("m", "a", "i", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "买卖"
    ),

    Exercise(
        id = "u122_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memilih",
        sentenceWithBlank = "挑选 (________)",
        targetHanzi = "挑选",
        targetPinyin = "tiāoxuǎn",
        correctAnswer = "tiaoxuan",
        keyboardKeys = listOf("t", "i", "a", "o", "x", "u", "n", "e", "g", "h", "s", "l"),
        audioToSpeak = "挑选"
    ),

    Exercise(
        id = "u122_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "叔叔 在 市场 做 水果 买卖。",
        targetPinyin = "Shūshu zài shìchǎng zuò shuǐguǒ mǎimai.",
        targetTranslation = "Paman menjalankan usaha jual beli buah di pasar.",
        correctAnswer = "Paman menjalankan usaha jual beli buah di pasar.",
        audioToSpeak = "叔叔在市场做水果买卖。",
        options = listOf(
            "Paman menjalankan usaha jual beli buah di pasar.",
            "Harap bawa baik-baik barang milik sendiri.",
            "Toko ini menjual banyak perlengkapan olahraga.",
            "Barang dagangan di toko tersusun sangat rapi."
        )
    ),

    Exercise(
        id = "u122_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我在 便利店 买了 一 瓶 水。",
        targetPinyin = "Wǒzài biànlìdiàn mǎile yì píng shuǐ.",
        targetTranslation = "Saya membeli sebotol air di minimarket.",
        correctAnswer = "Saya membeli sebotol air di minimarket.",
        illustrationRes = 0,
        audioToSpeak = "我在便利店买了一瓶水。",
        options = listOf(
            "Saya membeli sebotol air di minimarket.",
            "Barang dagangan di toko tersusun sangat rapi.",
            "Harga barang di sini tidak terlalu tinggi.",
            "Tahun ini kopi naik harga lagi."
        )
    ),

    Exercise(
        id = "u122_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Paman menjalankan usaha jual beli buah di pasar.",
        targetHanzi = "叔叔 在 市场 做 水果 买卖。",
        targetPinyin = "Shūshu zài shìchǎng zuò shuǐguǒ mǎimai.",
        wordChips = listOf("叔叔:Shūshu", "在:zài", "买卖。:mǎimai.", "水果:shuǐguǒ", "市场:shìchǎng", "做:zuò"),
        correctAnswer = "叔叔,在,市场,做,水果,买卖。",
        illustrationRes = 0,
        audioToSpeak = "叔叔在市场做水果买卖。"
    ),

    Exercise(
        id = "u122_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya membeli sebotol air di minimarket.",
        targetHanzi = "我在 便利店 买了 一 瓶 水。",
        targetPinyin = "Wǒzài biànlìdiàn mǎile yì píng shuǐ.",
        wordChips = listOf("买了:mǎile", "水。:shuǐ.", "便利店:biànlìdiàn", "一:yì", "我在:Wǒzài", "瓶:píng"),
        correctAnswer = "我在,便利店,买了,一,瓶,水。",
        audioToSpeak = "我在便利店买了一瓶水。"
    )
)
