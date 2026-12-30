package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab198Stage5Part1Exercises = listOf(
    Exercise(
        id = "u198_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这座雪山的海拔超过五千米",
        targetPinyin = "Zhè zuò xuěshān de hǎibá chāoguò wǔqiān mǐ",
        targetTranslation = "Ketinggian gunung salju ini melebihi lima ribu meter.",
        dialogueSpeakerText = "夕阳照在平静的海面上特别美",
        dialogueSpeakerPinyin = "Xīyáng zhào zài píngjìng de hǎimiàn shàng tèbié měi",
        dialogueBlankIsFirst = true,
        wordChips = listOf("米:mǐ", "这:Zhè", "座:zuò", "海拔:hǎibá", "五千:wǔqiān", "雪山:xuěshān", "的:de", "超过:chāoguò"),
        correctAnswer = "这,座,雪山,的,海拔,超过,五千,米",
        audioToSpeak = "这座雪山的海拔超过五千米"
    ),
    Exercise(
        id = "u198_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "夕阳照在平静的海面上特别美",
        targetPinyin = "Xīyáng zhào zài píngjìng de hǎimiàn shàng tèbié měi",
        targetTranslation = "Matahari terbenam menyinari permukaan laut yang tenang sangat indah.",
        dialogueSpeakerText = "这座雪山的海拔超过五千米",
        dialogueSpeakerPinyin = "Zhè zuò xuěshān de hǎibá chāoguò wǔqiān mǐ",
        dialogueBlankIsFirst = false,
        wordChips = listOf("美:měi", "的:de", "夕阳:Xīyáng", "海面:hǎimiàn", "平静:píngjìng", "照:zhào", "在:zài", "上:shàng", "特别:tèbié"),
        correctAnswer = "夕阳,照,在,平静,的,海面,上,特别,美",
        audioToSpeak = "夕阳照在平静的海面上特别美"
    ),
    Exercise(
        id = "u198_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这座雪山的海拔超过五千米",
        targetPinyin = "Zhè zuò xuěshān de hǎibá chāoguò wǔqiān mǐ",
        targetTranslation = "Ketinggian gunung salju ini melebihi lima ribu meter.",
        sentenceWithBlank = "____ 座 雪山 的 海拔 超过 五千 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "米:mǐ", "座:zuò", "海拔:hǎibá"),
        correctAnswer = "这,米",
        audioToSpeak = "这座雪山的海拔超过五千米"
    ),
    Exercise(
        id = "u198_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "夕阳照在平静的海面上特别美",
        targetPinyin = "Xīyáng zhào zài píngjìng de hǎimiàn shàng tèbié měi",
        targetTranslation = "Matahari terbenam menyinari permukaan laut yang tenang sangat indah.",
        sentenceWithBlank = "____ 照 在 平静 的 海面 上 特别 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("夕阳:Xīyáng", "美:měi", "的:de", "海面:hǎimiàn"),
        correctAnswer = "夕阳,美",
        audioToSpeak = "夕阳照在平静的海面上特别美"
    ),
    Exercise(
        id = "u198_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "海拔",
        targetPinyin = "hǎibá",
        targetTranslation = "ketinggian di atas permukaa.",
        correctAnswer = "ketinggian di atas permukaa.",
        audioToSpeak = "海拔",
        pictureOptions = listOf(
            PictureOption("u198_s5_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u198_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u198_s5_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u198_s5_p1_opt1_1", "ketinggian di atas permukaa.", "", R.drawable.art_pos_up, true)
        )
    ),

    Exercise(
        id = "u198_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "海面",
        targetPinyin = "hǎimiàn",
        targetTranslation = "permukaan laut",
        correctAnswer = "permukaan laut",
        audioToSpeak = "海面",
        pictureOptions = listOf(
            PictureOption("u198_s5_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u198_s5_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u198_s5_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u198_s5_p1_opt2_1", "permukaan laut", "", R.drawable.art_nature_flower, true)
        )
    ),

    Exercise(
        id = "u198_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "山顶",
        targetPinyin = "shāndǐng",
        targetTranslation = "puncak gunung",
        correctAnswer = "puncak gunung",
        audioToSpeak = "山顶",
        pictureOptions = listOf(
            PictureOption("u198_s5_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u198_s5_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u198_s5_p1_q3_pc1_opt2", "puncak gunung", "", R.drawable.art_nature_flower, true),
            PictureOption("u198_s5_p1_q3_pc1_opt3", "bunga", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u198_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u198_s5_p1_m3_1", "海拔", "hǎibá", "ketinggian di atas permukaa."),
            MatchPairItem("u198_s5_p1_m3_2", "海面", "hǎimiàn", "permukaan laut"),
            MatchPairItem("u198_s5_p1_m3_3", "山顶", "shāndǐng", "puncak gunung")
        )
    ),

    Exercise(
        id = "u198_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ketinggian di atas permukaa.",
        sentenceWithBlank = "海拔 (________)",
        targetHanzi = "海拔",
        targetPinyin = "hǎibá",
        correctAnswer = "haiba",
        keyboardKeys = listOf("h", "a", "i", "b", "e", "o", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "海拔"
    ),

    Exercise(
        id = "u198_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "permukaan laut",
        sentenceWithBlank = "海面 (________)",
        targetHanzi = "海面",
        targetPinyin = "hǎimiàn",
        correctAnswer = "haimian",
        keyboardKeys = listOf("h", "a", "i", "m", "n", "e", "o", "u", "g", "s", "t", "l"),
        audioToSpeak = "海面"
    ),

    Exercise(
        id = "u198_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 雪山 的 海拔 超过 五千 米",
        targetPinyin = "Zhè zuò xuěshān de hǎibá chāoguò wǔqiān mǐ",
        targetTranslation = "Ketinggian gunung salju ini melebihi lima ribu meter.",
        correctAnswer = "Ketinggian gunung salju ini melebihi lima ribu meter.",
        audioToSpeak = "这座雪山的海拔超过五千米",
        options = listOf(
            "Ketinggian gunung salju ini melebihi lima ribu meter.",
            "Masalah kualitas produk bisa hubungi layanan purna jual pabrik.",
            "Mereka berangkat pukul empat dini hari untuk melihat matahari terbit.",
            "Daya ingatnya sungguh menakjubkan."
        )
    ),

    Exercise(
        id = "u198_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "夕阳 照 在 平静 的 海面 上 特别 美",
        targetPinyin = "Xīyáng zhào zài píngjìng de hǎimiàn shàng tèbié měi",
        targetTranslation = "Matahari terbenam menyinari permukaan laut yang tenang sangat indah.",
        correctAnswer = "Matahari terbenam menyinari permukaan laut yang tenang sangat indah.",
        illustrationRes = 0,
        audioToSpeak = "夕阳照在平静的海面上特别美",
        options = listOf(
            "Matahari terbenam menyinari permukaan laut yang tenang sangat indah.",
            "Kami mendaki dua jam akhirnya sampai di puncak gunung.",
            "Berdiri di puncak gunung bisa memandang seluruh kota.",
            "Hujan deras pun tidak bisa menghalangi langkah maju semua orang."
        )
    ),

    Exercise(
        id = "u198_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ketinggian gunung salju ini melebihi lima ribu meter.",
        targetHanzi = "这 座 雪山 的 海拔 超过 五千 米",
        targetPinyin = "Zhè zuò xuěshān de hǎibá chāoguò wǔqiān mǐ",
        wordChips = listOf("米:mǐ", "这:Zhè", "座:zuò", "海拔:hǎibá", "五千:wǔqiān", "雪山:xuěshān", "的:de", "超过:chāoguò"),
        correctAnswer = "这,座,雪山,的,海拔,超过,五千,米",
        illustrationRes = 0,
        audioToSpeak = "这座雪山的海拔超过五千米"
    ),

    Exercise(
        id = "u198_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Matahari terbenam menyinari permukaan laut yang tenang sangat indah.",
        targetHanzi = "夕阳 照 在 平静 的 海面 上 特别 美",
        targetPinyin = "Xīyáng zhào zài píngjìng de hǎimiàn shàng tèbié měi",
        wordChips = listOf("美:měi", "的:de", "夕阳:Xīyáng", "海面:hǎimiàn", "平静:píngjìng", "照:zhào", "在:zài", "上:shàng", "特别:tèbié"),
        correctAnswer = "夕阳,照,在,平静,的,海面,上,特别,美",
        audioToSpeak = "夕阳照在平静的海面上特别美"
    )
)

val bab198Stage5Part2Exercises = listOf(
    Exercise(
        id = "u198_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "海面",
        targetPinyin = "hǎimiàn",
        targetTranslation = "permukaan laut",
        correctAnswer = "permukaan laut",
        audioToSpeak = "海面",
        pictureOptions = listOf(
            PictureOption("u198_s5_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u198_s5_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u198_s5_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u198_s5_p2_opt1_1", "permukaan laut", "", R.drawable.art_nature_flower, true)
        )
    ),

    Exercise(
        id = "u198_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "山顶",
        targetPinyin = "shāndǐng",
        targetTranslation = "puncak gunung",
        correctAnswer = "puncak gunung",
        audioToSpeak = "山顶",
        pictureOptions = listOf(
            PictureOption("u198_s5_p2_opt2_4", "bunga", "", R.drawable.art_food_tea, false),
            PictureOption("u198_s5_p2_opt2_1", "puncak gunung", "", R.drawable.art_nature_flower, true),
            PictureOption("u198_s5_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u198_s5_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u198_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "海拔",
        targetPinyin = "hǎibá",
        targetTranslation = "ketinggian di atas permukaa.",
        correctAnswer = "ketinggian di atas permukaa.",
        audioToSpeak = "海拔",
        pictureOptions = listOf(
            PictureOption("u198_s5_p2_q3_pc1_opt1", "ketinggian di atas permukaa.", "", R.drawable.art_pos_up, true),
            PictureOption("u198_s5_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u198_s5_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u198_s5_p2_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u198_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u198_s5_p2_m3_1", "海拔", "hǎibá", "ketinggian di atas permukaa."),
            MatchPairItem("u198_s5_p2_m3_2", "海面", "hǎimiàn", "permukaan laut"),
            MatchPairItem("u198_s5_p2_m3_3", "山顶", "shāndǐng", "puncak gunung")
        )
    ),

    Exercise(
        id = "u198_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "permukaan laut",
        sentenceWithBlank = "海面 (________)",
        targetHanzi = "海面",
        targetPinyin = "hǎimiàn",
        correctAnswer = "haimian",
        keyboardKeys = listOf("h", "a", "i", "m", "n", "e", "o", "u", "g", "s", "t", "l"),
        audioToSpeak = "海面"
    ),

    Exercise(
        id = "u198_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "puncak gunung",
        sentenceWithBlank = "山顶 (________)",
        targetHanzi = "山顶",
        targetPinyin = "shāndǐng",
        correctAnswer = "shanding",
        keyboardKeys = listOf("s", "h", "a", "n", "d", "i", "g", "e", "o", "u", "t", "l"),
        audioToSpeak = "山顶"
    ),

    Exercise(
        id = "u198_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 爬 了 两 小时 终于 到达 山顶",
        targetPinyin = "Wǒmen pá le liǎng xiǎoshí zhōngyú dàodá shāndǐng",
        targetTranslation = "Kami mendaki dua jam akhirnya sampai di puncak gunung.",
        correctAnswer = "Kami mendaki dua jam akhirnya sampai di puncak gunung.",
        audioToSpeak = "我们爬了两小时终于到达山顶",
        options = listOf(
            "Kami mendaki dua jam akhirnya sampai di puncak gunung.",
            "Mereka berangkat pukul empat dini hari untuk melihat matahari terbit.",
            "Daya ingatnya sungguh menakjubkan.",
            "Iklim musim dingin di utara cukup kering."
        )
    ),

    Exercise(
        id = "u198_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "站 在 山顶 可以 俯瞰 整 座 城市",
        targetPinyin = "Zhàn zài shāndǐng kěyǐ fǔkàn zhěng zuò chéngshì",
        targetTranslation = "Berdiri di puncak gunung bisa memandang seluruh kota.",
        correctAnswer = "Berdiri di puncak gunung bisa memandang seluruh kota.",
        illustrationRes = 0,
        audioToSpeak = "站在山顶可以俯瞰整座城市",
        options = listOf(
            "Berdiri di puncak gunung bisa memandang seluruh kota.",
            "Kami mendaki dua jam akhirnya sampai di puncak gunung.",
            "Hujan deras pun tidak bisa menghalangi langkah maju semua orang.",
            "Anak anjing mengubur tulang di tanah halaman."
        )
    ),

    Exercise(
        id = "u198_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami mendaki dua jam akhirnya sampai di puncak gunung.",
        targetHanzi = "我们 爬 了 两 小时 终于 到达 山顶",
        targetPinyin = "Wǒmen pá le liǎng xiǎoshí zhōngyú dàodá shāndǐng",
        wordChips = listOf("山顶:shāndǐng", "到达:dàodá", "我们:Wǒmen", "小时:xiǎoshí", "终于:zhōngyú", "两:liǎng", "爬:pá", "了:le"),
        correctAnswer = "我们,爬,了,两,小时,终于,到达,山顶",
        illustrationRes = 0,
        audioToSpeak = "我们爬了两小时终于到达山顶"
    ),

    Exercise(
        id = "u198_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berdiri di puncak gunung bisa memandang seluruh kota.",
        targetHanzi = "站 在 山顶 可以 俯瞰 整 座 城市",
        targetPinyin = "Zhàn zài shāndǐng kěyǐ fǔkàn zhěng zuò chéngshì",
        wordChips = listOf("在:zài", "整:zhěng", "城市:chéngshì", "山顶:shāndǐng", "俯瞰:fǔkàn", "可以:kěyǐ", "站:Zhàn", "座:zuò"),
        correctAnswer = "站,在,山顶,可以,俯瞰,整,座,城市",
        audioToSpeak = "站在山顶可以俯瞰整座城市"
    )
)
