package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab113Stage1Part1Exercises = listOf(
    Exercise(
        id = "u113_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "外面太吵了。",
        targetPinyin = "Wàimiàn tài chǎo le.",
        targetTranslation = "Di luar terlalu bising.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了。:le.", "外面:Wàimiàn", "太:tài", "吵:chǎo"),
        correctAnswer = "外面,太,吵,了。",
        audioToSpeak = "外面太吵了。"
    ),
    Exercise(
        id = "u113_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "不要总是抱怨。",
        targetPinyin = "Bùyào zǒngshì bàoyuàn.",
        targetTranslation = "Jangan selalu mengeluh.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("抱怨。:bàoyuàn.", "不要:Bùyào", "总是:zǒngshì"),
        correctAnswer = "不要,总是,抱怨。",
        audioToSpeak = "不要总是抱怨。"
    ),
    Exercise(
        id = "u113_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "外面太吵了。",
        targetPinyin = "Wàimiàn tài chǎo le.",
        targetTranslation = "Di luar terlalu bising.",
        sentenceWithBlank = "____ 太 吵 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("外面:Wàimiàn", "了。:le.", "太:tài", "吵:chǎo"),
        correctAnswer = "外面,了。",
        audioToSpeak = "外面太吵了。"
    ),
    Exercise(
        id = "u113_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "不要总是抱怨。",
        targetPinyin = "Bùyào zǒngshì bàoyuàn.",
        targetTranslation = "Jangan selalu mengeluh.",
        sentenceWithBlank = "____ 总是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("不要:Bùyào", "抱怨。:bàoyuàn.", "总是:zǒngshì", "了。:le."),
        correctAnswer = "不要,抱怨。",
        audioToSpeak = "不要总是抱怨。"
    ),
    Exercise(
        id = "u113_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吵",
        targetPinyin = "chǎo",
        targetTranslation = "Bising / bertengkar",
        correctAnswer = "Bising / bertengkar",
        audioToSpeak = "吵",
        pictureOptions = listOf(
            PictureOption("u113_s1_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u113_s1_p1_opt1_1", "Bising / bertengkar", "", R.drawable.art_pos_in, true),
            PictureOption("u113_s1_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u113_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u113_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "骂",
        targetPinyin = "mà",
        targetTranslation = "Memarahi",
        correctAnswer = "Memarahi",
        audioToSpeak = "骂",
        pictureOptions = listOf(
            PictureOption("u113_s1_p1_opt2_1", "Memarahi", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u113_s1_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u113_s1_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u113_s1_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u113_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "抱怨",
        targetPinyin = "bàoyuàn",
        targetTranslation = "Mengeluh",
        correctAnswer = "Mengeluh",
        audioToSpeak = "抱怨",
        pictureOptions = listOf(
            PictureOption("u113_s1_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u113_s1_p1_q3_pc1_opt2", "Mengeluh", "", R.drawable.art_digi_internet, true),
            PictureOption("u113_s1_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u113_s1_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u113_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u113_s1_p1_m3_1", "吵", "chǎo", "Bising / bertengkar"),
            MatchPairItem("u113_s1_p1_m3_2", "骂", "mà", "Memarahi"),
            MatchPairItem("u113_s1_p1_m3_3", "抱怨", "bàoyuàn", "Mengeluh")
        )
    ),

    Exercise(
        id = "u113_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bising / bertengkar",
        sentenceWithBlank = "吵 (________)",
        targetHanzi = "吵",
        targetPinyin = "chǎo",
        correctAnswer = "chao",
        keyboardKeys = listOf("c", "h", "a", "o", "e", "i", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "吵"
    ),

    Exercise(
        id = "u113_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memarahi",
        sentenceWithBlank = "骂 (________)",
        targetHanzi = "骂",
        targetPinyin = "mà",
        correctAnswer = "ma",
        keyboardKeys = listOf("m", "a", "e", "i", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "骂"
    ),

    Exercise(
        id = "u113_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "外面 太 吵 了。",
        targetPinyin = "Wàimiàn tài chǎo le.",
        targetTranslation = "Di luar terlalu bising.",
        correctAnswer = "Di luar terlalu bising.",
        audioToSpeak = "外面太吵了。",
        options = listOf(
            "Di luar terlalu bising.",
            "Jangan salahkan aku!",
            "Mereka ada sedikit konflik.",
            "Mendengarkan musik dapat meredakan tekanan kerja."
        )
    ),

    Exercise(
        id = "u113_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "不要 总是 抱怨。",
        targetPinyin = "Bùyào zǒngshì bàoyuàn.",
        targetTranslation = "Jangan selalu mengeluh.",
        correctAnswer = "Jangan selalu mengeluh.",
        illustrationRes = 0,
        audioToSpeak = "不要总是抱怨。",
        options = listOf(
            "Jangan selalu mengeluh.",
            "Mendengarkan musik dapat meredakan tekanan kerja.",
            "Saat ada konflik mari kita bicara baik-baik.",
            "Kami saling mempercayai satu sama lain."
        )
    ),

    Exercise(
        id = "u113_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di luar terlalu bising.",
        targetHanzi = "外面 太 吵 了。",
        targetPinyin = "Wàimiàn tài chǎo le.",
        wordChips = listOf("了。:le.", "外面:Wàimiàn", "太:tài", "吵:chǎo"),
        correctAnswer = "外面,太,吵,了。",
        illustrationRes = 0,
        audioToSpeak = "外面太吵了。"
    ),

    Exercise(
        id = "u113_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan selalu mengeluh.",
        targetHanzi = "不要 总是 抱怨。",
        targetPinyin = "Bùyào zǒngshì bàoyuàn.",
        wordChips = listOf("抱怨。:bàoyuàn.", "不要:Bùyào", "总是:zǒngshì"),
        correctAnswer = "不要,总是,抱怨。",
        audioToSpeak = "不要总是抱怨。"
    )
)

val bab113Stage1Part2Exercises = listOf(
    Exercise(
        id = "u113_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "骂",
        targetPinyin = "mà",
        targetTranslation = "Memarahi",
        correctAnswer = "Memarahi",
        audioToSpeak = "骂",
        pictureOptions = listOf(
            PictureOption("u113_s1_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u113_s1_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u113_s1_p2_opt1_1", "Memarahi", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u113_s1_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u113_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "抱怨",
        targetPinyin = "bàoyuàn",
        targetTranslation = "Mengeluh",
        correctAnswer = "Mengeluh",
        audioToSpeak = "抱怨",
        pictureOptions = listOf(
            PictureOption("u113_s1_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u113_s1_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u113_s1_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u113_s1_p2_opt2_1", "Mengeluh", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u113_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吵",
        targetPinyin = "chǎo",
        targetTranslation = "Bising / bertengkar",
        correctAnswer = "Bising / bertengkar",
        audioToSpeak = "吵",
        pictureOptions = listOf(
            PictureOption("u113_s1_p2_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u113_s1_p2_q3_pc1_opt2", "Bising / bertengkar", "", R.drawable.art_pos_in, true),
            PictureOption("u113_s1_p2_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u113_s1_p2_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u113_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u113_s1_p2_m3_1", "吵", "chǎo", "Bising / bertengkar"),
            MatchPairItem("u113_s1_p2_m3_2", "骂", "mà", "Memarahi"),
            MatchPairItem("u113_s1_p2_m3_3", "抱怨", "bàoyuàn", "Mengeluh")
        )
    ),

    Exercise(
        id = "u113_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memarahi",
        sentenceWithBlank = "骂 (________)",
        targetHanzi = "骂",
        targetPinyin = "mà",
        correctAnswer = "ma",
        keyboardKeys = listOf("m", "a", "e", "i", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "骂"
    ),

    Exercise(
        id = "u113_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengeluh",
        sentenceWithBlank = "抱怨 (________)",
        targetHanzi = "抱怨",
        targetPinyin = "bàoyuàn",
        correctAnswer = "baoyuan",
        keyboardKeys = listOf("b", "a", "o", "y", "u", "n", "e", "i", "g", "h", "s", "t"),
        audioToSpeak = "抱怨"
    ),

    Exercise(
        id = "u113_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他们 昨天 为 小事 吵 起来。",
        targetPinyin = "Tāmen zuótiān wèi xiǎoshì chǎo qǐlái.",
        targetTranslation = "Kemarin mereka bertengkar karena hal kecil.",
        correctAnswer = "Kemarin mereka bertengkar karena hal kecil.",
        audioToSpeak = "他们昨天为小事吵起来。",
        options = listOf(
            "Kemarin mereka bertengkar karena hal kecil.",
            "Mereka ada sedikit konflik.",
            "Mendengarkan musik dapat meredakan tekanan kerja.",
            "Saat ada konflik mari kita bicara baik-baik."
        )
    ),

    Exercise(
        id = "u113_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "生气 时 不要 随便 骂 人。",
        targetPinyin = "Shēngqì shí bùyào suíbiàn mà rén.",
        targetTranslation = "Saat marah jangan sembarangan memarahi orang.",
        correctAnswer = "Saat marah jangan sembarangan memarahi orang.",
        illustrationRes = 0,
        audioToSpeak = "生气时不要随便骂人。",
        options = listOf(
            "Saat marah jangan sembarangan memarahi orang.",
            "Saat ada konflik mari kita bicara baik-baik.",
            "Kami saling mempercayai satu sama lain.",
            "Semua orang harus mematuhi aturan."
        )
    ),

    Exercise(
        id = "u113_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kemarin mereka bertengkar karena hal kecil.",
        targetHanzi = "他们 昨天 为 小事 吵 起来。",
        targetPinyin = "Tāmen zuótiān wèi xiǎoshì chǎo qǐlái.",
        wordChips = listOf("昨天:zuótiān", "小事:xiǎoshì", "吵:chǎo", "他们:Tāmen", "起来。:qǐlái.", "为:wèi"),
        correctAnswer = "他们,昨天,为,小事,吵,起来。",
        illustrationRes = 0,
        audioToSpeak = "他们昨天为小事吵起来。"
    ),

    Exercise(
        id = "u113_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat marah jangan sembarangan memarahi orang.",
        targetHanzi = "生气 时 不要 随便 骂 人。",
        targetPinyin = "Shēngqì shí bùyào suíbiàn mà rén.",
        wordChips = listOf("随便:suíbiàn", "不要:bùyào", "生气:Shēngqì", "人。:rén.", "时:shí", "骂:mà"),
        correctAnswer = "生气,时,不要,随便,骂,人。",
        audioToSpeak = "生气时不要随便骂人。"
    )
)
