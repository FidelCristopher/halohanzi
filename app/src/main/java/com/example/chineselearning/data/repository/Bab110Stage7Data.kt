package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab110Stage7Part1Exercises = listOf(
    Exercise(
        id = "u110_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这件衣服刚好。",
        targetPinyin = "Zhè jiàn yīfu gānghǎo.",
        targetTranslation = "Baju ini ukurannya pas sekali.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("刚好。:gānghǎo.", "这:Zhè", "件:jiàn", "衣服:yīfu"),
        correctAnswer = "这,件,衣服,刚好。",
        audioToSpeak = "这件衣服刚好。"
    ),
    Exercise(
        id = "u110_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请尽快回来。",
        targetPinyin = "Qǐng jǐnkuài huílái.",
        targetTranslation = "Tolong pulang secepat mungkin.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("尽快:jǐnkuài", "回来。:huílái.", "请:Qǐng"),
        correctAnswer = "请,尽快,回来。",
        audioToSpeak = "请尽快回来。"
    ),
    Exercise(
        id = "u110_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这件衣服刚好。",
        targetPinyin = "Zhè jiàn yīfu gānghǎo.",
        targetTranslation = "Baju ini ukurannya pas sekali.",
        sentenceWithBlank = "____ 件 衣服 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "刚好。:gānghǎo.", "件:jiàn", "衣服:yīfu"),
        correctAnswer = "这,刚好。",
        audioToSpeak = "这件衣服刚好。"
    ),
    Exercise(
        id = "u110_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请尽快回来。",
        targetPinyin = "Qǐng jǐnkuài huílái.",
        targetTranslation = "Tolong pulang secepat mungkin.",
        sentenceWithBlank = "____ 尽快 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "回来。:huílái.", "尽快:jǐnkuài", "刚好。:gānghǎo."),
        correctAnswer = "请,回来。",
        audioToSpeak = "请尽快回来。"
    ),
    Exercise(
        id = "u110_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刚好",
        targetPinyin = "gānghǎo",
        targetTranslation = "Kebetulan / pas sekali",
        correctAnswer = "Kebetulan / pas sekali",
        audioToSpeak = "刚好",
        pictureOptions = listOf(
            PictureOption("u110_s7_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u110_s7_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u110_s7_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u110_s7_p1_opt1_1", "Kebetulan / pas sekali", "", R.drawable.art_edu_classroom, true)
        )
    ),

    Exercise(
        id = "u110_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "尽快",
        targetPinyin = "jǐnkuài",
        targetTranslation = "Secepat mungkin",
        correctAnswer = "Secepat mungkin",
        audioToSpeak = "尽快",
        pictureOptions = listOf(
            PictureOption("u110_s7_p1_opt2_1", "Secepat mungkin", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u110_s7_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u110_s7_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u110_s7_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u110_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u110_s7_p1_m3_1", "刚好", "gānghǎo", "Kebetulan / pas sekali"),
            MatchPairItem("u110_s7_p1_m3_2", "尽快", "jǐnkuài", "Secepat mungkin")
        )
    ),

    Exercise(
        id = "u110_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kebetulan / pas sekali",
        sentenceWithBlank = "刚好 (________)",
        targetHanzi = "刚好",
        targetPinyin = "gānghǎo",
        correctAnswer = "ganghao",
        keyboardKeys = listOf("g", "a", "n", "h", "o", "e", "i", "u", "s", "t", "l", "m"),
        audioToSpeak = "刚好"
    ),

    Exercise(
        id = "u110_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Secepat mungkin",
        sentenceWithBlank = "尽快 (________)",
        targetHanzi = "尽快",
        targetPinyin = "jǐnkuài",
        correctAnswer = "jinkuai",
        keyboardKeys = listOf("j", "i", "n", "k", "u", "a", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "尽快"
    ),

    Exercise(
        id = "u110_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 件 衣服 刚好。",
        targetPinyin = "Zhè jiàn yīfu gānghǎo.",
        targetTranslation = "Baju ini ukurannya pas sekali.",
        correctAnswer = "Baju ini ukurannya pas sekali.",
        audioToSpeak = "这件衣服刚好。",
        options = listOf(
            "Baju ini ukurannya pas sekali.",
            "Semua orang duduk mengelilingi meja makan malam.",
            "Semoga kamu beruntung!",
            "Kebiasaan ini sangat baik."
        )
    ),

    Exercise(
        id = "u110_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 尽快 回来。",
        targetPinyin = "Qǐng jǐnkuài huílái.",
        targetTranslation = "Tolong pulang secepat mungkin.",
        correctAnswer = "Tolong pulang secepat mungkin.",
        illustrationRes = 0,
        audioToSpeak = "请尽快回来。",
        options = listOf(
            "Tolong pulang secepat mungkin.",
            "Waktu berlalu sangat cepat bagaikan air mengalir.",
            "Baju ini ukurannya pas sekali.",
            "Kebetulan aku ingin pergi membeli buah."
        )
    ),

    Exercise(
        id = "u110_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Baju ini ukurannya pas sekali.",
        targetHanzi = "这 件 衣服 刚好。",
        targetPinyin = "Zhè jiàn yīfu gānghǎo.",
        wordChips = listOf("刚好。:gānghǎo.", "这:Zhè", "件:jiàn", "衣服:yīfu"),
        correctAnswer = "这,件,衣服,刚好。",
        illustrationRes = 0,
        audioToSpeak = "这件衣服刚好。"
    ),

    Exercise(
        id = "u110_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong pulang secepat mungkin.",
        targetHanzi = "请 尽快 回来。",
        targetPinyin = "Qǐng jǐnkuài huílái.",
        wordChips = listOf("尽快:jǐnkuài", "回来。:huílái.", "请:Qǐng"),
        correctAnswer = "请,尽快,回来。",
        audioToSpeak = "请尽快回来。"
    )
)

val bab110Stage7Part2Exercises = listOf(
    Exercise(
        id = "u110_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "尽快",
        targetPinyin = "jǐnkuài",
        targetTranslation = "Secepat mungkin",
        correctAnswer = "Secepat mungkin",
        audioToSpeak = "尽快",
        pictureOptions = listOf(
            PictureOption("u110_s7_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u110_s7_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u110_s7_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u110_s7_p2_opt1_1", "Secepat mungkin", "", R.drawable.art_gram_speedometer, true)
        )
    ),

    Exercise(
        id = "u110_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刚好",
        targetPinyin = "gānghǎo",
        targetTranslation = "Kebetulan / pas sekali",
        correctAnswer = "Kebetulan / pas sekali",
        audioToSpeak = "刚好",
        pictureOptions = listOf(
            PictureOption("u110_s7_p2_q2_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u110_s7_p2_q2_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u110_s7_p2_q2_pc1_opt4", "Kebetulan / pas sekali", "", R.drawable.art_edu_classroom, true),
            PictureOption("u110_s7_p2_q2_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u110_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u110_s7_p2_m2_1", "刚好", "gānghǎo", "Kebetulan / pas sekali"),
            MatchPairItem("u110_s7_p2_m2_2", "尽快", "jǐnkuài", "Secepat mungkin")
        )
    ),

    Exercise(
        id = "u110_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Secepat mungkin",
        sentenceWithBlank = "尽快 (________)",
        targetHanzi = "尽快",
        targetPinyin = "jǐnkuài",
        correctAnswer = "jinkuai",
        keyboardKeys = listOf("j", "i", "n", "k", "u", "a", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "尽快"
    ),

    Exercise(
        id = "u110_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 刚好 想 去 买 水果。",
        targetPinyin = "Wǒ gānghǎo xiǎng qù mǎi shuǐguǒ.",
        targetTranslation = "Kebetulan aku ingin pergi membeli buah.",
        correctAnswer = "Kebetulan aku ingin pergi membeli buah.",
        audioToSpeak = "我刚好想去买水果。",
        options = listOf(
            "Kebetulan aku ingin pergi membeli buah.",
            "Semoga kamu beruntung!",
            "Kebiasaan ini sangat baik.",
            "Berlari setiap hari bermanfaat bagi kesehatan tubuh."
        )
    ),

    Exercise(
        id = "u110_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请你 尽快 把 作业 写完。",
        targetPinyin = "Qǐngnǐ jǐnkuài bǎ zuòyè xiěwán.",
        targetTranslation = "Tolong selesaikan PR-mu secepat mungkin.",
        correctAnswer = "Tolong selesaikan PR-mu secepat mungkin.",
        illustrationRes = 0,
        audioToSpeak = "请你尽快把作业写完。",
        options = listOf(
            "Tolong selesaikan PR-mu secepat mungkin.",
            "Baju ini ukurannya pas sekali.",
            "Tolong pulang secepat mungkin.",
            "Kebetulan aku ingin pergi membeli buah."
        )
    ),

    Exercise(
        id = "u110_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kebetulan aku ingin pergi membeli buah.",
        targetHanzi = "我 刚好 想 去 买 水果。",
        targetPinyin = "Wǒ gānghǎo xiǎng qù mǎi shuǐguǒ.",
        wordChips = listOf("我:Wǒ", "想:xiǎng", "去:qù", "买:mǎi", "水果。:shuǐguǒ.", "刚好:gānghǎo"),
        correctAnswer = "我,刚好,想,去,买,水果。",
        illustrationRes = 0,
        audioToSpeak = "我刚好想去买水果。"
    ),

    Exercise(
        id = "u110_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong selesaikan PR-mu secepat mungkin.",
        targetHanzi = "请你 尽快 把 作业 写完。",
        targetPinyin = "Qǐngnǐ jǐnkuài bǎ zuòyè xiěwán.",
        wordChips = listOf("尽快:jǐnkuài", "写完。:xiěwán.", "把:bǎ", "请你:Qǐngnǐ", "作业:zuòyè"),
        correctAnswer = "请你,尽快,把,作业,写完。",
        audioToSpeak = "请你尽快把作业写完。"
    )
)
