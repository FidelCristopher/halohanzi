package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab121Stage4Part1Exercises = listOf(
    Exercise(
        id = "u121_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个城市人口很多。",
        targetPinyin = "Zhège chéngshì rénkǒu hěn duō.",
        targetTranslation = "Populasi kota ini sangat banyak.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "这个:Zhège", "城市:chéngshì", "人口:rénkǒu", "多。:duō."),
        correctAnswer = "这个,城市,人口,很,多。",
        audioToSpeak = "这个城市人口很多。"
    ),
    Exercise(
        id = "u121_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "路上行人非常多。",
        targetPinyin = "Lùshàng xíngrén fēicháng duō.",
        targetTranslation = "Pejalan kaki di jalan sangat banyak.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("非常:fēicháng", "多。:duō.", "行人:xíngrén", "路上:Lùshàng"),
        correctAnswer = "路上,行人,非常,多。",
        audioToSpeak = "路上行人非常多。"
    ),
    Exercise(
        id = "u121_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个城市人口很多。",
        targetPinyin = "Zhège chéngshì rénkǒu hěn duō.",
        targetTranslation = "Populasi kota ini sangat banyak.",
        sentenceWithBlank = "____ 城市 人口 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "多。:duō.", "很:hěn", "城市:chéngshì"),
        correctAnswer = "这个,多。",
        audioToSpeak = "这个城市人口很多。"
    ),
    Exercise(
        id = "u121_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "路上行人非常多。",
        targetPinyin = "Lùshàng xíngrén fēicháng duō.",
        targetTranslation = "Pejalan kaki di jalan sangat banyak.",
        sentenceWithBlank = "____ 行人 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("路上:Lùshàng", "多。:duō.", "非常:fēicháng", "行人:xíngrén"),
        correctAnswer = "路上,多。",
        audioToSpeak = "路上行人非常多。"
    ),
    Exercise(
        id = "u121_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人口",
        targetPinyin = "rénkǒu",
        targetTranslation = "Populasi / jumlah penduduk",
        correctAnswer = "Populasi / jumlah penduduk",
        audioToSpeak = "人口",
        pictureOptions = listOf(
            PictureOption("u121_s4_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u121_s4_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u121_s4_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u121_s4_p1_opt1_1", "Populasi / jumlah penduduk", "", R.drawable.art_body_mouth, true)
        )
    ),

    Exercise(
        id = "u121_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人群",
        targetPinyin = "rénqún",
        targetTranslation = "Kerumunan",
        correctAnswer = "Kerumunan",
        audioToSpeak = "人群",
        pictureOptions = listOf(
            PictureOption("u121_s4_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u121_s4_p1_opt2_1", "Kerumunan", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u121_s4_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u121_s4_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u121_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "行人",
        targetPinyin = "xíngrén",
        targetTranslation = "Pejalan kaki",
        correctAnswer = "Pejalan kaki",
        audioToSpeak = "行人",
        pictureOptions = listOf(
            PictureOption("u121_s4_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u121_s4_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u121_s4_p1_q3_pc1_opt2", "Pejalan kaki", "", R.drawable.art_trans_go, true),
            PictureOption("u121_s4_p1_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u121_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u121_s4_p1_m3_1", "人口", "rénkǒu", "Populasi / jumlah penduduk"),
            MatchPairItem("u121_s4_p1_m3_2", "人群", "rénqún", "Kerumunan"),
            MatchPairItem("u121_s4_p1_m3_3", "行人", "xíngrén", "Pejalan kaki")
        )
    ),

    Exercise(
        id = "u121_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Populasi / jumlah penduduk",
        sentenceWithBlank = "人口 (________)",
        targetHanzi = "人口",
        targetPinyin = "rénkǒu",
        correctAnswer = "renkou",
        keyboardKeys = listOf("r", "e", "n", "k", "o", "u", "a", "i", "g", "h", "s", "t"),
        audioToSpeak = "人口"
    ),

    Exercise(
        id = "u121_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kerumunan",
        sentenceWithBlank = "人群 (________)",
        targetHanzi = "人群",
        targetPinyin = "rénqún",
        correctAnswer = "renqun",
        keyboardKeys = listOf("r", "e", "n", "q", "u", "a", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "人群"
    ),

    Exercise(
        id = "u121_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 城市 人口 很 多。",
        targetPinyin = "Zhège chéngshì rénkǒu hěn duō.",
        targetTranslation = "Populasi kota ini sangat banyak.",
        correctAnswer = "Populasi kota ini sangat banyak.",
        audioToSpeak = "这个城市人口很多。",
        options = listOf(
            "Populasi kota ini sangat banyak.",
            "Dia tidak memiliki musuh sama sekali.",
            "Melihat kenalan di jalan sungguh menyenangkan.",
            "Terkadang diri sendiri adalah musuh terbesar."
        )
    ),

    Exercise(
        id = "u121_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "路上 行人 非常 多。",
        targetPinyin = "Lùshàng xíngrén fēicháng duō.",
        targetTranslation = "Pejalan kaki di jalan sangat banyak.",
        correctAnswer = "Pejalan kaki di jalan sangat banyak.",
        illustrationRes = 0,
        audioToSpeak = "路上行人非常多。",
        options = listOf(
            "Pejalan kaki di jalan sangat banyak.",
            "Saat menyetir harus memperhatikan pejalan kaki di jalan.",
            "Perusahaan membutuhkan talenta yang unggul.",
            "Danau ini adalah buatan manusia."
        )
    ),

    Exercise(
        id = "u121_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Populasi kota ini sangat banyak.",
        targetHanzi = "这个 城市 人口 很 多。",
        targetPinyin = "Zhège chéngshì rénkǒu hěn duō.",
        wordChips = listOf("很:hěn", "这个:Zhège", "城市:chéngshì", "人口:rénkǒu", "多。:duō."),
        correctAnswer = "这个,城市,人口,很,多。",
        illustrationRes = 0,
        audioToSpeak = "这个城市人口很多。"
    ),

    Exercise(
        id = "u121_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pejalan kaki di jalan sangat banyak.",
        targetHanzi = "路上 行人 非常 多。",
        targetPinyin = "Lùshàng xíngrén fēicháng duō.",
        wordChips = listOf("非常:fēicháng", "多。:duō.", "行人:xíngrén", "路上:Lùshàng"),
        correctAnswer = "路上,行人,非常,多。",
        audioToSpeak = "路上行人非常多。"
    )
)

val bab121Stage4Part2Exercises = listOf(
    Exercise(
        id = "u121_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人群",
        targetPinyin = "rénqún",
        targetTranslation = "Kerumunan",
        correctAnswer = "Kerumunan",
        audioToSpeak = "人群",
        pictureOptions = listOf(
            PictureOption("u121_s4_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u121_s4_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u121_s4_p2_opt1_1", "Kerumunan", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u121_s4_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u121_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "行人",
        targetPinyin = "xíngrén",
        targetTranslation = "Pejalan kaki",
        correctAnswer = "Pejalan kaki",
        audioToSpeak = "行人",
        pictureOptions = listOf(
            PictureOption("u121_s4_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u121_s4_p2_opt2_1", "Pejalan kaki", "", R.drawable.art_trans_go, true),
            PictureOption("u121_s4_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u121_s4_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u121_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人口",
        targetPinyin = "rénkǒu",
        targetTranslation = "Populasi / jumlah penduduk",
        correctAnswer = "Populasi / jumlah penduduk",
        audioToSpeak = "人口",
        pictureOptions = listOf(
            PictureOption("u121_s4_p2_q3_pc1_opt3", "Populasi / jumlah penduduk", "", R.drawable.art_body_mouth, true),
            PictureOption("u121_s4_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u121_s4_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u121_s4_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u121_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u121_s4_p2_m3_1", "人口", "rénkǒu", "Populasi / jumlah penduduk"),
            MatchPairItem("u121_s4_p2_m3_2", "人群", "rénqún", "Kerumunan"),
            MatchPairItem("u121_s4_p2_m3_3", "行人", "xíngrén", "Pejalan kaki")
        )
    ),

    Exercise(
        id = "u121_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kerumunan",
        sentenceWithBlank = "人群 (________)",
        targetHanzi = "人群",
        targetPinyin = "rénqún",
        correctAnswer = "renqun",
        keyboardKeys = listOf("r", "e", "n", "q", "u", "a", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "人群"
    ),

    Exercise(
        id = "u121_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pejalan kaki",
        sentenceWithBlank = "行人 (________)",
        targetHanzi = "行人",
        targetPinyin = "xíngrén",
        correctAnswer = "xingren",
        keyboardKeys = listOf("x", "i", "n", "g", "r", "e", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "行人"
    ),

    Exercise(
        id = "u121_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 在 人群 中 看到了 你。",
        targetPinyin = "Wǒ zài rénqún zhōng kàndàole nǐ.",
        targetTranslation = "Saya melihatmu di tengah kerumunan.",
        correctAnswer = "Saya melihatmu di tengah kerumunan.",
        audioToSpeak = "我在人群中看到了你。",
        options = listOf(
            "Saya melihatmu di tengah kerumunan.",
            "Melihat kenalan di jalan sungguh menyenangkan.",
            "Terkadang diri sendiri adalah musuh terbesar.",
            "Populasi kota ini sangat banyak."
        )
    ),

    Exercise(
        id = "u121_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "开车的 时候 要 注意 路上 行人。",
        targetPinyin = "Kāichēde shíhou yào zhùyì lùshàng xíngrén.",
        targetTranslation = "Saat menyetir harus memperhatikan pejalan kaki di jalan.",
        correctAnswer = "Saat menyetir harus memperhatikan pejalan kaki di jalan.",
        illustrationRes = 0,
        audioToSpeak = "开车的时候要注意路上行人。",
        options = listOf(
            "Saat menyetir harus memperhatikan pejalan kaki di jalan.",
            "Perusahaan membutuhkan talenta yang unggul.",
            "Danau ini adalah buatan manusia.",
            "Sekarang biaya tenaga manusia semakin tinggi."
        )
    ),

    Exercise(
        id = "u121_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya melihatmu di tengah kerumunan.",
        targetHanzi = "我 在 人群 中 看到了 你。",
        targetPinyin = "Wǒ zài rénqún zhōng kàndàole nǐ.",
        wordChips = listOf("我:Wǒ", "你。:nǐ.", "在:zài", "人群:rénqún", "中:zhōng", "看到了:kàndàole"),
        correctAnswer = "我,在,人群,中,看到了,你。",
        illustrationRes = 0,
        audioToSpeak = "我在人群中看到了你。"
    ),

    Exercise(
        id = "u121_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat menyetir harus memperhatikan pejalan kaki di jalan.",
        targetHanzi = "开车的 时候 要 注意 路上 行人。",
        targetPinyin = "Kāichēde shíhou yào zhùyì lùshàng xíngrén.",
        wordChips = listOf("要:yào", "时候:shíhou", "路上:lùshàng", "开车的:Kāichēde", "注意:zhùyì", "行人。:xíngrén."),
        correctAnswer = "开车的,时候,要,注意,路上,行人。",
        audioToSpeak = "开车的时候要注意路上行人。"
    )
)
