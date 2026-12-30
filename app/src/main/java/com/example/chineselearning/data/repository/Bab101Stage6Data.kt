package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab101Stage6Part1Exercises = listOf(
    Exercise(
        id = "u101_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他竟然忘了！",
        targetPinyin = "Tā jìngrán wàng le!",
        targetTranslation = "Dia ternyata lupa!",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("竟然:jìngrán", "了！:le!", "他:Tā", "忘:wàng"),
        correctAnswer = "他,竟然,忘,了！",
        audioToSpeak = "他竟然忘了！"
    ),
    Exercise(
        id = "u101_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这件事明天再说吧。",
        targetPinyin = "Zhèjiànshì míngtiān zàishuō ba.",
        targetTranslation = "Urusan ini dibahas besok saja.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("再说:zàishuō", "吧。:ba.", "这件事:Zhèjiànshì", "明天:míngtiān"),
        correctAnswer = "这件事,明天,再说,吧。",
        audioToSpeak = "这件事明天再说吧。"
    ),
    Exercise(
        id = "u101_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他竟然忘了！",
        targetPinyin = "Tā jìngrán wàng le!",
        targetTranslation = "Dia ternyata lupa!",
        sentenceWithBlank = "____ 竟然 忘 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "了！:le!", "竟然:jìngrán", "忘:wàng"),
        correctAnswer = "他,了！",
        audioToSpeak = "他竟然忘了！"
    ),
    Exercise(
        id = "u101_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这件事明天再说吧。",
        targetPinyin = "Zhèjiànshì míngtiān zàishuō ba.",
        targetTranslation = "Urusan ini dibahas besok saja.",
        sentenceWithBlank = "____ 明天 再说 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这件事:Zhèjiànshì", "吧。:ba.", "再说:zàishuō", "明天:míngtiān"),
        correctAnswer = "这件事,吧。",
        audioToSpeak = "这件事明天再说吧。"
    ),
    Exercise(
        id = "u101_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "既然",
        targetPinyin = "jìrán",
        targetTranslation = "Karena sudah / mengingat",
        correctAnswer = "Karena sudah / mengingat",
        audioToSpeak = "既然",
        pictureOptions = listOf(
            PictureOption("u101_s6_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u101_s6_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u101_s6_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u101_s6_p1_opt1_1", "Karena sudah / mengingat", "", R.drawable.art_expr_oh_my, true)
        )
    ),

    Exercise(
        id = "u101_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "竟然",
        targetPinyin = "jìngrán",
        targetTranslation = "Ternyata / tak terduga",
        correctAnswer = "Ternyata / tak terduga",
        audioToSpeak = "竟然",
        pictureOptions = listOf(
            PictureOption("u101_s6_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u101_s6_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u101_s6_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u101_s6_p1_opt2_1", "Ternyata / tak terduga", "", R.drawable.art_emotion_surprise, true)
        )
    ),

    Exercise(
        id = "u101_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "再说",
        targetPinyin = "zàishuō",
        targetTranslation = "Lagi pula / bahas nanti",
        correctAnswer = "Lagi pula / bahas nanti",
        audioToSpeak = "再说",
        pictureOptions = listOf(
            PictureOption("u101_s6_p1_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u101_s6_p1_q3_pc1_opt1", "Lagi pula / bahas nanti", "", R.drawable.art_body_mouth, true),
            PictureOption("u101_s6_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u101_s6_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u101_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u101_s6_p1_m3_1", "既然", "jìrán", "Karena sudah / mengingat"),
            MatchPairItem("u101_s6_p1_m3_2", "竟然", "jìngrán", "Ternyata / tak terduga"),
            MatchPairItem("u101_s6_p1_m3_3", "再说", "zàishuō", "Lagi pula / bahas nanti")
        )
    ),

    Exercise(
        id = "u101_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Karena sudah / mengingat",
        sentenceWithBlank = "既然 (________)",
        targetHanzi = "既然",
        targetPinyin = "jìrán",
        correctAnswer = "jiran",
        keyboardKeys = listOf("j", "i", "r", "a", "n", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "既然"
    ),

    Exercise(
        id = "u101_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ternyata / tak terduga",
        sentenceWithBlank = "竟然 (________)",
        targetHanzi = "竟然",
        targetPinyin = "jìngrán",
        correctAnswer = "jingran",
        keyboardKeys = listOf("j", "i", "n", "g", "r", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "竟然"
    ),

    Exercise(
        id = "u101_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 竟然 忘 了！",
        targetPinyin = "Tā jìngrán wàng le!",
        targetTranslation = "Dia ternyata lupa!",
        correctAnswer = "Dia ternyata lupa!",
        audioToSpeak = "他竟然忘了！",
        options = listOf(
            "Dia ternyata lupa!",
            "Di luar masih saja turun hujan.",
            "Sudah pukul sepuluh, dia masih bekerja.",
            "Kita selamanya adalah teman baik."
        )
    ),

    Exercise(
        id = "u101_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这件事 明天 再说 吧。",
        targetPinyin = "Zhèjiànshì míngtiān zàishuō ba.",
        targetTranslation = "Urusan ini dibahas besok saja.",
        correctAnswer = "Urusan ini dibahas besok saja.",
        illustrationRes = 0,
        audioToSpeak = "这件事明天再说吧。",
        options = listOf(
            "Urusan ini dibahas besok saja.",
            "Dia ternyata lupa!",
            "Karena hujan, kita tidak usah pergi.",
            "Semudah ini, kamu ternyata salah mengerjakan."
        )
    ),

    Exercise(
        id = "u101_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia ternyata lupa!",
        targetHanzi = "他 竟然 忘 了！",
        targetPinyin = "Tā jìngrán wàng le!",
        wordChips = listOf("竟然:jìngrán", "了！:le!", "他:Tā", "忘:wàng"),
        correctAnswer = "他,竟然,忘,了！",
        illustrationRes = 0,
        audioToSpeak = "他竟然忘了！"
    ),

    Exercise(
        id = "u101_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Urusan ini dibahas besok saja.",
        targetHanzi = "这件事 明天 再说 吧。",
        targetPinyin = "Zhèjiànshì míngtiān zàishuō ba.",
        wordChips = listOf("再说:zàishuō", "吧。:ba.", "这件事:Zhèjiànshì", "明天:míngtiān"),
        correctAnswer = "这件事,明天,再说,吧。",
        audioToSpeak = "这件事明天再说吧。"
    )
)

val bab101Stage6Part2Exercises = listOf(
    Exercise(
        id = "u101_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "竟然",
        targetPinyin = "jìngrán",
        targetTranslation = "Ternyata / tak terduga",
        correctAnswer = "Ternyata / tak terduga",
        audioToSpeak = "竟然",
        pictureOptions = listOf(
            PictureOption("u101_s6_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u101_s6_p2_opt1_1", "Ternyata / tak terduga", "", R.drawable.art_emotion_surprise, true),
            PictureOption("u101_s6_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u101_s6_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u101_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "再说",
        targetPinyin = "zàishuō",
        targetTranslation = "Lagi pula / bahas nanti",
        correctAnswer = "Lagi pula / bahas nanti",
        audioToSpeak = "再说",
        pictureOptions = listOf(
            PictureOption("u101_s6_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u101_s6_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u101_s6_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u101_s6_p2_opt2_1", "Lagi pula / bahas nanti", "", R.drawable.art_body_mouth, true)
        )
    ),

    Exercise(
        id = "u101_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "既然",
        targetPinyin = "jìrán",
        targetTranslation = "Karena sudah / mengingat",
        correctAnswer = "Karena sudah / mengingat",
        audioToSpeak = "既然",
        pictureOptions = listOf(
            PictureOption("u101_s6_p2_q3_pc1_opt3", "Karena sudah / mengingat", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u101_s6_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u101_s6_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u101_s6_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u101_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u101_s6_p2_m3_1", "既然", "jìrán", "Karena sudah / mengingat"),
            MatchPairItem("u101_s6_p2_m3_2", "竟然", "jìngrán", "Ternyata / tak terduga"),
            MatchPairItem("u101_s6_p2_m3_3", "再说", "zàishuō", "Lagi pula / bahas nanti")
        )
    ),

    Exercise(
        id = "u101_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ternyata / tak terduga",
        sentenceWithBlank = "竟然 (________)",
        targetHanzi = "竟然",
        targetPinyin = "jìngrán",
        correctAnswer = "jingran",
        keyboardKeys = listOf("j", "i", "n", "g", "r", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "竟然"
    ),

    Exercise(
        id = "u101_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Lagi pula / bahas nanti",
        sentenceWithBlank = "再说 (________)",
        targetHanzi = "再说",
        targetPinyin = "zàishuō",
        correctAnswer = "zaishuo",
        keyboardKeys = listOf("z", "a", "i", "s", "h", "u", "o", "e", "n", "g", "t", "l"),
        audioToSpeak = "再说"
    ),

    Exercise(
        id = "u101_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "既然 下雨， 我们 就 不 去。",
        targetPinyin = "Jìrán xiàyǔ, wǒmen jiù bú qù.",
        targetTranslation = "Karena hujan, kita tidak usah pergi.",
        correctAnswer = "Karena hujan, kita tidak usah pergi.",
        audioToSpeak = "既然下雨，我们就不去。",
        options = listOf(
            "Karena hujan, kita tidak usah pergi.",
            "Sudah pukul sepuluh, dia masih bekerja.",
            "Kita selamanya adalah teman baik.",
            "Tolong kamu tulis ulang sekali lagi."
        )
    ),

    Exercise(
        id = "u101_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这么 简单， 你 竟然 做 错了。",
        targetPinyin = "Zhème jiǎndān, nǐ jìngrán zuò cuòle.",
        targetTranslation = "Semudah ini, kamu ternyata salah mengerjakan.",
        correctAnswer = "Semudah ini, kamu ternyata salah mengerjakan.",
        illustrationRes = 0,
        audioToSpeak = "这么简单，你竟然做错了。",
        options = listOf(
            "Semudah ini, kamu ternyata salah mengerjakan.",
            "Urusan ini dibahas besok saja.",
            "Karena hujan, kita tidak usah pergi.",
            "Dia berasal dari Beijing."
        )
    ),

    Exercise(
        id = "u101_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Karena hujan, kita tidak usah pergi.",
        targetHanzi = "既然 下雨， 我们 就 不 去。",
        targetPinyin = "Jìrán xiàyǔ, wǒmen jiù bú qù.",
        wordChips = listOf("不:bú", "去。:qù.", "就:jiù", "下雨，:xiàyǔ,", "既然:Jìrán", "我们:wǒmen"),
        correctAnswer = "既然,下雨，,我们,就,不,去。",
        illustrationRes = 0,
        audioToSpeak = "既然下雨，我们就不去。"
    ),

    Exercise(
        id = "u101_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semudah ini, kamu ternyata salah mengerjakan.",
        targetHanzi = "这么 简单， 你 竟然 做 错了。",
        targetPinyin = "Zhème jiǎndān, nǐ jìngrán zuò cuòle.",
        wordChips = listOf("做:zuò", "这么:Zhème", "简单，:jiǎndān,", "错了。:cuòle.", "竟然:jìngrán", "你:nǐ"),
        correctAnswer = "这么,简单，,你,竟然,做,错了。",
        audioToSpeak = "这么简单，你竟然做错了。"
    )
)
