package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab185Stage1Part1Exercises = listOf(
    Exercise(
        id = "u185_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大学生活丰富多彩。",
        targetPinyin = "Dàxué shēnghuó fēngfùduōcǎi.",
        targetTranslation = "Kehidupan kuliah kaya ragam dan berwarna.",
        dialogueSpeakerText = "很高兴认识你！",
        dialogueSpeakerPinyin = "Hěn gāoxìng rènshi nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("大学:Dàxué", "丰富多彩。:fēngfùduōcǎi.", "生活:shēnghuó"),
        correctAnswer = "大学,生活,丰富多彩。",
        audioToSpeak = "大学生活丰富多彩。"
    ),
    Exercise(
        id = "u185_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "花园里五颜六色。",
        targetPinyin = "Huāyuán lǐ wǔyánliùsè.",
        targetTranslation = "Di dalam taman bunga berwarna-warni.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("五颜六色。:wǔyánliùsè.", "花园:Huāyuán", "里:lǐ"),
        correctAnswer = "花园,里,五颜六色。",
        audioToSpeak = "花园里五颜六色。"
    ),
    Exercise(
        id = "u185_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大学生活丰富多彩。",
        targetPinyin = "Dàxué shēnghuó fēngfùduōcǎi.",
        targetTranslation = "Kehidupan kuliah kaya ragam dan berwarna.",
        sentenceWithBlank = "____ 生活 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大学:Dàxué", "丰富多彩。:fēngfùduōcǎi.", "生活:shēnghuó", "五颜六色。:wǔyánliùsè."),
        correctAnswer = "大学,丰富多彩。",
        audioToSpeak = "大学生活丰富多彩。"
    ),
    Exercise(
        id = "u185_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "花园里五颜六色。",
        targetPinyin = "Huāyuán lǐ wǔyánliùsè.",
        targetTranslation = "Di dalam taman bunga berwarna-warni.",
        sentenceWithBlank = "____ 里 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("花园:Huāyuán", "五颜六色。:wǔyánliùsè.", "里:lǐ", "大学:Dàxué"),
        correctAnswer = "花园,五颜六色。",
        audioToSpeak = "花园里五颜六色。"
    ),
    Exercise(
        id = "u185_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "丰富多彩",
        targetPinyin = "fēngfù duōcǎi",
        targetTranslation = "kaya ragam dan berwarna-war.",
        correctAnswer = "kaya ragam dan berwarna-war.",
        audioToSpeak = "丰富多彩",
        pictureOptions = listOf(
            PictureOption("u185_s1_p1_opt1_1", "kaya ragam dan berwarna-war.", "", R.drawable.art_hobby_painting, true),
            PictureOption("u185_s1_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u185_s1_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u185_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u185_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "五颜六色",
        targetPinyin = "wǔyán liùsè",
        targetTranslation = "berwarna-warni, aneka warna",
        correctAnswer = "berwarna-warni, aneka warna",
        audioToSpeak = "五颜六色",
        pictureOptions = listOf(
            PictureOption("u185_s1_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u185_s1_p1_opt2_1", "berwarna-warni, aneka warna", "", R.drawable.art_hobby_painting, true),
            PictureOption("u185_s1_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u185_s1_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u185_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "酸甜苦辣",
        targetPinyin = "suāntián kǔlà",
        targetTranslation = "asam manis pahit pedas",
        correctAnswer = "asam manis pahit pedas",
        audioToSpeak = "酸甜苦辣",
        pictureOptions = listOf(
            PictureOption("u185_s1_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u185_s1_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u185_s1_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u185_s1_p1_q3_pc1_opt2", "asam manis pahit pedas", "", R.drawable.art_food_cake, true)
        )
    ),
    Exercise(
        id = "u185_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u185_s1_p1_m3_1", "丰富多彩", "fēngfù duōcǎi", "kaya ragam dan berwarna-war."),
            MatchPairItem("u185_s1_p1_m3_2", "五颜六色", "wǔyán liùsè", "berwarna-warni, aneka warna"),
            MatchPairItem("u185_s1_p1_m3_3", "酸甜苦辣", "suāntián kǔlà", "asam manis pahit pedas")
        )
    ),

    Exercise(
        id = "u185_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kaya ragam dan berwarna-war.",
        sentenceWithBlank = "丰富多彩 (________)",
        targetHanzi = "丰富多彩",
        targetPinyin = "fēngfù duōcǎi",
        correctAnswer = "fengfuduocai",
        keyboardKeys = listOf("f", "e", "n", "g", "u", "d", "o", "c", "a", "i", "h", "s"),
        audioToSpeak = "丰富多彩"
    ),

    Exercise(
        id = "u185_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berwarna-warni, aneka warna",
        sentenceWithBlank = "五颜六色 (________)",
        targetHanzi = "五颜六色",
        targetPinyin = "wǔyán liùsè",
        correctAnswer = "wuyanliuse",
        keyboardKeys = listOf("w", "u", "y", "a", "n", "l", "i", "s", "e", "o", "g", "h"),
        audioToSpeak = "五颜六色"
    ),

    Exercise(
        id = "u185_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大学 生活 丰富多彩。",
        targetPinyin = "Dàxué shēnghuó fēngfùduōcǎi.",
        targetTranslation = "Kehidupan kuliah kaya ragam dan berwarna.",
        correctAnswer = "Kehidupan kuliah kaya ragam dan berwarna.",
        audioToSpeak = "大学生活丰富多彩。",
        options = listOf(
            "Kehidupan kuliah kaya ragam dan berwarna.",
            "Semoga kamu selamat di perjalanan!",
            "Di depan dilarang melintas.",
            "Kami mengobrol sepanjang jalan dengan sangat gembira."
        )
    ),

    Exercise(
        id = "u185_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "花园 里 五颜六色。",
        targetPinyin = "Huāyuán lǐ wǔyánliùsè.",
        targetTranslation = "Di dalam taman bunga berwarna-warni.",
        correctAnswer = "Di dalam taman bunga berwarna-warni.",
        illustrationRes = 0,
        audioToSpeak = "花园里五颜六色。",
        options = listOf(
            "Di dalam taman bunga berwarna-warni.",
            "Kami mengobrol sepanjang jalan dengan sangat gembira.",
            "Jalan ini sekarang boleh dilalui.",
            "Ini adalah permulaan yang benar-benar baru."
        )
    ),

    Exercise(
        id = "u185_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kehidupan kuliah kaya ragam dan berwarna.",
        targetHanzi = "大学 生活 丰富多彩。",
        targetPinyin = "Dàxué shēnghuó fēngfùduōcǎi.",
        wordChips = listOf("大学:Dàxué", "丰富多彩。:fēngfùduōcǎi.", "生活:shēnghuó"),
        correctAnswer = "大学,生活,丰富多彩。",
        illustrationRes = 0,
        audioToSpeak = "大学生活丰富多彩。"
    ),

    Exercise(
        id = "u185_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam taman bunga berwarna-warni.",
        targetHanzi = "花园 里 五颜六色。",
        targetPinyin = "Huāyuán lǐ wǔyánliùsè.",
        wordChips = listOf("五颜六色。:wǔyánliùsè.", "花园:Huāyuán", "里:lǐ"),
        correctAnswer = "花园,里,五颜六色。",
        audioToSpeak = "花园里五颜六色。"
    )
)

val bab185Stage1Part2Exercises = listOf(
    Exercise(
        id = "u185_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "五颜六色",
        targetPinyin = "wǔyán liùsè",
        targetTranslation = "berwarna-warni, aneka warna",
        correctAnswer = "berwarna-warni, aneka warna",
        audioToSpeak = "五颜六色",
        pictureOptions = listOf(
            PictureOption("u185_s1_p2_opt1_1", "berwarna-warni, aneka warna", "", R.drawable.art_hobby_painting, true),
            PictureOption("u185_s1_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u185_s1_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u185_s1_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u185_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "酸甜苦辣",
        targetPinyin = "suāntián kǔlà",
        targetTranslation = "asam manis pahit pedas",
        correctAnswer = "asam manis pahit pedas",
        audioToSpeak = "酸甜苦辣",
        pictureOptions = listOf(
            PictureOption("u185_s1_p2_opt2_1", "asam manis pahit pedas", "", R.drawable.art_food_cake, true),
            PictureOption("u185_s1_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u185_s1_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u185_s1_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u185_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "丰富多彩",
        targetPinyin = "fēngfù duōcǎi",
        targetTranslation = "kaya ragam dan berwarna-war.",
        correctAnswer = "kaya ragam dan berwarna-war.",
        audioToSpeak = "丰富多彩",
        pictureOptions = listOf(
            PictureOption("u185_s1_p2_q3_pc1_opt4", "kaya ragam dan berwarna-war.", "", R.drawable.art_hobby_painting, true),
            PictureOption("u185_s1_p2_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u185_s1_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u185_s1_p2_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u185_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u185_s1_p2_m3_1", "丰富多彩", "fēngfù duōcǎi", "kaya ragam dan berwarna-war."),
            MatchPairItem("u185_s1_p2_m3_2", "五颜六色", "wǔyán liùsè", "berwarna-warni, aneka warna"),
            MatchPairItem("u185_s1_p2_m3_3", "酸甜苦辣", "suāntián kǔlà", "asam manis pahit pedas")
        )
    ),

    Exercise(
        id = "u185_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berwarna-warni, aneka warna",
        sentenceWithBlank = "五颜六色 (________)",
        targetHanzi = "五颜六色",
        targetPinyin = "wǔyán liùsè",
        correctAnswer = "wuyanliuse",
        keyboardKeys = listOf("w", "u", "y", "a", "n", "l", "i", "s", "e", "o", "g", "h"),
        audioToSpeak = "五颜六色"
    ),

    Exercise(
        id = "u185_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "asam manis pahit pedas",
        sentenceWithBlank = "酸甜苦辣 (________)",
        targetHanzi = "酸甜苦辣",
        targetPinyin = "suāntián kǔlà",
        correctAnswer = "suantiankula",
        keyboardKeys = listOf("s", "u", "a", "n", "t", "i", "k", "l", "e", "o", "g", "h"),
        audioToSpeak = "酸甜苦辣"
    ),

    Exercise(
        id = "u185_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "生活 中 有 各种 酸甜苦辣。",
        targetPinyin = "Shēnghuó zhōng yǒu gèzhǒng suāntiánkǔlà.",
        targetTranslation = "Dalam hidup ada berbagai suka dan duka.",
        correctAnswer = "Dalam hidup ada berbagai suka dan duka.",
        audioToSpeak = "生活中有各种酸甜苦辣。",
        options = listOf(
            "Dalam hidup ada berbagai suka dan duka.",
            "Di depan dilarang melintas.",
            "Kami mengobrol sepanjang jalan dengan sangat gembira.",
            "Jalan ini sekarang boleh dilalui."
        )
    ),

    Exercise(
        id = "u185_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "公园 里 开满 五颜六色 的 花。",
        targetPinyin = "Gōngyuán lǐ kāimǎn wǔyánliùsè de huā.",
        targetTranslation = "Di taman bermekaran bunga berwarna-warni.",
        correctAnswer = "Di taman bermekaran bunga berwarna-warni.",
        illustrationRes = 0,
        audioToSpeak = "公园里开满五颜六色的花。",
        options = listOf(
            "Di taman bermekaran bunga berwarna-warni.",
            "Jalan ini sekarang boleh dilalui.",
            "Ini adalah permulaan yang benar-benar baru.",
            "Ia adalah karyawan baru di perusahaan."
        )
    ),

    Exercise(
        id = "u185_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dalam hidup ada berbagai suka dan duka.",
        targetHanzi = "生活 中 有 各种 酸甜苦辣。",
        targetPinyin = "Shēnghuó zhōng yǒu gèzhǒng suāntiánkǔlà.",
        wordChips = listOf("中:zhōng", "各种:gèzhǒng", "生活:Shēnghuó", "酸甜苦辣。:suāntiánkǔlà.", "有:yǒu"),
        correctAnswer = "生活,中,有,各种,酸甜苦辣。",
        illustrationRes = 0,
        audioToSpeak = "生活中有各种酸甜苦辣。"
    ),

    Exercise(
        id = "u185_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di taman bermekaran bunga berwarna-warni.",
        targetHanzi = "公园 里 开满 五颜六色 的 花。",
        targetPinyin = "Gōngyuán lǐ kāimǎn wǔyánliùsè de huā.",
        wordChips = listOf("公园:Gōngyuán", "花。:huā.", "五颜六色:wǔyánliùsè", "里:lǐ", "的:de", "开满:kāimǎn"),
        correctAnswer = "公园,里,开满,五颜六色,的,花。",
        audioToSpeak = "公园里开满五颜六色的花。"
    )
)
