package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab183Stage3Part1Exercises = listOf(
    Exercise(
        id = "u183_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们现在就行动。",
        targetPinyin = "Wǒmen xiànzài jiù xíngdòng.",
        targetTranslation = "Kita bertindak sekarang juga.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("就:jiù", "我们:Wǒmen", "现在:xiànzài", "行动。:xíngdòng."),
        correctAnswer = "我们,现在,就,行动。",
        audioToSpeak = "我们现在就行动。"
    ),
    Exercise(
        id = "u183_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大家一起动手做饭。",
        targetPinyin = "Dàjiā yìqǐ dòngshǒu zuòfàn.",
        targetTranslation = "Semua orang bersama-sama mulai memasak.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("动手:dòngshǒu", "大家:Dàjiā", "做饭。:zuòfàn.", "一起:yìqǐ"),
        correctAnswer = "大家,一起,动手,做饭。",
        audioToSpeak = "大家一起动手做饭。"
    ),
    Exercise(
        id = "u183_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们现在就行动。",
        targetPinyin = "Wǒmen xiànzài jiù xíngdòng.",
        targetTranslation = "Kita bertindak sekarang juga.",
        sentenceWithBlank = "____ 现在 就 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "行动。:xíngdòng.", "就:jiù", "现在:xiànzài"),
        correctAnswer = "我们,行动。",
        audioToSpeak = "我们现在就行动。"
    ),
    Exercise(
        id = "u183_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大家一起动手做饭。",
        targetPinyin = "Dàjiā yìqǐ dòngshǒu zuòfàn.",
        targetTranslation = "Semua orang bersama-sama mulai memasak.",
        sentenceWithBlank = "____ 一起 动手 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大家:Dàjiā", "做饭。:zuòfàn.", "动手:dòngshǒu", "一起:yìqǐ"),
        correctAnswer = "大家,做饭。",
        audioToSpeak = "大家一起动手做饭。"
    ),
    Exercise(
        id = "u183_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "行动",
        targetPinyin = "xíngdòng",
        targetTranslation = "bertindak; tindakan",
        correctAnswer = "bertindak; tindakan",
        audioToSpeak = "行动",
        pictureOptions = listOf(
            PictureOption("u183_s3_p1_opt1_1", "bertindak; tindakan", "", R.drawable.art_trans_go, true),
            PictureOption("u183_s3_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u183_s3_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u183_s3_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u183_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动手",
        targetPinyin = "dòngshǒu",
        targetTranslation = "mulai mengerjakan, bertindak",
        correctAnswer = "mulai mengerjakan, bertindak",
        audioToSpeak = "动手",
        pictureOptions = listOf(
            PictureOption("u183_s3_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u183_s3_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u183_s3_p1_opt2_1", "mulai mengerjakan, bertindak", "", R.drawable.art_nature_bird, true),
            PictureOption("u183_s3_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u183_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "连续",
        targetPinyin = "liánxù",
        targetTranslation = "berturut-turut",
        correctAnswer = "berturut-turut",
        audioToSpeak = "连续",
        pictureOptions = listOf(
            PictureOption("u183_s3_p1_q3_pc1_opt3", "berturut-turut", "", R.drawable.art_digi_internet, true),
            PictureOption("u183_s3_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u183_s3_p1_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u183_s3_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u183_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u183_s3_p1_m3_1", "行动", "xíngdòng", "bertindak; tindakan"),
            MatchPairItem("u183_s3_p1_m3_2", "动手", "dòngshǒu", "mulai mengerjakan, bertindak"),
            MatchPairItem("u183_s3_p1_m3_3", "连续", "liánxù", "berturut-turut")
        )
    ),

    Exercise(
        id = "u183_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertindak; tindakan",
        sentenceWithBlank = "行动 (________)",
        targetHanzi = "行动",
        targetPinyin = "xíngdòng",
        correctAnswer = "xingdong",
        keyboardKeys = listOf("x", "i", "n", "g", "d", "o", "a", "e", "u", "h", "s", "t"),
        audioToSpeak = "行动"
    ),

    Exercise(
        id = "u183_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mulai mengerjakan, bertindak",
        sentenceWithBlank = "动手 (________)",
        targetHanzi = "动手",
        targetPinyin = "dòngshǒu",
        correctAnswer = "dongshou",
        keyboardKeys = listOf("d", "o", "n", "g", "s", "h", "u", "a", "e", "i", "t", "l"),
        audioToSpeak = "动手"
    ),

    Exercise(
        id = "u183_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 现在 就 行动。",
        targetPinyin = "Wǒmen xiànzài jiù xíngdòng.",
        targetTranslation = "Kita bertindak sekarang juga.",
        correctAnswer = "Kita bertindak sekarang juga.",
        audioToSpeak = "我们现在就行动。",
        options = listOf(
            "Kita bertindak sekarang juga.",
            "Urusan ini sudah selesai ditangani.",
            "Semua orang bersama-sama mulai memasak.",
            "Ia bekerja terus-menerus selama lima jam."
        )
    ),

    Exercise(
        id = "u183_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 一起 动手 做饭。",
        targetPinyin = "Dàjiā yìqǐ dòngshǒu zuòfàn.",
        targetTranslation = "Semua orang bersama-sama mulai memasak.",
        correctAnswer = "Semua orang bersama-sama mulai memasak.",
        illustrationRes = 0,
        audioToSpeak = "大家一起动手做饭。",
        options = listOf(
            "Semua orang bersama-sama mulai memasak.",
            "Guru membagi tugas.",
            "Rencana sedang berjalan maju dengan lancar.",
            "Semua orang bersama-sama mendorong proyek ini."
        )
    ),

    Exercise(
        id = "u183_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita bertindak sekarang juga.",
        targetHanzi = "我们 现在 就 行动。",
        targetPinyin = "Wǒmen xiànzài jiù xíngdòng.",
        wordChips = listOf("就:jiù", "我们:Wǒmen", "现在:xiànzài", "行动。:xíngdòng."),
        correctAnswer = "我们,现在,就,行动。",
        illustrationRes = 0,
        audioToSpeak = "我们现在就行动。"
    ),

    Exercise(
        id = "u183_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang bersama-sama mulai memasak.",
        targetHanzi = "大家 一起 动手 做饭。",
        targetPinyin = "Dàjiā yìqǐ dòngshǒu zuòfàn.",
        wordChips = listOf("动手:dòngshǒu", "大家:Dàjiā", "做饭。:zuòfàn.", "一起:yìqǐ"),
        correctAnswer = "大家,一起,动手,做饭。",
        audioToSpeak = "大家一起动手做饭。"
    )
)

val bab183Stage3Part2Exercises = listOf(
    Exercise(
        id = "u183_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动手",
        targetPinyin = "dòngshǒu",
        targetTranslation = "mulai mengerjakan, bertindak",
        correctAnswer = "mulai mengerjakan, bertindak",
        audioToSpeak = "动手",
        pictureOptions = listOf(
            PictureOption("u183_s3_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u183_s3_p2_opt1_1", "mulai mengerjakan, bertindak", "", R.drawable.art_nature_bird, true),
            PictureOption("u183_s3_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u183_s3_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u183_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "连续",
        targetPinyin = "liánxù",
        targetTranslation = "berturut-turut",
        correctAnswer = "berturut-turut",
        audioToSpeak = "连续",
        pictureOptions = listOf(
            PictureOption("u183_s3_p2_opt2_1", "berturut-turut", "", R.drawable.art_digi_internet, true),
            PictureOption("u183_s3_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u183_s3_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u183_s3_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u183_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "行动",
        targetPinyin = "xíngdòng",
        targetTranslation = "bertindak; tindakan",
        correctAnswer = "bertindak; tindakan",
        audioToSpeak = "行动",
        pictureOptions = listOf(
            PictureOption("u183_s3_p2_q3_pc1_opt3", "bertindak; tindakan", "", R.drawable.art_trans_go, true),
            PictureOption("u183_s3_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u183_s3_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u183_s3_p2_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u183_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u183_s3_p2_m3_1", "行动", "xíngdòng", "bertindak; tindakan"),
            MatchPairItem("u183_s3_p2_m3_2", "动手", "dòngshǒu", "mulai mengerjakan, bertindak"),
            MatchPairItem("u183_s3_p2_m3_3", "连续", "liánxù", "berturut-turut")
        )
    ),

    Exercise(
        id = "u183_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mulai mengerjakan, bertindak",
        sentenceWithBlank = "动手 (________)",
        targetHanzi = "动手",
        targetPinyin = "dòngshǒu",
        correctAnswer = "dongshou",
        keyboardKeys = listOf("d", "o", "n", "g", "s", "h", "u", "a", "e", "i", "t", "l"),
        audioToSpeak = "动手"
    ),

    Exercise(
        id = "u183_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berturut-turut",
        sentenceWithBlank = "连续 (________)",
        targetHanzi = "连续",
        targetPinyin = "liánxù",
        correctAnswer = "lianxu",
        keyboardKeys = listOf("l", "i", "a", "n", "x", "u", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "连续"
    ),

    Exercise(
        id = "u183_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 连续 工作 了 五 小时。",
        targetPinyin = "Tā liánxù gōngzuò le wǔ xiǎoshí.",
        targetTranslation = "Ia bekerja terus-menerus selama lima jam.",
        correctAnswer = "Ia bekerja terus-menerus selama lima jam.",
        audioToSpeak = "他连续工作了五小时。",
        options = listOf(
            "Ia bekerja terus-menerus selama lima jam.",
            "Kita bertindak sekarang juga.",
            "Semua orang bersama-sama mulai memasak.",
            "Beberapa hari ini hujan berturut-turut sangat dingin."
        )
    ),

    Exercise(
        id = "u183_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 几 天 连续 下雨 很冷。",
        targetPinyin = "Zhè jǐ tiān liánxù xiàyǔ hěnlěng.",
        targetTranslation = "Beberapa hari ini hujan berturut-turut sangat dingin.",
        correctAnswer = "Beberapa hari ini hujan berturut-turut sangat dingin.",
        illustrationRes = 0,
        audioToSpeak = "这几天连续下雨很冷。",
        options = listOf(
            "Beberapa hari ini hujan berturut-turut sangat dingin.",
            "Rencana sedang berjalan maju dengan lancar.",
            "Semua orang bersama-sama mendorong proyek ini.",
            "Kita harus membagi waktu belajar secara wajar."
        )
    ),

    Exercise(
        id = "u183_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia bekerja terus-menerus selama lima jam.",
        targetHanzi = "他 连续 工作 了 五 小时。",
        targetPinyin = "Tā liánxù gōngzuò le wǔ xiǎoshí.",
        wordChips = listOf("小时。:xiǎoshí.", "连续:liánxù", "五:wǔ", "工作:gōngzuò", "他:Tā", "了:le"),
        correctAnswer = "他,连续,工作,了,五,小时。",
        illustrationRes = 0,
        audioToSpeak = "他连续工作了五小时。"
    ),

    Exercise(
        id = "u183_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Beberapa hari ini hujan berturut-turut sangat dingin.",
        targetHanzi = "这 几 天 连续 下雨 很冷。",
        targetPinyin = "Zhè jǐ tiān liánxù xiàyǔ hěnlěng.",
        wordChips = listOf("几:jǐ", "这:Zhè", "天:tiān", "很冷。:hěnlěng.", "下雨:xiàyǔ", "连续:liánxù"),
        correctAnswer = "这,几,天,连续,下雨,很冷。",
        audioToSpeak = "这几天连续下雨很冷。"
    )
)
