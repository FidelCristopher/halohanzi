package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab73Stage5Part1Exercises = listOf(
    Exercise(
        id = "u73_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "中国在亚洲。",
        targetPinyin = "Zhōngguó zài Yàzhōu.",
        targetTranslation = "Tiongkok berada di Asia.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("亚洲。:Yàzhōu.", "中国:Zhōngguó", "在:zài"),
        correctAnswer = "中国,在,亚洲。",
        audioToSpeak = "中国在亚洲。"
    ),
    Exercise(
        id = "u73_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个小伙子很热情。",
        targetPinyin = "Zhège xiǎohuǒzi hěn rèqíng.",
        targetTranslation = "Pemuda ini sangat ramah.",
        dialogueSpeakerText = "今天天气怎么样？",
        dialogueSpeakerPinyin = "Jīntiān tiānqì zěnmeyàng?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这个:Zhège", "小伙子:xiǎohuǒzi", "热情。:rèqíng.", "很:hěn"),
        correctAnswer = "这个,小伙子,很,热情。",
        audioToSpeak = "这个小伙子很热情。"
    ),
    Exercise(
        id = "u73_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "中国在亚洲。",
        targetPinyin = "Zhōngguó zài Yàzhōu.",
        targetTranslation = "Tiongkok berada di Asia.",
        sentenceWithBlank = "____ 在 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("中国:Zhōngguó", "亚洲。:Yàzhōu.", "在:zài", "这个:Zhège"),
        correctAnswer = "中国,亚洲。",
        audioToSpeak = "中国在亚洲。"
    ),
    Exercise(
        id = "u73_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个小伙子很热情。",
        targetPinyin = "Zhège xiǎohuǒzi hěn rèqíng.",
        targetTranslation = "Pemuda ini sangat ramah.",
        sentenceWithBlank = "____ 小伙子 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "热情。:rèqíng.", "小伙子:xiǎohuǒzi", "很:hěn"),
        correctAnswer = "这个,热情。",
        audioToSpeak = "这个小伙子很热情。"
    ),
    Exercise(
        id = "u73_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亚洲",
        targetPinyin = "Yàzhōu",
        targetTranslation = "Asia",
        correctAnswer = "Asia",
        audioToSpeak = "亚洲",
        pictureOptions = listOf(
            PictureOption("u73_s5_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u73_s5_p1_opt1_1", "Asia", "", R.drawable.art_tour_travel, true),
            PictureOption("u73_s5_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u73_s5_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u73_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有着",
        targetPinyin = "yǒuzhe",
        targetTranslation = "Memiliki / mempunyai",
        correctAnswer = "Memiliki / mempunyai",
        audioToSpeak = "有着",
        pictureOptions = listOf(
            PictureOption("u73_s5_p1_opt2_1", "Memiliki / mempunyai", "", R.drawable.art_food_noodles, true),
            PictureOption("u73_s5_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u73_s5_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u73_s5_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u73_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小伙子",
        targetPinyin = "xiǎohuǒzi",
        targetTranslation = "Pemuda / anak muda",
        correctAnswer = "Pemuda / anak muda",
        audioToSpeak = "小伙子",
        pictureOptions = listOf(
            PictureOption("u73_s5_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u73_s5_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u73_s5_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u73_s5_p1_q3_pc1_opt3", "Pemuda / anak muda", "", R.drawable.art_child_boy, true)
        )
    ),
    Exercise(
        id = "u73_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u73_s5_p1_m3_1", "亚洲", "Yàzhōu", "Asia"),
            MatchPairItem("u73_s5_p1_m3_2", "有着", "yǒuzhe", "Memiliki / mempunyai"),
            MatchPairItem("u73_s5_p1_m3_3", "小伙子", "xiǎohuǒzi", "Pemuda / anak muda")
        )
    ),

    Exercise(
        id = "u73_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Asia",
        sentenceWithBlank = "亚洲 (________)",
        targetHanzi = "亚洲",
        targetPinyin = "Yàzhōu",
        correctAnswer = "yazhou",
        keyboardKeys = listOf("y", "a", "z", "h", "o", "u", "e", "i", "n", "g", "s", "t"),
        audioToSpeak = "亚洲"
    ),

    Exercise(
        id = "u73_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memiliki / mempunyai",
        sentenceWithBlank = "有着 (________)",
        targetHanzi = "有着",
        targetPinyin = "yǒuzhe",
        correctAnswer = "youzhe",
        keyboardKeys = listOf("y", "o", "u", "z", "h", "e", "a", "i", "n", "g", "s", "t"),
        audioToSpeak = "有着"
    ),

    Exercise(
        id = "u73_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "中国 在 亚洲。",
        targetPinyin = "Zhōngguó zài Yàzhōu.",
        targetTranslation = "Tiongkok berada di Asia.",
        correctAnswer = "Tiongkok berada di Asia.",
        audioToSpeak = "中国在亚洲。",
        options = listOf(
            "Tiongkok berada di Asia.",
            "Perusahaan menyediakan banyak kesempatan bagi karyawan.",
            "Jangan pernah menyerah!",
            "Akhirnya kita berhasil."
        )
    ),

    Exercise(
        id = "u73_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 小伙子 很 热情。",
        targetPinyin = "Zhège xiǎohuǒzi hěn rèqíng.",
        targetTranslation = "Pemuda ini sangat ramah.",
        correctAnswer = "Pemuda ini sangat ramah.",
        illustrationRes = 0,
        audioToSpeak = "这个小伙子很热情。",
        options = listOf(
            "Pemuda ini sangat ramah.",
            "Kota ini memiliki sejarah yang panjang.",
            "Asia memiliki banyak negara yang indah.",
            "Saya suka minum yogurt."
        )
    ),

    Exercise(
        id = "u73_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tiongkok berada di Asia.",
        targetHanzi = "中国 在 亚洲。",
        targetPinyin = "Zhōngguó zài Yàzhōu.",
        wordChips = listOf("亚洲。:Yàzhōu.", "中国:Zhōngguó", "在:zài"),
        correctAnswer = "中国,在,亚洲。",
        illustrationRes = 0,
        audioToSpeak = "中国在亚洲。"
    ),

    Exercise(
        id = "u73_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pemuda ini sangat ramah.",
        targetHanzi = "这个 小伙子 很 热情。",
        targetPinyin = "Zhège xiǎohuǒzi hěn rèqíng.",
        wordChips = listOf("这个:Zhège", "小伙子:xiǎohuǒzi", "热情。:rèqíng.", "很:hěn"),
        correctAnswer = "这个,小伙子,很,热情。",
        audioToSpeak = "这个小伙子很热情。"
    )
)

val bab73Stage5Part2Exercises = listOf(
    Exercise(
        id = "u73_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有着",
        targetPinyin = "yǒuzhe",
        targetTranslation = "Memiliki / mempunyai",
        correctAnswer = "Memiliki / mempunyai",
        audioToSpeak = "有着",
        pictureOptions = listOf(
            PictureOption("u73_s5_p2_opt1_1", "Memiliki / mempunyai", "", R.drawable.art_food_noodles, true),
            PictureOption("u73_s5_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u73_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u73_s5_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u73_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小伙子",
        targetPinyin = "xiǎohuǒzi",
        targetTranslation = "Pemuda / anak muda",
        correctAnswer = "Pemuda / anak muda",
        audioToSpeak = "小伙子",
        pictureOptions = listOf(
            PictureOption("u73_s5_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u73_s5_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u73_s5_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u73_s5_p2_opt2_1", "Pemuda / anak muda", "", R.drawable.art_child_boy, true)
        )
    ),

    Exercise(
        id = "u73_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亚洲",
        targetPinyin = "Yàzhōu",
        targetTranslation = "Asia",
        correctAnswer = "Asia",
        audioToSpeak = "亚洲",
        pictureOptions = listOf(
            PictureOption("u73_s5_p2_q3_pc1_opt2", "Asia", "", R.drawable.art_tour_travel, true),
            PictureOption("u73_s5_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u73_s5_p2_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u73_s5_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u73_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u73_s5_p2_m3_1", "亚洲", "Yàzhōu", "Asia"),
            MatchPairItem("u73_s5_p2_m3_2", "有着", "yǒuzhe", "Memiliki / mempunyai"),
            MatchPairItem("u73_s5_p2_m3_3", "小伙子", "xiǎohuǒzi", "Pemuda / anak muda")
        )
    ),

    Exercise(
        id = "u73_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memiliki / mempunyai",
        sentenceWithBlank = "有着 (________)",
        targetHanzi = "有着",
        targetPinyin = "yǒuzhe",
        correctAnswer = "youzhe",
        keyboardKeys = listOf("y", "o", "u", "z", "h", "e", "a", "i", "n", "g", "s", "t"),
        audioToSpeak = "有着"
    ),

    Exercise(
        id = "u73_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pemuda / anak muda",
        sentenceWithBlank = "小伙子 (________)",
        targetHanzi = "小伙子",
        targetPinyin = "xiǎohuǒzi",
        correctAnswer = "xiaohuozi",
        keyboardKeys = listOf("x", "i", "a", "o", "h", "u", "z", "e", "n", "g", "s", "t"),
        audioToSpeak = "小伙子"
    ),

    Exercise(
        id = "u73_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这座 城市 有着 悠久 的 历史。",
        targetPinyin = "Zhèzuò chéngshì yǒuzhe yōujiǔ de lìshǐ.",
        targetTranslation = "Kota ini memiliki sejarah yang panjang.",
        correctAnswer = "Kota ini memiliki sejarah yang panjang.",
        audioToSpeak = "这座城市有着悠久的历史。",
        options = listOf(
            "Kota ini memiliki sejarah yang panjang.",
            "Jangan pernah menyerah!",
            "Akhirnya kita berhasil.",
            "Suhu udara hari ini lebih rendah dari nol derajat."
        )
    ),

    Exercise(
        id = "u73_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "亚洲 有 很多 美丽 的 国家。",
        targetPinyin = "Yàzhōu yǒu hěnduō měilì de guójiā.",
        targetTranslation = "Asia memiliki banyak negara yang indah.",
        correctAnswer = "Asia memiliki banyak negara yang indah.",
        illustrationRes = 0,
        audioToSpeak = "亚洲有很多美丽的国家。",
        options = listOf(
            "Asia memiliki banyak negara yang indah.",
            "Kota ini memiliki sejarah yang panjang.",
            "Saya suka minum yogurt.",
            "Semua orang berlari di lapangan olahraga."
        )
    ),

    Exercise(
        id = "u73_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kota ini memiliki sejarah yang panjang.",
        targetHanzi = "这座 城市 有着 悠久 的 历史。",
        targetPinyin = "Zhèzuò chéngshì yǒuzhe yōujiǔ de lìshǐ.",
        wordChips = listOf("悠久:yōujiǔ", "历史。:lìshǐ.", "这座:Zhèzuò", "城市:chéngshì", "的:de", "有着:yǒuzhe"),
        correctAnswer = "这座,城市,有着,悠久,的,历史。",
        illustrationRes = 0,
        audioToSpeak = "这座城市有着悠久的历史。"
    ),

    Exercise(
        id = "u73_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Asia memiliki banyak negara yang indah.",
        targetHanzi = "亚洲 有 很多 美丽 的 国家。",
        targetPinyin = "Yàzhōu yǒu hěnduō měilì de guójiā.",
        wordChips = listOf("的:de", "美丽:měilì", "很多:hěnduō", "有:yǒu", "亚洲:Yàzhōu", "国家。:guójiā."),
        correctAnswer = "亚洲,有,很多,美丽,的,国家。",
        audioToSpeak = "亚洲有很多美丽的国家。"
    )
)
