package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab96Stage2Part1Exercises = listOf(
    Exercise(
        id = "u96_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里禁止停车。",
        targetPinyin = "Zhèlǐ jìnzhǐ tíngchē.",
        targetTranslation = "Di sini dilarang parkir.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("停车。:tíngchē.", "这里:Zhèlǐ", "禁止:jìnzhǐ"),
        correctAnswer = "这里,禁止,停车。",
        audioToSpeak = "这里禁止停车。"
    ),
    Exercise(
        id = "u96_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "交警在路边。",
        targetPinyin = "Jiāojǐng zài lùbiān.",
        targetTranslation = "Polisi lalu lintas ada di pinggir jalan.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("交警:Jiāojǐng", "在:zài", "路边。:lùbiān."),
        correctAnswer = "交警,在,路边。",
        audioToSpeak = "交警在路边。"
    ),
    Exercise(
        id = "u96_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里禁止停车。",
        targetPinyin = "Zhèlǐ jìnzhǐ tíngchē.",
        targetTranslation = "Di sini dilarang parkir.",
        sentenceWithBlank = "____ 禁止 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "停车。:tíngchē.", "禁止:jìnzhǐ", "交警:Jiāojǐng"),
        correctAnswer = "这里,停车。",
        audioToSpeak = "这里禁止停车。"
    ),
    Exercise(
        id = "u96_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "交警在路边。",
        targetPinyin = "Jiāojǐng zài lùbiān.",
        targetTranslation = "Polisi lalu lintas ada di pinggir jalan.",
        sentenceWithBlank = "____ 在 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("交警:Jiāojǐng", "路边。:lùbiān.", "在:zài", "停车。:tíngchē."),
        correctAnswer = "交警,路边。",
        audioToSpeak = "交警在路边。"
    ),
    Exercise(
        id = "u96_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "禁止",
        targetPinyin = "jìnzhǐ",
        targetTranslation = "Melarang",
        correctAnswer = "Melarang",
        audioToSpeak = "禁止",
        pictureOptions = listOf(
            PictureOption("u96_s2_p1_opt1_1", "Melarang", "", R.drawable.art_mod_wrong, true),
            PictureOption("u96_s2_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u96_s2_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u96_s2_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u96_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "允许",
        targetPinyin = "yǔnxǔ",
        targetTranslation = "Mengizinkan",
        correctAnswer = "Mengizinkan",
        audioToSpeak = "允许",
        pictureOptions = listOf(
            PictureOption("u96_s2_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u96_s2_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u96_s2_p1_opt2_1", "Mengizinkan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u96_s2_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u96_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "交警",
        targetPinyin = "jiāojǐng",
        targetTranslation = "Polisi lalu lintas",
        correctAnswer = "Polisi lalu lintas",
        audioToSpeak = "交警",
        pictureOptions = listOf(
            PictureOption("u96_s2_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u96_s2_p1_q3_pc1_opt4", "Polisi lalu lintas", "", R.drawable.art_mod_wrong, true),
            PictureOption("u96_s2_p1_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u96_s2_p1_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u96_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u96_s2_p1_m3_1", "禁止", "jìnzhǐ", "Melarang"),
            MatchPairItem("u96_s2_p1_m3_2", "允许", "yǔnxǔ", "Mengizinkan"),
            MatchPairItem("u96_s2_p1_m3_3", "交警", "jiāojǐng", "Polisi lalu lintas")
        )
    ),

    Exercise(
        id = "u96_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Melarang",
        sentenceWithBlank = "禁止 (________)",
        targetHanzi = "禁止",
        targetPinyin = "jìnzhǐ",
        correctAnswer = "jinzhi",
        keyboardKeys = listOf("j", "i", "n", "z", "h", "a", "e", "o", "u", "g", "s", "t"),
        audioToSpeak = "禁止"
    ),

    Exercise(
        id = "u96_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengizinkan",
        sentenceWithBlank = "允许 (________)",
        targetHanzi = "允许",
        targetPinyin = "yǔnxǔ",
        correctAnswer = "yunxu",
        keyboardKeys = listOf("y", "u", "n", "x", "a", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "允许"
    ),

    Exercise(
        id = "u96_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 禁止 停车。",
        targetPinyin = "Zhèlǐ jìnzhǐ tíngchē.",
        targetTranslation = "Di sini dilarang parkir.",
        correctAnswer = "Di sini dilarang parkir.",
        audioToSpeak = "这里禁止停车。",
        options = listOf(
            "Di sini dilarang parkir.",
            "Ibu tidak mengizinkanku pulang larut.",
            "Polisi lalu lintas setiap hari membantu orang menyeberang jalan.",
            "Yang kamu katakan benar."
        )
    ),

    Exercise(
        id = "u96_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "交警 在 路边。",
        targetPinyin = "Jiāojǐng zài lùbiān.",
        targetTranslation = "Polisi lalu lintas ada di pinggir jalan.",
        correctAnswer = "Polisi lalu lintas ada di pinggir jalan.",
        illustrationRes = 0,
        audioToSpeak = "交警在路边。",
        options = listOf(
            "Polisi lalu lintas ada di pinggir jalan.",
            "Semuanya sangat normal.",
            "Silakan semuanya duduk sesuai urutan.",
            "Jawaban ini sangat tepat, tidak ada masalah."
        )
    ),

    Exercise(
        id = "u96_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di sini dilarang parkir.",
        targetHanzi = "这里 禁止 停车。",
        targetPinyin = "Zhèlǐ jìnzhǐ tíngchē.",
        wordChips = listOf("停车。:tíngchē.", "这里:Zhèlǐ", "禁止:jìnzhǐ"),
        correctAnswer = "这里,禁止,停车。",
        illustrationRes = 0,
        audioToSpeak = "这里禁止停车。"
    ),

    Exercise(
        id = "u96_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Polisi lalu lintas ada di pinggir jalan.",
        targetHanzi = "交警 在 路边。",
        targetPinyin = "Jiāojǐng zài lùbiān.",
        wordChips = listOf("交警:Jiāojǐng", "在:zài", "路边。:lùbiān."),
        correctAnswer = "交警,在,路边。",
        audioToSpeak = "交警在路边。"
    )
)

val bab96Stage2Part2Exercises = listOf(
    Exercise(
        id = "u96_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "允许",
        targetPinyin = "yǔnxǔ",
        targetTranslation = "Mengizinkan",
        correctAnswer = "Mengizinkan",
        audioToSpeak = "允许",
        pictureOptions = listOf(
            PictureOption("u96_s2_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u96_s2_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u96_s2_p2_opt1_1", "Mengizinkan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u96_s2_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u96_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "交警",
        targetPinyin = "jiāojǐng",
        targetTranslation = "Polisi lalu lintas",
        correctAnswer = "Polisi lalu lintas",
        audioToSpeak = "交警",
        pictureOptions = listOf(
            PictureOption("u96_s2_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u96_s2_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u96_s2_p2_opt2_1", "Polisi lalu lintas", "", R.drawable.art_mod_wrong, true),
            PictureOption("u96_s2_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u96_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "禁止",
        targetPinyin = "jìnzhǐ",
        targetTranslation = "Melarang",
        correctAnswer = "Melarang",
        audioToSpeak = "禁止",
        pictureOptions = listOf(
            PictureOption("u96_s2_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u96_s2_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u96_s2_p2_q3_pc1_opt3", "Melarang", "", R.drawable.art_mod_wrong, true),
            PictureOption("u96_s2_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u96_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u96_s2_p2_m3_1", "禁止", "jìnzhǐ", "Melarang"),
            MatchPairItem("u96_s2_p2_m3_2", "允许", "yǔnxǔ", "Mengizinkan"),
            MatchPairItem("u96_s2_p2_m3_3", "交警", "jiāojǐng", "Polisi lalu lintas")
        )
    ),

    Exercise(
        id = "u96_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengizinkan",
        sentenceWithBlank = "允许 (________)",
        targetHanzi = "允许",
        targetPinyin = "yǔnxǔ",
        correctAnswer = "yunxu",
        keyboardKeys = listOf("y", "u", "n", "x", "a", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "允许"
    ),

    Exercise(
        id = "u96_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Polisi lalu lintas",
        sentenceWithBlank = "交警 (________)",
        targetHanzi = "交警",
        targetPinyin = "jiāojǐng",
        correctAnswer = "jiaojing",
        keyboardKeys = listOf("j", "i", "a", "o", "n", "g", "e", "u", "h", "s", "t", "l"),
        audioToSpeak = "交警"
    ),

    Exercise(
        id = "u96_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 不 允许 我 晚归。",
        targetPinyin = "Māma bù yǔnxǔ wǒ wǎnguī.",
        targetTranslation = "Ibu tidak mengizinkanku pulang larut.",
        correctAnswer = "Ibu tidak mengizinkanku pulang larut.",
        audioToSpeak = "妈妈不允许我晚归。",
        options = listOf(
            "Ibu tidak mengizinkanku pulang larut.",
            "Polisi lalu lintas setiap hari membantu orang menyeberang jalan.",
            "Yang kamu katakan benar.",
            "Semuanya sangat normal."
        )
    ),

    Exercise(
        id = "u96_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "交警 每天 帮助 大家 过马路。",
        targetPinyin = "Jiāojǐng měitiān bāngzhù dàjiā guòmǎlù.",
        targetTranslation = "Polisi lalu lintas setiap hari membantu orang menyeberang jalan.",
        correctAnswer = "Polisi lalu lintas setiap hari membantu orang menyeberang jalan.",
        illustrationRes = 0,
        audioToSpeak = "交警每天帮助大家过马路。",
        options = listOf(
            "Polisi lalu lintas setiap hari membantu orang menyeberang jalan.",
            "Silakan semuanya duduk sesuai urutan.",
            "Jawaban ini sangat tepat, tidak ada masalah.",
            "Kamu datang tepat sekali!"
        )
    ),

    Exercise(
        id = "u96_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu tidak mengizinkanku pulang larut.",
        targetHanzi = "妈妈 不 允许 我 晚归。",
        targetPinyin = "Māma bù yǔnxǔ wǒ wǎnguī.",
        wordChips = listOf("晚归。:wǎnguī.", "我:wǒ", "不:bù", "允许:yǔnxǔ", "妈妈:Māma"),
        correctAnswer = "妈妈,不,允许,我,晚归。",
        illustrationRes = 0,
        audioToSpeak = "妈妈不允许我晚归。"
    ),

    Exercise(
        id = "u96_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Polisi lalu lintas setiap hari membantu orang menyeberang jalan.",
        targetHanzi = "交警 每天 帮助 大家 过马路。",
        targetPinyin = "Jiāojǐng měitiān bāngzhù dàjiā guòmǎlù.",
        wordChips = listOf("大家:dàjiā", "过马路。:guòmǎlù.", "帮助:bāngzhù", "每天:měitiān", "交警:Jiāojǐng"),
        correctAnswer = "交警,每天,帮助,大家,过马路。",
        audioToSpeak = "交警每天帮助大家过马路。"
    )
)
