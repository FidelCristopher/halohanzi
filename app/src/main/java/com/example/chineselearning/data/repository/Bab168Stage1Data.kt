package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab168Stage1Part1Exercises = listOf(
    Exercise(
        id = "u168_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这样做是合法的。",
        targetPinyin = "Zhèyàng zuò shì héfǎde.",
        targetTranslation = "Melakukan hal ini adalah sah.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("合法的。:héfǎde.", "这样:Zhèyàng", "做:zuò", "是:shì"),
        correctAnswer = "这样,做,是,合法的。",
        audioToSpeak = "这样做是合法的。"
    ),
    Exercise(
        id = "u168_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "那样做会违法。",
        targetPinyin = "Nàyàng zuò huì wéifǎ.",
        targetTranslation = "Melakukan hal itu akan melanggar hukum.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("做:zuò", "那样:Nàyàng", "违法。:wéifǎ.", "会:huì"),
        correctAnswer = "那样,做,会,违法。",
        audioToSpeak = "那样做会违法。"
    ),
    Exercise(
        id = "u168_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这样做是合法的。",
        targetPinyin = "Zhèyàng zuò shì héfǎde.",
        targetTranslation = "Melakukan hal ini adalah sah.",
        sentenceWithBlank = "____ 做 是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这样:Zhèyàng", "合法的。:héfǎde.", "做:zuò", "是:shì"),
        correctAnswer = "这样,合法的。",
        audioToSpeak = "这样做是合法的。"
    ),
    Exercise(
        id = "u168_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "那样做会违法。",
        targetPinyin = "Nàyàng zuò huì wéifǎ.",
        targetTranslation = "Melakukan hal itu akan melanggar hukum.",
        sentenceWithBlank = "____ 做 会 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("那样:Nàyàng", "违法。:wéifǎ.", "做:zuò", "会:huì"),
        correctAnswer = "那样,违法。",
        audioToSpeak = "那样做会违法。"
    ),
    Exercise(
        id = "u168_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "合法",
        targetPinyin = "héfǎ",
        targetTranslation = "Sah / legal",
        correctAnswer = "Sah / legal",
        audioToSpeak = "合法",
        pictureOptions = listOf(
            PictureOption("u168_s1_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u168_s1_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u168_s1_p1_opt1_1", "Sah / legal", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u168_s1_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u168_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "违法",
        targetPinyin = "wéifǎ",
        targetTranslation = "Melanggar hukum",
        correctAnswer = "Melanggar hukum",
        audioToSpeak = "违法",
        pictureOptions = listOf(
            PictureOption("u168_s1_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u168_s1_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u168_s1_p1_opt2_1", "Melanggar hukum", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u168_s1_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u168_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "罚",
        targetPinyin = "fá",
        targetTranslation = "Menghukum / mendenda",
        correctAnswer = "Menghukum / mendenda",
        audioToSpeak = "罚",
        pictureOptions = listOf(
            PictureOption("u168_s1_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u168_s1_p1_q3_pc1_opt3", "Menghukum / mendenda", "", R.drawable.art_rel_couple, true),
            PictureOption("u168_s1_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u168_s1_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u168_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u168_s1_p1_m3_1", "合法", "héfǎ", "Sah / legal"),
            MatchPairItem("u168_s1_p1_m3_2", "违法", "wéifǎ", "Melanggar hukum"),
            MatchPairItem("u168_s1_p1_m3_3", "罚", "fá", "Menghukum / mendenda")
        )
    ),

    Exercise(
        id = "u168_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sah / legal",
        sentenceWithBlank = "合法 (________)",
        targetHanzi = "合法",
        targetPinyin = "héfǎ",
        correctAnswer = "hefa",
        keyboardKeys = listOf("h", "e", "f", "a", "i", "o", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "合法"
    ),

    Exercise(
        id = "u168_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Melanggar hukum",
        sentenceWithBlank = "违法 (________)",
        targetHanzi = "违法",
        targetPinyin = "wéifǎ",
        correctAnswer = "weifa",
        keyboardKeys = listOf("w", "e", "i", "f", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "违法"
    ),

    Exercise(
        id = "u168_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这样 做 是 合法的。",
        targetPinyin = "Zhèyàng zuò shì héfǎde.",
        targetTranslation = "Melakukan hal ini adalah sah.",
        correctAnswer = "Melakukan hal ini adalah sah.",
        audioToSpeak = "这样做是合法的。",
        options = listOf(
            "Melakukan hal ini adalah sah.",
            "Cepat telepon untuk melapor ke polisi!",
            "Di depan ada sebuah kantor polisi.",
            "Ayah bekerja di pengadilan ini."
        )
    ),

    Exercise(
        id = "u168_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "那样 做 会 违法。",
        targetPinyin = "Nàyàng zuò huì wéifǎ.",
        targetTranslation = "Melakukan hal itu akan melanggar hukum.",
        correctAnswer = "Melakukan hal itu akan melanggar hukum.",
        illustrationRes = 0,
        audioToSpeak = "那样做会违法。",
        options = listOf(
            "Melakukan hal itu akan melanggar hukum.",
            "Ayah bekerja di pengadilan ini.",
            "Jika ponsel hilang bisa melapor ke polisi.",
            "Ini sangat adil."
        )
    ),

    Exercise(
        id = "u168_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Melakukan hal ini adalah sah.",
        targetHanzi = "这样 做 是 合法的。",
        targetPinyin = "Zhèyàng zuò shì héfǎde.",
        wordChips = listOf("合法的。:héfǎde.", "这样:Zhèyàng", "做:zuò", "是:shì"),
        correctAnswer = "这样,做,是,合法的。",
        illustrationRes = 0,
        audioToSpeak = "这样做是合法的。"
    ),

    Exercise(
        id = "u168_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Melakukan hal itu akan melanggar hukum.",
        targetHanzi = "那样 做 会 违法。",
        targetPinyin = "Nàyàng zuò huì wéifǎ.",
        wordChips = listOf("做:zuò", "那样:Nàyàng", "违法。:wéifǎ.", "会:huì"),
        correctAnswer = "那样,做,会,违法。",
        audioToSpeak = "那样做会违法。"
    )
)

val bab168Stage1Part2Exercises = listOf(
    Exercise(
        id = "u168_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "违法",
        targetPinyin = "wéifǎ",
        targetTranslation = "Melanggar hukum",
        correctAnswer = "Melanggar hukum",
        audioToSpeak = "违法",
        pictureOptions = listOf(
            PictureOption("u168_s1_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u168_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u168_s1_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u168_s1_p2_opt1_1", "Melanggar hukum", "", R.drawable.art_rel_care, true)
        )
    ),

    Exercise(
        id = "u168_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "罚",
        targetPinyin = "fá",
        targetTranslation = "Menghukum / mendenda",
        correctAnswer = "Menghukum / mendenda",
        audioToSpeak = "罚",
        pictureOptions = listOf(
            PictureOption("u168_s1_p2_opt2_1", "Menghukum / mendenda", "", R.drawable.art_rel_couple, true),
            PictureOption("u168_s1_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u168_s1_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u168_s1_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u168_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "合法",
        targetPinyin = "héfǎ",
        targetTranslation = "Sah / legal",
        correctAnswer = "Sah / legal",
        audioToSpeak = "合法",
        pictureOptions = listOf(
            PictureOption("u168_s1_p2_q3_pc1_opt3", "Sah / legal", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u168_s1_p2_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u168_s1_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u168_s1_p2_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u168_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u168_s1_p2_m3_1", "合法", "héfǎ", "Sah / legal"),
            MatchPairItem("u168_s1_p2_m3_2", "违法", "wéifǎ", "Melanggar hukum"),
            MatchPairItem("u168_s1_p2_m3_3", "罚", "fá", "Menghukum / mendenda")
        )
    ),

    Exercise(
        id = "u168_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Melanggar hukum",
        sentenceWithBlank = "违法 (________)",
        targetHanzi = "违法",
        targetPinyin = "wéifǎ",
        correctAnswer = "weifa",
        keyboardKeys = listOf("w", "e", "i", "f", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "违法"
    ),

    Exercise(
        id = "u168_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menghukum / mendenda",
        sentenceWithBlank = "罚 (________)",
        targetHanzi = "罚",
        targetPinyin = "fá",
        correctAnswer = "fa",
        keyboardKeys = listOf("f", "a", "e", "i", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "罚"
    ),

    Exercise(
        id = "u168_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 乱 停车 被 罚 了钱。",
        targetPinyin = "Tā luàn tíngchē bèi fá leqián.",
        targetTranslation = "Dia didenda uang karena parkir sembarangan.",
        correctAnswer = "Dia didenda uang karena parkir sembarangan.",
        audioToSpeak = "他乱停车被罚了钱。",
        options = listOf(
            "Dia didenda uang karena parkir sembarangan.",
            "Di depan ada sebuah kantor polisi.",
            "Ayah bekerja di pengadilan ini.",
            "Jika ponsel hilang bisa melapor ke polisi."
        )
    ),

    Exercise(
        id = "u168_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 都 不能 做 违法 的事。",
        targetPinyin = "Wǒmen dōu bùnéng zuò wéifǎ deshì.",
        targetTranslation = "Kita semua tidak boleh melakukan hal yang melanggar hukum.",
        correctAnswer = "Kita semua tidak boleh melakukan hal yang melanggar hukum.",
        illustrationRes = 0,
        audioToSpeak = "我们都不能做违法的事。",
        options = listOf(
            "Kita semua tidak boleh melakukan hal yang melanggar hukum.",
            "Jika ponsel hilang bisa melapor ke polisi.",
            "Ini sangat adil.",
            "Setiap orang memiliki hak."
        )
    ),

    Exercise(
        id = "u168_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia didenda uang karena parkir sembarangan.",
        targetHanzi = "他 乱 停车 被 罚 了钱。",
        targetPinyin = "Tā luàn tíngchē bèi fá leqián.",
        wordChips = listOf("了钱。:leqián.", "被:bèi", "他:Tā", "停车:tíngchē", "乱:luàn", "罚:fá"),
        correctAnswer = "他,乱,停车,被,罚,了钱。",
        illustrationRes = 0,
        audioToSpeak = "他乱停车被罚了钱。"
    ),

    Exercise(
        id = "u168_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita semua tidak boleh melakukan hal yang melanggar hukum.",
        targetHanzi = "我们 都 不能 做 违法 的事。",
        targetPinyin = "Wǒmen dōu bùnéng zuò wéifǎ deshì.",
        wordChips = listOf("违法:wéifǎ", "做:zuò", "的事。:deshì.", "都:dōu", "我们:Wǒmen", "不能:bùnéng"),
        correctAnswer = "我们,都,不能,做,违法,的事。",
        audioToSpeak = "我们都不能做违法的事。"
    )
)
