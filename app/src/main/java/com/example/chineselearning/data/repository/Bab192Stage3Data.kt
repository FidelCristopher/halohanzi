package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab192Stage3Part1Exercises = listOf(
    Exercise(
        id = "u192_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "潜力",
        targetPinyin = "qiánlì",
        targetTranslation = "potensi",
        correctAnswer = "potensi",
        audioToSpeak = "潜力",
        pictureOptions = listOf(
            PictureOption("u192_s3_p1_opt1_1", "potensi", "", R.drawable.art_rel_couple, true),
            PictureOption("u192_s3_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u192_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u192_s3_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u192_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工夫",
        targetPinyin = "gōngfu",
        targetTranslation = "waktu / usaha tekun",
        correctAnswer = "waktu / usaha tekun",
        audioToSpeak = "工夫",
        pictureOptions = listOf(
            PictureOption("u192_s3_p1_opt2_1", "waktu / usaha tekun", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u192_s3_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u192_s3_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u192_s3_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u192_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u192_s3_p1_m3_1", "潜力", "qiánlì", "potensi"),
            MatchPairItem("u192_s3_p1_m3_2", "工夫", "gōngfu", "waktu / usaha tekun"),
            MatchPairItem("u192_s3_p1_m3_3", "艺人", "yìrén", "seniman / artis")
        )
    ),

    Exercise(
        id = "u192_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "potensi",
        sentenceWithBlank = "潜力 (________)",
        targetHanzi = "潜力",
        targetPinyin = "qiánlì",
        correctAnswer = "qianli",
        keyboardKeys = listOf("q", "i", "a", "n", "l", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "潜力"
    ),

    Exercise(
        id = "u192_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "waktu / usaha tekun",
        sentenceWithBlank = "工夫 (________)",
        targetHanzi = "工夫",
        targetPinyin = "gōngfu",
        correctAnswer = "gongfu",
        keyboardKeys = listOf("g", "o", "n", "f", "u", "a", "e", "i", "h", "s", "t", "l"),
        audioToSpeak = "工夫"
    ),

    Exercise(
        id = "u192_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每个 孩子 都 有 无限 的 潜力",
        targetPinyin = "Měige háizi dōu yǒu wúxiàn de qiánlì",
        targetTranslation = "Setiap anak memiliki potensi tak terbatas.",
        correctAnswer = "Setiap anak memiliki potensi tak terbatas.",
        audioToSpeak = "每个孩子都有无限的潜力",
        options = listOf(
            "Setiap anak memiliki potensi tak terbatas.",
            "Banyak berlatih baru bisa meningkatkan teknik menulis.",
            "Menguasai sebuah bahasa butuh usaha tekun.",
            "Petikan gitar seniman jalanan itu sangat merdu."
        )
    ),

    Exercise(
        id = "u192_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "学 好 一 门 语言 需要 下 工夫",
        targetPinyin = "Xué hǎo yì mén yǔyán xūyào xià gōngfu",
        targetTranslation = "Menguasai sebuah bahasa butuh usaha tekun.",
        correctAnswer = "Menguasai sebuah bahasa butuh usaha tekun.",
        illustrationRes = 0,
        audioToSpeak = "学好一门语言需要下工夫",
        options = listOf(
            "Menguasai sebuah bahasa butuh usaha tekun.",
            "Produk perawatan kulit ini memakai bahan alami.",
            "Kebakaran ini disebabkan oleh faktor manusia.",
            "Di dunia ini tidak ada makan siang gratis."
        )
    ),

    Exercise(
        id = "u192_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap anak memiliki potensi tak terbatas.",
        targetHanzi = "每个 孩子 都 有 无限 的 潜力",
        targetPinyin = "Měige háizi dōu yǒu wúxiàn de qiánlì",
        wordChips = listOf("每个:Měige", "孩子:háizi", "都:dōu", "有:yǒu", "无限:wúxiàn", "的:de", "潜力:qiánlì"),
        correctAnswer = "每个,孩子,都,有,无限,的,潜力",
        illustrationRes = 0,
        audioToSpeak = "每个孩子都有无限的潜力"
    ),

    Exercise(
        id = "u192_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menguasai sebuah bahasa butuh usaha tekun.",
        targetHanzi = "学 好 一 门 语言 需要 下 工夫",
        targetPinyin = "Xué hǎo yì mén yǔyán xūyào xià gōngfu",
        wordChips = listOf("学:Xué", "好:hǎo", "一:yì", "门:mén", "语言:yǔyán", "需要:xūyào", "下:xià", "工夫:gōngfu"),
        correctAnswer = "学,好,一,门,语言,需要,下,工夫",
        audioToSpeak = "学好一门语言需要下工夫"
    )
)

val bab192Stage3Part2Exercises = listOf(
    Exercise(
        id = "u192_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工夫",
        targetPinyin = "gōngfu",
        targetTranslation = "waktu / usaha tekun",
        correctAnswer = "waktu / usaha tekun",
        audioToSpeak = "工夫",
        pictureOptions = listOf(
            PictureOption("u192_s3_p2_opt1_1", "waktu / usaha tekun", "", R.drawable.art_fam_home, true),
            PictureOption("u192_s3_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u192_s3_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u192_s3_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u192_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "艺人",
        targetPinyin = "yìrén",
        targetTranslation = "seniman / artis",
        correctAnswer = "seniman / artis",
        audioToSpeak = "艺人",
        pictureOptions = listOf(
            PictureOption("u192_s3_p2_opt2_1", "seniman / artis", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u192_s3_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u192_s3_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u192_s3_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u192_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u192_s3_p2_m3_1", "潜力", "qiánlì", "potensi"),
            MatchPairItem("u192_s3_p2_m3_2", "工夫", "gōngfu", "waktu / usaha tekun"),
            MatchPairItem("u192_s3_p2_m3_3", "艺人", "yìrén", "seniman / artis")
        )
    ),

    Exercise(
        id = "u192_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "waktu / usaha tekun",
        sentenceWithBlank = "工夫 (________)",
        targetHanzi = "工夫",
        targetPinyin = "gōngfu",
        correctAnswer = "gongfu",
        keyboardKeys = listOf("g", "o", "n", "f", "u", "a", "e", "i", "h", "s", "t", "l"),
        audioToSpeak = "工夫"
    ),

    Exercise(
        id = "u192_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "seniman / artis",
        sentenceWithBlank = "艺人 (________)",
        targetHanzi = "艺人",
        targetPinyin = "yìrén",
        correctAnswer = "yiren",
        keyboardKeys = listOf("y", "i", "r", "e", "n", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "艺人"
    ),

    Exercise(
        id = "u192_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "街头 艺人 的 吉他 弹 得 真 好听",
        targetPinyin = "Jiētóu yìrén de jítā tán de zhēn hǎotīng",
        targetTranslation = "Petikan gitar seniman jalanan itu sangat merdu.",
        correctAnswer = "Petikan gitar seniman jalanan itu sangat merdu.",
        audioToSpeak = "街头艺人的吉他弹得真好听",
        options = listOf(
            "Petikan gitar seniman jalanan itu sangat merdu.",
            "Setiap anak memiliki potensi tak terbatas.",
            "Menguasai sebuah bahasa butuh usaha tekun.",
            "Pasar wisata kota ini potensinya sangat besar."
        )
    ),

    Exercise(
        id = "u192_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 座 城市 的 旅游 市场 潜力 很 大",
        targetPinyin = "Zhè zuò chéngshì de lǚyóu shìchǎng qiánlì hěn dà",
        targetTranslation = "Pasar wisata kota ini potensinya sangat besar.",
        correctAnswer = "Pasar wisata kota ini potensinya sangat besar.",
        illustrationRes = 0,
        audioToSpeak = "这座城市的旅游市场潜力很大",
        options = listOf(
            "Pasar wisata kota ini potensinya sangat besar.",
            "Kebakaran ini disebabkan oleh faktor manusia.",
            "Di dunia ini tidak ada makan siang gratis.",
            "Di sini ada sumber air panas alami berpemandangan indah."
        )
    ),

    Exercise(
        id = "u192_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Petikan gitar seniman jalanan itu sangat merdu.",
        targetHanzi = "街头 艺人 的 吉他 弹 得 真 好听",
        targetPinyin = "Jiētóu yìrén de jítā tán de zhēn hǎotīng",
        wordChips = listOf("街头:Jiētóu", "艺人:yìrén", "的:de", "吉他:jítā", "弹:tán", "得:de", "真:zhēn", "好听:hǎotīng"),
        correctAnswer = "街头,艺人,的,吉他,弹,得,真,好听",
        illustrationRes = 0,
        audioToSpeak = "街头艺人的吉他弹得真好听"
    ),

    Exercise(
        id = "u192_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pasar wisata kota ini potensinya sangat besar.",
        targetHanzi = "这 座 城市 的 旅游 市场 潜力 很 大",
        targetPinyin = "Zhè zuò chéngshì de lǚyóu shìchǎng qiánlì hěn dà",
        wordChips = listOf("这:Zhè", "座:zuò", "城市:chéngshì", "的:de", "旅游:lǚyóu", "市场:shìchǎng", "潜力:qiánlì", "很:hěn", "大:dà"),
        correctAnswer = "这,座,城市,的,旅游,市场,潜力,很,大",
        audioToSpeak = "这座城市的旅游市场潜力很大"
    )
)
