package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab128Stage6Part1Exercises = listOf(
    Exercise(
        id = "u128_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你衣服穿反了。",
        targetPinyin = "Nǐ yīfu chuān fǎn le.",
        targetTranslation = "Bajumu dipakai terbalik.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("衣服:yīfu", "你:Nǐ", "反:fǎn", "穿:chuān", "了。:le."),
        correctAnswer = "你,衣服,穿,反,了。",
        audioToSpeak = "你衣服穿反了。"
    ),
    Exercise(
        id = "u128_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "不能违反交通规则。",
        targetPinyin = "Bùnéng wéifǎn jiāotōng guīzé.",
        targetTranslation = "Tidak boleh melanggar aturan lalu lintas.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("交通:jiāotōng", "违反:wéifǎn", "不能:Bùnéng", "规则。:guīzé."),
        correctAnswer = "不能,违反,交通,规则。",
        audioToSpeak = "不能违反交通规则。"
    ),
    Exercise(
        id = "u128_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你衣服穿反了。",
        targetPinyin = "Nǐ yīfu chuān fǎn le.",
        targetTranslation = "Bajumu dipakai terbalik.",
        sentenceWithBlank = "____ 衣服 穿 反 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "了。:le.", "衣服:yīfu", "反:fǎn"),
        correctAnswer = "你,了。",
        audioToSpeak = "你衣服穿反了。"
    ),
    Exercise(
        id = "u128_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "不能违反交通规则。",
        targetPinyin = "Bùnéng wéifǎn jiāotōng guīzé.",
        targetTranslation = "Tidak boleh melanggar aturan lalu lintas.",
        sentenceWithBlank = "____ 违反 交通 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("不能:Bùnéng", "规则。:guīzé.", "交通:jiāotōng", "违反:wéifǎn"),
        correctAnswer = "不能,规则。",
        audioToSpeak = "不能违反交通规则。"
    ),
    Exercise(
        id = "u128_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "反",
        targetPinyin = "fǎn",
        targetTranslation = "terbalik, menentang",
        correctAnswer = "terbalik, menentang",
        audioToSpeak = "反",
        pictureOptions = listOf(
            PictureOption("u128_s6_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u128_s6_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u128_s6_p1_opt1_1", "terbalik, menentang", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u128_s6_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u128_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "反而",
        targetPinyin = "fǎn’ér",
        targetTranslation = "sebaliknya, malah",
        correctAnswer = "sebaliknya, malah",
        audioToSpeak = "反而",
        pictureOptions = listOf(
            PictureOption("u128_s6_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u128_s6_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u128_s6_p1_opt2_1", "sebaliknya, malah", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u128_s6_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u128_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "违反",
        targetPinyin = "wéifǎn",
        targetTranslation = "melanggar",
        correctAnswer = "melanggar",
        audioToSpeak = "违反",
        pictureOptions = listOf(
            PictureOption("u128_s6_p1_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u128_s6_p1_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u128_s6_p1_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u128_s6_p1_q3_pc1_opt2", "melanggar", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u128_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u128_s6_p1_m3_1", "反", "fǎn", "terbalik, menentang"),
            MatchPairItem("u128_s6_p1_m3_2", "反而", "fǎn’ér", "sebaliknya, malah"),
            MatchPairItem("u128_s6_p1_m3_3", "违反", "wéifǎn", "melanggar")
        )
    ),

    Exercise(
        id = "u128_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terbalik, menentang",
        sentenceWithBlank = "反 (________)",
        targetHanzi = "反",
        targetPinyin = "fǎn",
        correctAnswer = "fan",
        keyboardKeys = listOf("f", "a", "n", "e", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "反"
    ),

    Exercise(
        id = "u128_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebaliknya, malah",
        sentenceWithBlank = "反而 (________)",
        targetHanzi = "反而",
        targetPinyin = "fǎn’ér",
        correctAnswer = "faner",
        keyboardKeys = listOf("f", "a", "n", "e", "r", "i", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "反而"
    ),

    Exercise(
        id = "u128_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 衣服 穿 反 了。",
        targetPinyin = "Nǐ yīfu chuān fǎn le.",
        targetTranslation = "Bajumu dipakai terbalik.",
        correctAnswer = "Bajumu dipakai terbalik.",
        audioToSpeak = "你衣服穿反了。",
        options = listOf(
            "Bajumu dipakai terbalik.",
            "Hari ini panasnya luar biasa.",
            "Dia semalam sayangnya terkena flu berat.",
            "Perut sakit luar biasa, cepat ke rumah sakit."
        )
    ),

    Exercise(
        id = "u128_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "不能 违反 交通 规则。",
        targetPinyin = "Bùnéng wéifǎn jiāotōng guīzé.",
        targetTranslation = "Tidak boleh melanggar aturan lalu lintas.",
        correctAnswer = "Tidak boleh melanggar aturan lalu lintas.",
        illustrationRes = 0,
        audioToSpeak = "不能违反交通规则。",
        options = listOf(
            "Tidak boleh melanggar aturan lalu lintas.",
            "Bajumu dipakai terbalik.",
            "Setelah minum obat, penyakitnya malah makin parah.",
            "Semua orang tidak seharusnya melanggar peraturan perusahaan."
        )
    ),

    Exercise(
        id = "u128_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bajumu dipakai terbalik.",
        targetHanzi = "你 衣服 穿 反 了。",
        targetPinyin = "Nǐ yīfu chuān fǎn le.",
        wordChips = listOf("衣服:yīfu", "你:Nǐ", "反:fǎn", "穿:chuān", "了。:le."),
        correctAnswer = "你,衣服,穿,反,了。",
        illustrationRes = 0,
        audioToSpeak = "你衣服穿反了。"
    ),

    Exercise(
        id = "u128_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tidak boleh melanggar aturan lalu lintas.",
        targetHanzi = "不能 违反 交通 规则。",
        targetPinyin = "Bùnéng wéifǎn jiāotōng guīzé.",
        wordChips = listOf("交通:jiāotōng", "违反:wéifǎn", "不能:Bùnéng", "规则。:guīzé."),
        correctAnswer = "不能,违反,交通,规则。",
        audioToSpeak = "不能违反交通规则。"
    )
)

val bab128Stage6Part2Exercises = listOf(
    Exercise(
        id = "u128_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "反而",
        targetPinyin = "fǎn’ér",
        targetTranslation = "sebaliknya, malah",
        correctAnswer = "sebaliknya, malah",
        audioToSpeak = "反而",
        pictureOptions = listOf(
            PictureOption("u128_s6_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u128_s6_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u128_s6_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u128_s6_p2_opt1_1", "sebaliknya, malah", "", R.drawable.art_expr_oh_my, true)
        )
    ),

    Exercise(
        id = "u128_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "违反",
        targetPinyin = "wéifǎn",
        targetTranslation = "melanggar",
        correctAnswer = "melanggar",
        audioToSpeak = "违反",
        pictureOptions = listOf(
            PictureOption("u128_s6_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u128_s6_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u128_s6_p2_opt2_1", "melanggar", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u128_s6_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u128_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "反",
        targetPinyin = "fǎn",
        targetTranslation = "terbalik, menentang",
        correctAnswer = "terbalik, menentang",
        audioToSpeak = "反",
        pictureOptions = listOf(
            PictureOption("u128_s6_p2_q3_pc1_opt1", "terbalik, menentang", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u128_s6_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u128_s6_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u128_s6_p2_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u128_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u128_s6_p2_m3_1", "反", "fǎn", "terbalik, menentang"),
            MatchPairItem("u128_s6_p2_m3_2", "反而", "fǎn’ér", "sebaliknya, malah"),
            MatchPairItem("u128_s6_p2_m3_3", "违反", "wéifǎn", "melanggar")
        )
    ),

    Exercise(
        id = "u128_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebaliknya, malah",
        sentenceWithBlank = "反而 (________)",
        targetHanzi = "反而",
        targetPinyin = "fǎn’ér",
        correctAnswer = "faner",
        keyboardKeys = listOf("f", "a", "n", "e", "r", "i", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "反而"
    ),

    Exercise(
        id = "u128_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melanggar",
        sentenceWithBlank = "违反 (________)",
        targetHanzi = "违反",
        targetPinyin = "wéifǎn",
        correctAnswer = "weifan",
        keyboardKeys = listOf("w", "e", "i", "f", "a", "n", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "违反"
    ),

    Exercise(
        id = "u128_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "吃了药 后， 病 反而 更 重。",
        targetPinyin = "Chīleyào hòu, bìng fǎn'ér gèng zhòng.",
        targetTranslation = "Setelah minum obat, penyakitnya malah makin parah.",
        correctAnswer = "Setelah minum obat, penyakitnya malah makin parah.",
        audioToSpeak = "吃了药后，病反而更重。",
        options = listOf(
            "Setelah minum obat, penyakitnya malah makin parah.",
            "Dia semalam sayangnya terkena flu berat.",
            "Perut sakit luar biasa, cepat ke rumah sakit.",
            "Masakan ini terlalu hambar."
        )
    ),

    Exercise(
        id = "u128_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 都 不应该 违反 公司 规定。",
        targetPinyin = "Dàjiā dōu bùyīnggāi wéifǎn gōngsī guīdìng.",
        targetTranslation = "Semua orang tidak seharusnya melanggar peraturan perusahaan.",
        correctAnswer = "Semua orang tidak seharusnya melanggar peraturan perusahaan.",
        illustrationRes = 0,
        audioToSpeak = "大家都不应该违反公司规定。",
        options = listOf(
            "Semua orang tidak seharusnya melanggar peraturan perusahaan.",
            "Tidak boleh melanggar aturan lalu lintas.",
            "Setelah minum obat, penyakitnya malah makin parah.",
            "Kami mengikuti kegiatan bersama."
        )
    ),

    Exercise(
        id = "u128_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah minum obat, penyakitnya malah makin parah.",
        targetHanzi = "吃了药 后， 病 反而 更 重。",
        targetPinyin = "Chīleyào hòu, bìng fǎn'ér gèng zhòng.",
        wordChips = listOf("病:bìng", "重。:zhòng.", "吃了药:Chīleyào", "反而:fǎn'ér", "后，:hòu,", "更:gèng"),
        correctAnswer = "吃了药,后，,病,反而,更,重。",
        illustrationRes = 0,
        audioToSpeak = "吃了药后，病反而更重。"
    ),

    Exercise(
        id = "u128_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang tidak seharusnya melanggar peraturan perusahaan.",
        targetHanzi = "大家 都 不应该 违反 公司 规定。",
        targetPinyin = "Dàjiā dōu bùyīnggāi wéifǎn gōngsī guīdìng.",
        wordChips = listOf("都:dōu", "不应该:bùyīnggāi", "大家:Dàjiā", "公司:gōngsī", "规定。:guīdìng.", "违反:wéifǎn"),
        correctAnswer = "大家,都,不应该,违反,公司,规定。",
        audioToSpeak = "大家都不应该违反公司规定。"
    )
)
