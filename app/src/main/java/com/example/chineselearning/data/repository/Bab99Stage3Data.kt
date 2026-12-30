package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab99Stage3Part1Exercises = listOf(
    Exercise(
        id = "u99_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他想当老师。",
        targetPinyin = "Tā xiǎng dāng lǎoshī.",
        targetTranslation = "Dia ingin menjadi guru.",
        dialogueSpeakerText = "很高兴认识你！",
        dialogueSpeakerPinyin = "Hěn gāoxìng rènshi nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("当:dāng", "老师。:lǎoshī.", "他:Tā", "想:xiǎng"),
        correctAnswer = "他,想,当,老师。",
        audioToSpeak = "他想当老师。"
    ),
    Exercise(
        id = "u99_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "当时我不在家。",
        targetPinyin = "Dāngshí wǒ bú zài jiā.",
        targetTranslation = "Pada saat itu aku tidak di rumah.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我:wǒ", "当时:Dāngshí", "不:bú", "在:zài", "家。:jiā."),
        correctAnswer = "当时,我,不,在,家。",
        audioToSpeak = "当时我不在家。"
    ),
    Exercise(
        id = "u99_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他想当老师。",
        targetPinyin = "Tā xiǎng dāng lǎoshī.",
        targetTranslation = "Dia ingin menjadi guru.",
        sentenceWithBlank = "____ 想 当 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "老师。:lǎoshī.", "当:dāng", "想:xiǎng"),
        correctAnswer = "他,老师。",
        audioToSpeak = "他想当老师。"
    ),
    Exercise(
        id = "u99_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "当时我不在家。",
        targetPinyin = "Dāngshí wǒ bú zài jiā.",
        targetTranslation = "Pada saat itu aku tidak di rumah.",
        sentenceWithBlank = "____ 我 不 在 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("当时:Dāngshí", "家。:jiā.", "我:wǒ", "不:bú"),
        correctAnswer = "当时,家。",
        audioToSpeak = "当时我不在家。"
    ),
    Exercise(
        id = "u99_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当",
        targetPinyin = "dāng",
        targetTranslation = "Saat / menjadi",
        correctAnswer = "Saat / menjadi",
        audioToSpeak = "当",
        pictureOptions = listOf(
            PictureOption("u99_s3_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u99_s3_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u99_s3_p1_opt1_1", "Saat / menjadi", "", R.drawable.art_fam_home, true),
            PictureOption("u99_s3_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u99_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当时",
        targetPinyin = "dāngshí",
        targetTranslation = "Pada saat itu",
        correctAnswer = "Pada saat itu",
        audioToSpeak = "当时",
        pictureOptions = listOf(
            PictureOption("u99_s3_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u99_s3_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u99_s3_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u99_s3_p1_opt2_1", "Pada saat itu", "", R.drawable.art_time_clock, true)
        )
    ),

    Exercise(
        id = "u99_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "之后",
        targetPinyin = "zhīhòu",
        targetTranslation = "Setelah itu",
        correctAnswer = "Setelah itu",
        audioToSpeak = "之后",
        pictureOptions = listOf(
            PictureOption("u99_s3_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u99_s3_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u99_s3_p1_q3_pc1_opt1", "Setelah itu", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u99_s3_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u99_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u99_s3_p1_m3_1", "当", "dāng", "Saat / menjadi"),
            MatchPairItem("u99_s3_p1_m3_2", "当时", "dāngshí", "Pada saat itu"),
            MatchPairItem("u99_s3_p1_m3_3", "之后", "zhīhòu", "Setelah itu")
        )
    ),

    Exercise(
        id = "u99_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Saat / menjadi",
        sentenceWithBlank = "当 (________)",
        targetHanzi = "当",
        targetPinyin = "dāng",
        correctAnswer = "dang",
        keyboardKeys = listOf("d", "a", "n", "g", "e", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "当"
    ),

    Exercise(
        id = "u99_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pada saat itu",
        sentenceWithBlank = "当时 (________)",
        targetHanzi = "当时",
        targetPinyin = "dāngshí",
        correctAnswer = "dangshi",
        keyboardKeys = listOf("d", "a", "n", "g", "s", "h", "i", "e", "o", "u", "t", "l"),
        audioToSpeak = "当时"
    ),

    Exercise(
        id = "u99_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 想 当 老师。",
        targetPinyin = "Tā xiǎng dāng lǎoshī.",
        targetTranslation = "Dia ingin menjadi guru.",
        correctAnswer = "Dia ingin menjadi guru.",
        audioToSpeak = "他想当老师。",
        options = listOf(
            "Dia ingin menjadi guru.",
            "Istirahat lima menit, lalu kita lanjut belajar.",
            "Pada saat itu aku tidak di rumah.",
            "Setelah pulang kelas aku pergi membeli buah."
        )
    ),

    Exercise(
        id = "u99_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "当时 我 不 在 家。",
        targetPinyin = "Dāngshí wǒ bú zài jiā.",
        targetTranslation = "Pada saat itu aku tidak di rumah.",
        correctAnswer = "Pada saat itu aku tidak di rumah.",
        illustrationRes = 0,
        audioToSpeak = "当时我不在家。",
        options = listOf(
            "Pada saat itu aku tidak di rumah.",
            "Dia sejak dulu tidak pernah terlambat.",
            "Sekitar Imlek sangat ramai.",
            "Bulan apa yang paling kamu suka?"
        )
    ),

    Exercise(
        id = "u99_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia ingin menjadi guru.",
        targetHanzi = "他 想 当 老师。",
        targetPinyin = "Tā xiǎng dāng lǎoshī.",
        wordChips = listOf("当:dāng", "老师。:lǎoshī.", "他:Tā", "想:xiǎng"),
        correctAnswer = "他,想,当,老师。",
        illustrationRes = 0,
        audioToSpeak = "他想当老师。"
    ),

    Exercise(
        id = "u99_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pada saat itu aku tidak di rumah.",
        targetHanzi = "当时 我 不 在 家。",
        targetPinyin = "Dāngshí wǒ bú zài jiā.",
        wordChips = listOf("我:wǒ", "当时:Dāngshí", "不:bú", "在:zài", "家。:jiā."),
        correctAnswer = "当时,我,不,在,家。",
        audioToSpeak = "当时我不在家。"
    )
)

val bab99Stage3Part2Exercises = listOf(
    Exercise(
        id = "u99_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当时",
        targetPinyin = "dāngshí",
        targetTranslation = "Pada saat itu",
        correctAnswer = "Pada saat itu",
        audioToSpeak = "当时",
        pictureOptions = listOf(
            PictureOption("u99_s3_p2_opt1_1", "Pada saat itu", "", R.drawable.art_time_clock, true),
            PictureOption("u99_s3_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u99_s3_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u99_s3_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u99_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "之后",
        targetPinyin = "zhīhòu",
        targetTranslation = "Setelah itu",
        correctAnswer = "Setelah itu",
        audioToSpeak = "之后",
        pictureOptions = listOf(
            PictureOption("u99_s3_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u99_s3_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u99_s3_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u99_s3_p2_opt2_1", "Setelah itu", "", R.drawable.art_expr_oh_my, true)
        )
    ),

    Exercise(
        id = "u99_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当",
        targetPinyin = "dāng",
        targetTranslation = "Saat / menjadi",
        correctAnswer = "Saat / menjadi",
        audioToSpeak = "当",
        pictureOptions = listOf(
            PictureOption("u99_s3_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u99_s3_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u99_s3_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u99_s3_p2_q3_pc1_opt4", "Saat / menjadi", "", R.drawable.art_digi_internet, true)
        )
    ),
    Exercise(
        id = "u99_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u99_s3_p2_m3_1", "当", "dāng", "Saat / menjadi"),
            MatchPairItem("u99_s3_p2_m3_2", "当时", "dāngshí", "Pada saat itu"),
            MatchPairItem("u99_s3_p2_m3_3", "之后", "zhīhòu", "Setelah itu")
        )
    ),

    Exercise(
        id = "u99_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pada saat itu",
        sentenceWithBlank = "当时 (________)",
        targetHanzi = "当时",
        targetPinyin = "dāngshí",
        correctAnswer = "dangshi",
        keyboardKeys = listOf("d", "a", "n", "g", "s", "h", "i", "e", "o", "u", "t", "l"),
        audioToSpeak = "当时"
    ),

    Exercise(
        id = "u99_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Setelah itu",
        sentenceWithBlank = "之后 (________)",
        targetHanzi = "之后",
        targetPinyin = "zhīhòu",
        correctAnswer = "zhihou",
        keyboardKeys = listOf("z", "h", "i", "o", "u", "a", "e", "n", "g", "s", "t", "l"),
        audioToSpeak = "之后"
    ),

    Exercise(
        id = "u99_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下课 之后 我 去 买 水果。",
        targetPinyin = "Xiàkè zhīhòu wǒ qù mǎi shuǐguǒ.",
        targetTranslation = "Setelah pulang kelas aku pergi membeli buah.",
        correctAnswer = "Setelah pulang kelas aku pergi membeli buah.",
        audioToSpeak = "下课之后我去买水果。",
        options = listOf(
            "Setelah pulang kelas aku pergi membeli buah.",
            "Dia ingin menjadi guru.",
            "Pada saat itu aku tidak di rumah.",
            "Saat itu cuaca sangat dingin, kami semua pulang."
        )
    ),

    Exercise(
        id = "u99_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "当时 天 很冷， 我们 都 回家了。",
        targetPinyin = "Dāngshí tiān hěnlěng, wǒmen dōu huíjiāle.",
        targetTranslation = "Saat itu cuaca sangat dingin, kami semua pulang.",
        correctAnswer = "Saat itu cuaca sangat dingin, kami semua pulang.",
        illustrationRes = 0,
        audioToSpeak = "当时天很冷，我们都回家了。",
        options = listOf(
            "Saat itu cuaca sangat dingin, kami semua pulang.",
            "Sekitar Imlek sangat ramai.",
            "Bulan apa yang paling kamu suka?",
            "Aku belum pernah makan masakan ini sebelumnya."
        )
    ),

    Exercise(
        id = "u99_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah pulang kelas aku pergi membeli buah.",
        targetHanzi = "下课 之后 我 去 买 水果。",
        targetPinyin = "Xiàkè zhīhòu wǒ qù mǎi shuǐguǒ.",
        wordChips = listOf("水果。:shuǐguǒ.", "我:wǒ", "买:mǎi", "下课:Xiàkè", "之后:zhīhòu", "去:qù"),
        correctAnswer = "下课,之后,我,去,买,水果。",
        illustrationRes = 0,
        audioToSpeak = "下课之后我去买水果。"
    ),

    Exercise(
        id = "u99_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat itu cuaca sangat dingin, kami semua pulang.",
        targetHanzi = "当时 天 很冷， 我们 都 回家了。",
        targetPinyin = "Dāngshí tiān hěnlěng, wǒmen dōu huíjiāle.",
        wordChips = listOf("都:dōu", "当时:Dāngshí", "天:tiān", "很冷，:hěnlěng,", "回家了。:huíjiāle.", "我们:wǒmen"),
        correctAnswer = "当时,天,很冷，,我们,都,回家了。",
        audioToSpeak = "当时天很冷，我们都回家了。"
    )
)
