package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab78Stage2Part1Exercises = listOf(
    Exercise(
        id = "u78_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我买了一本杂志。",
        targetPinyin = "Wǒ mǎi le yìběn zázhì.",
        targetTranslation = "Saya membeli sebuah majalah.",
        dialogueSpeakerText = "今天的观众很多。",
        dialogueSpeakerPinyin = "Jīntiān de guānzhòng hěnduō.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("一本:yìběn", "了:le", "杂志。:zázhì.", "买:mǎi", "我:Wǒ"),
        correctAnswer = "我,买,了,一本,杂志。",
        audioToSpeak = "我买了一本杂志。"
    ),
    Exercise(
        id = "u78_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天的观众很多。",
        targetPinyin = "Jīntiān de guānzhòng hěnduō.",
        targetTranslation = "Penonton hari ini sangat banyak.",
        dialogueSpeakerText = "我买了一本杂志。",
        dialogueSpeakerPinyin = "Wǒ mǎi le yìběn zázhì.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很多。:hěnduō.", "今天:Jīntiān", "的:de", "观众:guānzhòng"),
        correctAnswer = "今天,的,观众,很多。",
        audioToSpeak = "今天的观众很多。"
    ),
    Exercise(
        id = "u78_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我买了一本杂志。",
        targetPinyin = "Wǒ mǎi le yìběn zázhì.",
        targetTranslation = "Saya membeli sebuah majalah.",
        sentenceWithBlank = "____ 买 了 一本 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "杂志。:zázhì.", "一本:yìběn", "了:le"),
        correctAnswer = "我,杂志。",
        audioToSpeak = "我买了一本杂志。"
    ),
    Exercise(
        id = "u78_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天的观众很多。",
        targetPinyin = "Jīntiān de guānzhòng hěnduō.",
        targetTranslation = "Penonton hari ini sangat banyak.",
        sentenceWithBlank = "____ 的 观众 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "很多。:hěnduō.", "的:de", "观众:guānzhòng"),
        correctAnswer = "今天,很多。",
        audioToSpeak = "今天的观众很多。"
    ),
    Exercise(
        id = "u78_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "杂志",
        targetPinyin = "zázhì",
        targetTranslation = "Majalah",
        correctAnswer = "Majalah",
        audioToSpeak = "杂志",
        pictureOptions = listOf(
            PictureOption("u78_s2_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u78_s2_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u78_s2_p1_opt1_1", "Majalah", "", R.drawable.art_gram_future, true),
            PictureOption("u78_s2_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u78_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "读者",
        targetPinyin = "dúzhě",
        targetTranslation = "Pembaca",
        correctAnswer = "Pembaca",
        audioToSpeak = "读者",
        pictureOptions = listOf(
            PictureOption("u78_s2_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u78_s2_p1_opt2_1", "Pembaca", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u78_s2_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u78_s2_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u78_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "观众",
        targetPinyin = "guānzhòng",
        targetTranslation = "Penonton / hadirin",
        correctAnswer = "Penonton / hadirin",
        audioToSpeak = "观众",
        pictureOptions = listOf(
            PictureOption("u78_s2_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u78_s2_p1_q3_pc1_opt1", "Penonton / hadirin", "", R.drawable.art_social_party, true),
            PictureOption("u78_s2_p1_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u78_s2_p1_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u78_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u78_s2_p1_m3_1", "杂志", "zázhì", "Majalah"),
            MatchPairItem("u78_s2_p1_m3_2", "读者", "dúzhě", "Pembaca"),
            MatchPairItem("u78_s2_p1_m3_3", "观众", "guānzhòng", "Penonton / hadirin")
        )
    ),

    Exercise(
        id = "u78_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Majalah",
        sentenceWithBlank = "杂志 (________)",
        targetHanzi = "杂志",
        targetPinyin = "zázhì",
        correctAnswer = "zazhi",
        keyboardKeys = listOf("z", "a", "h", "i", "e", "o", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "杂志"
    ),

    Exercise(
        id = "u78_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pembaca",
        sentenceWithBlank = "读者 (________)",
        targetHanzi = "读者",
        targetPinyin = "dúzhě",
        correctAnswer = "duzhe",
        keyboardKeys = listOf("d", "u", "z", "h", "e", "a", "i", "o", "n", "g", "s", "t"),
        audioToSpeak = "读者"
    ),

    Exercise(
        id = "u78_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 买 了 一本 杂志。",
        targetPinyin = "Wǒ mǎi le yìběn zázhì.",
        targetTranslation = "Saya membeli sebuah majalah.",
        correctAnswer = "Saya membeli sebuah majalah.",
        audioToSpeak = "我买了一本杂志。",
        options = listOf(
            "Saya membeli sebuah majalah.",
            "Majalah ini memiliki banyak pembaca muda.",
            "Setelah film selesai, para penonton semua tertawa.",
            "Lagu ini sangat populer."
        )
    ),

    Exercise(
        id = "u78_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今天 的 观众 很多。",
        targetPinyin = "Jīntiān de guānzhòng hěnduō.",
        targetTranslation = "Penonton hari ini sangat banyak.",
        correctAnswer = "Penonton hari ini sangat banyak.",
        illustrationRes = 0,
        audioToSpeak = "今天的观众很多。",
        options = listOf(
            "Penonton hari ini sangat banyak.",
            "Hari ini jalanan sangat ramai.",
            "Dari luar terdengar suara yang sangat keras.",
            "Tahun ini baju dengan warna seperti ini sangat populer."
        )
    ),

    Exercise(
        id = "u78_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya membeli sebuah majalah.",
        targetHanzi = "我 买 了 一本 杂志。",
        targetPinyin = "Wǒ mǎi le yìběn zázhì.",
        wordChips = listOf("一本:yìběn", "了:le", "杂志。:zázhì.", "买:mǎi", "我:Wǒ"),
        correctAnswer = "我,买,了,一本,杂志。",
        illustrationRes = 0,
        audioToSpeak = "我买了一本杂志。"
    ),

    Exercise(
        id = "u78_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Penonton hari ini sangat banyak.",
        targetHanzi = "今天 的 观众 很多。",
        targetPinyin = "Jīntiān de guānzhòng hěnduō.",
        wordChips = listOf("很多。:hěnduō.", "今天:Jīntiān", "的:de", "观众:guānzhòng"),
        correctAnswer = "今天,的,观众,很多。",
        audioToSpeak = "今天的观众很多。"
    )
)

val bab78Stage2Part2Exercises = listOf(
    Exercise(
        id = "u78_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "读者",
        targetPinyin = "dúzhě",
        targetTranslation = "Pembaca",
        correctAnswer = "Pembaca",
        audioToSpeak = "读者",
        pictureOptions = listOf(
            PictureOption("u78_s2_p2_opt1_1", "Pembaca", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u78_s2_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u78_s2_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u78_s2_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u78_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "观众",
        targetPinyin = "guānzhòng",
        targetTranslation = "Penonton / hadirin",
        correctAnswer = "Penonton / hadirin",
        audioToSpeak = "观众",
        pictureOptions = listOf(
            PictureOption("u78_s2_p2_opt2_1", "Penonton / hadirin", "", R.drawable.art_social_party, true),
            PictureOption("u78_s2_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u78_s2_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u78_s2_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u78_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "杂志",
        targetPinyin = "zázhì",
        targetTranslation = "Majalah",
        correctAnswer = "Majalah",
        audioToSpeak = "杂志",
        pictureOptions = listOf(
            PictureOption("u78_s2_p2_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u78_s2_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u78_s2_p2_q3_pc1_opt4", "Majalah", "", R.drawable.art_gram_future, true),
            PictureOption("u78_s2_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u78_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u78_s2_p2_m3_1", "杂志", "zázhì", "Majalah"),
            MatchPairItem("u78_s2_p2_m3_2", "读者", "dúzhě", "Pembaca"),
            MatchPairItem("u78_s2_p2_m3_3", "观众", "guānzhòng", "Penonton / hadirin")
        )
    ),

    Exercise(
        id = "u78_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pembaca",
        sentenceWithBlank = "读者 (________)",
        targetHanzi = "读者",
        targetPinyin = "dúzhě",
        correctAnswer = "duzhe",
        keyboardKeys = listOf("d", "u", "z", "h", "e", "a", "i", "o", "n", "g", "s", "t"),
        audioToSpeak = "读者"
    ),

    Exercise(
        id = "u78_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Penonton / hadirin",
        sentenceWithBlank = "观众 (________)",
        targetHanzi = "观众",
        targetPinyin = "guānzhòng",
        correctAnswer = "guanzhong",
        keyboardKeys = listOf("g", "u", "a", "n", "z", "h", "o", "e", "i", "s", "t", "l"),
        audioToSpeak = "观众"
    ),

    Exercise(
        id = "u78_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这本 杂志 有 很多 年轻 读者。",
        targetPinyin = "Zhèběn zázhì yǒu hěnduō niánqīng dúzhě.",
        targetTranslation = "Majalah ini memiliki banyak pembaca muda.",
        correctAnswer = "Majalah ini memiliki banyak pembaca muda.",
        audioToSpeak = "这本杂志有很多年轻读者。",
        options = listOf(
            "Majalah ini memiliki banyak pembaca muda.",
            "Setelah film selesai, para penonton semua tertawa.",
            "Lagu ini sangat populer.",
            "Hari ini jalanan sangat ramai."
        )
    ),

    Exercise(
        id = "u78_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "电影 结束后， 观众 都 笑 了。",
        targetPinyin = "Diànyǐng jiéshùhòu, guānzhòng dōu xiào le.",
        targetTranslation = "Setelah film selesai, para penonton semua tertawa.",
        correctAnswer = "Setelah film selesai, para penonton semua tertawa.",
        illustrationRes = 0,
        audioToSpeak = "电影结束后，观众都笑了。",
        options = listOf(
            "Setelah film selesai, para penonton semua tertawa.",
            "Dari luar terdengar suara yang sangat keras.",
            "Tahun ini baju dengan warna seperti ini sangat populer.",
            "Dia sudah meminta maaf kepada saya."
        )
    ),

    Exercise(
        id = "u78_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Majalah ini memiliki banyak pembaca muda.",
        targetHanzi = "这本 杂志 有 很多 年轻 读者。",
        targetPinyin = "Zhèběn zázhì yǒu hěnduō niánqīng dúzhě.",
        wordChips = listOf("年轻:niánqīng", "读者。:dúzhě.", "这本:Zhèběn", "杂志:zázhì", "有:yǒu", "很多:hěnduō"),
        correctAnswer = "这本,杂志,有,很多,年轻,读者。",
        illustrationRes = 0,
        audioToSpeak = "这本杂志有很多年轻读者。"
    ),

    Exercise(
        id = "u78_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah film selesai, para penonton semua tertawa.",
        targetHanzi = "电影 结束后， 观众 都 笑 了。",
        targetPinyin = "Diànyǐng jiéshùhòu, guānzhòng dōu xiào le.",
        wordChips = listOf("笑:xiào", "了。:le.", "观众:guānzhòng", "都:dōu", "电影:Diànyǐng", "结束后，:jiéshùhòu,"),
        correctAnswer = "电影,结束后，,观众,都,笑,了。",
        audioToSpeak = "电影结束后，观众都笑了。"
    )
)
