package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab195Stage3Part1Exercises = listOf(
    Exercise(
        id = "u195_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这道数学题我终于解出来了",
        targetPinyin = "Zhè dào shùxué tí wǒ zhōngyú jiě chūlái le",
        targetTranslation = "Soal matematika ini akhirnya berhasil kupecahkan.",
        dialogueSpeakerText = "客服耐心解答了顾客的问题",
        dialogueSpeakerPinyin = "Kèfú nàixīn jiědá le gùkè de wèntí",
        dialogueBlankIsFirst = true,
        wordChips = listOf("数学:shùxué", "终于:zhōngyú", "我:wǒ", "出来:chūlái", "道:dào", "解:jiě", "这:Zhè", "题:tí", "了:le"),
        correctAnswer = "这,道,数学,题,我,终于,解,出来,了",
        audioToSpeak = "这道数学题我终于解出来了"
    ),
    Exercise(
        id = "u195_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "客服耐心解答了顾客的问题",
        targetPinyin = "Kèfú nàixīn jiědá le gùkè de wèntí",
        targetTranslation = "Layanan pelanggan dengan sabar menjawab pertanyaan pembeli.",
        dialogueSpeakerText = "这道数学题我终于解出来了",
        dialogueSpeakerPinyin = "Zhè dào shùxué tí wǒ zhōngyú jiě chūlái le",
        dialogueBlankIsFirst = false,
        wordChips = listOf("客服:Kèfú", "耐心:nàixīn", "顾客:gùkè", "的:de", "了:le", "解答:jiědá", "问题:wèntí"),
        correctAnswer = "客服,耐心,解答,了,顾客,的,问题",
        audioToSpeak = "客服耐心解答了顾客的问题"
    ),
    Exercise(
        id = "u195_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这道数学题我终于解出来了",
        targetPinyin = "Zhè dào shùxué tí wǒ zhōngyú jiě chūlái le",
        targetTranslation = "Soal matematika ini akhirnya berhasil kupecahkan.",
        sentenceWithBlank = "____ 道 数学 题 我 终于 解 出来 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "了:le", "数学:shùxué", "终于:zhōngyú"),
        correctAnswer = "这,了",
        audioToSpeak = "这道数学题我终于解出来了"
    ),
    Exercise(
        id = "u195_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "客服耐心解答了顾客的问题",
        targetPinyin = "Kèfú nàixīn jiědá le gùkè de wèntí",
        targetTranslation = "Layanan pelanggan dengan sabar menjawab pertanyaan pembeli.",
        sentenceWithBlank = "____ 耐心 解答 了 顾客 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("客服:Kèfú", "问题:wèntí", "耐心:nàixīn", "顾客:gùkè"),
        correctAnswer = "客服,问题",
        audioToSpeak = "客服耐心解答了顾客的问题"
    ),
    Exercise(
        id = "u195_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "解",
        targetPinyin = "jiě",
        targetTranslation = "mengurai / memecahkan",
        correctAnswer = "mengurai / memecahkan",
        audioToSpeak = "解",
        pictureOptions = listOf(
            PictureOption("u195_s3_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u195_s3_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u195_s3_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u195_s3_p1_opt1_1", "mengurai / memecahkan", "", R.drawable.art_edu_exam_test, true)
        )
    ),

    Exercise(
        id = "u195_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "解答",
        targetPinyin = "jiědá",
        targetTranslation = "menjawab / menjelaskan",
        correctAnswer = "menjawab / menjelaskan",
        audioToSpeak = "解答",
        pictureOptions = listOf(
            PictureOption("u195_s3_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u195_s3_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u195_s3_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u195_s3_p1_opt2_1", "menjawab / menjelaskan", "", R.drawable.art_edu_exam_test, true)
        )
    ),

    Exercise(
        id = "u195_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "还原",
        targetPinyin = "huányuán",
        targetTranslation = "mengembalikan ke semula",
        correctAnswer = "mengembalikan ke semula",
        audioToSpeak = "还原",
        pictureOptions = listOf(
            PictureOption("u195_s3_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u195_s3_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u195_s3_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u195_s3_p1_q3_pc1_opt2", "mengembalikan ke semula", "", R.drawable.art_pos_front, true)
        )
    ),
    Exercise(
        id = "u195_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u195_s3_p1_m3_1", "解", "jiě", "mengurai / memecahkan"),
            MatchPairItem("u195_s3_p1_m3_2", "解答", "jiědá", "menjawab / menjelaskan"),
            MatchPairItem("u195_s3_p1_m3_3", "还原", "huányuán", "mengembalikan ke semula")
        )
    ),

    Exercise(
        id = "u195_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengurai / memecahkan",
        sentenceWithBlank = "解 (________)",
        targetHanzi = "解",
        targetPinyin = "jiě",
        correctAnswer = "jie",
        keyboardKeys = listOf("j", "i", "e", "a", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "解"
    ),

    Exercise(
        id = "u195_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menjawab / menjelaskan",
        sentenceWithBlank = "解答 (________)",
        targetHanzi = "解答",
        targetPinyin = "jiědá",
        correctAnswer = "jieda",
        keyboardKeys = listOf("j", "i", "e", "d", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "解答"
    ),

    Exercise(
        id = "u195_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 道 数学 题 我 终于 解 出来 了",
        targetPinyin = "Zhè dào shùxué tí wǒ zhōngyú jiě chūlái le",
        targetTranslation = "Soal matematika ini akhirnya berhasil kupecahkan.",
        correctAnswer = "Soal matematika ini akhirnya berhasil kupecahkan.",
        audioToSpeak = "这道数学题我终于解出来了",
        options = listOf(
            "Soal matematika ini akhirnya berhasil kupecahkan.",
            "Hadiah ini saya pilih dengan penuh perhatian.",
            "Layanan pelanggan dengan sabar menjawab pertanyaan pembeli.",
            "Tolong kembalikan rubik ke bentuk semula."
        )
    ),

    Exercise(
        id = "u195_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "客服 耐心 解答 了 顾客 的 问题",
        targetPinyin = "Kèfú nàixīn jiědá le gùkè de wèntí",
        targetTranslation = "Layanan pelanggan dengan sabar menjawab pertanyaan pembeli.",
        correctAnswer = "Layanan pelanggan dengan sabar menjawab pertanyaan pembeli.",
        illustrationRes = 0,
        audioToSpeak = "客服耐心解答了顾客的问题",
        options = listOf(
            "Layanan pelanggan dengan sabar menjawab pertanyaan pembeli.",
            "Besok ayo kita bersama-sama menjemputnya di bandara.",
            "Itu adalah kota kecil yang jauh namun indah.",
            "Beberapa tahun terakhir teknologi berkembang sangat pesat."
        )
    ),

    Exercise(
        id = "u195_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Soal matematika ini akhirnya berhasil kupecahkan.",
        targetHanzi = "这 道 数学 题 我 终于 解 出来 了",
        targetPinyin = "Zhè dào shùxué tí wǒ zhōngyú jiě chūlái le",
        wordChips = listOf("数学:shùxué", "终于:zhōngyú", "我:wǒ", "出来:chūlái", "道:dào", "解:jiě", "这:Zhè", "题:tí", "了:le"),
        correctAnswer = "这,道,数学,题,我,终于,解,出来,了",
        illustrationRes = 0,
        audioToSpeak = "这道数学题我终于解出来了"
    ),

    Exercise(
        id = "u195_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Layanan pelanggan dengan sabar menjawab pertanyaan pembeli.",
        targetHanzi = "客服 耐心 解答 了 顾客 的 问题",
        targetPinyin = "Kèfú nàixīn jiědá le gùkè de wèntí",
        wordChips = listOf("客服:Kèfú", "耐心:nàixīn", "顾客:gùkè", "的:de", "了:le", "解答:jiědá", "问题:wèntí"),
        correctAnswer = "客服,耐心,解答,了,顾客,的,问题",
        audioToSpeak = "客服耐心解答了顾客的问题"
    )
)

val bab195Stage3Part2Exercises = listOf(
    Exercise(
        id = "u195_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "解答",
        targetPinyin = "jiědá",
        targetTranslation = "menjawab / menjelaskan",
        correctAnswer = "menjawab / menjelaskan",
        audioToSpeak = "解答",
        pictureOptions = listOf(
            PictureOption("u195_s3_p2_opt1_1", "menjawab / menjelaskan", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u195_s3_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u195_s3_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u195_s3_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u195_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "还原",
        targetPinyin = "huányuán",
        targetTranslation = "mengembalikan ke semula",
        correctAnswer = "mengembalikan ke semula",
        audioToSpeak = "还原",
        pictureOptions = listOf(
            PictureOption("u195_s3_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u195_s3_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u195_s3_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u195_s3_p2_opt2_1", "mengembalikan ke semula", "", R.drawable.art_pos_front, true)
        )
    ),

    Exercise(
        id = "u195_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "解",
        targetPinyin = "jiě",
        targetTranslation = "mengurai / memecahkan",
        correctAnswer = "mengurai / memecahkan",
        audioToSpeak = "解",
        pictureOptions = listOf(
            PictureOption("u195_s3_p2_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u195_s3_p2_q3_pc1_opt1", "mengurai / memecahkan", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u195_s3_p2_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u195_s3_p2_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u195_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u195_s3_p2_m3_1", "解", "jiě", "mengurai / memecahkan"),
            MatchPairItem("u195_s3_p2_m3_2", "解答", "jiědá", "menjawab / menjelaskan"),
            MatchPairItem("u195_s3_p2_m3_3", "还原", "huányuán", "mengembalikan ke semula")
        )
    ),

    Exercise(
        id = "u195_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menjawab / menjelaskan",
        sentenceWithBlank = "解答 (________)",
        targetHanzi = "解答",
        targetPinyin = "jiědá",
        correctAnswer = "jieda",
        keyboardKeys = listOf("j", "i", "e", "d", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "解答"
    ),

    Exercise(
        id = "u195_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengembalikan ke semula",
        sentenceWithBlank = "还原 (________)",
        targetHanzi = "还原",
        targetPinyin = "huányuán",
        correctAnswer = "huanyuan",
        keyboardKeys = listOf("h", "u", "a", "n", "y", "e", "i", "o", "g", "s", "t", "l"),
        audioToSpeak = "还原"
    ),

    Exercise(
        id = "u195_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 把 魔方 还原 成 原来 的 样子",
        targetPinyin = "Qǐng bǎ mófāng huányuán chéng yuánlái de yàngzi",
        targetTranslation = "Tolong kembalikan rubik ke bentuk semula.",
        correctAnswer = "Tolong kembalikan rubik ke bentuk semula.",
        audioToSpeak = "请把魔方还原成原来的样子",
        options = listOf(
            "Tolong kembalikan rubik ke bentuk semula.",
            "Soal matematika ini akhirnya berhasil kupecahkan.",
            "Layanan pelanggan dengan sabar menjawab pertanyaan pembeli.",
            "Minum sup kacang hijau sangat meredakan panas."
        )
    ),

    Exercise(
        id = "u195_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "喝 点 绿豆汤 很 解 暑",
        targetPinyin = "Hē diǎn lǜdòutāng hěn jiě shǔ",
        targetTranslation = "Minum sup kacang hijau sangat meredakan panas.",
        correctAnswer = "Minum sup kacang hijau sangat meredakan panas.",
        illustrationRes = 0,
        audioToSpeak = "喝点绿豆汤很解暑",
        options = listOf(
            "Minum sup kacang hijau sangat meredakan panas.",
            "Itu adalah kota kecil yang jauh namun indah.",
            "Beberapa tahun terakhir teknologi berkembang sangat pesat.",
            "Meski jaraknya jauh tapi hati kita bersama."
        )
    ),

    Exercise(
        id = "u195_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong kembalikan rubik ke bentuk semula.",
        targetHanzi = "请 把 魔方 还原 成 原来 的 样子",
        targetPinyin = "Qǐng bǎ mófāng huányuán chéng yuánlái de yàngzi",
        wordChips = listOf("样子:yàngzi", "的:de", "原来:yuánlái", "魔方:mófāng", "把:bǎ", "还原:huányuán", "请:Qǐng", "成:chéng"),
        correctAnswer = "请,把,魔方,还原,成,原来,的,样子",
        illustrationRes = 0,
        audioToSpeak = "请把魔方还原成原来的样子"
    ),

    Exercise(
        id = "u195_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Minum sup kacang hijau sangat meredakan panas.",
        targetHanzi = "喝 点 绿豆汤 很 解 暑",
        targetPinyin = "Hē diǎn lǜdòutāng hěn jiě shǔ",
        wordChips = listOf("暑:shǔ", "点:diǎn", "很:hěn", "喝:Hē", "解:jiě", "绿豆汤:lǜdòutāng"),
        correctAnswer = "喝,点,绿豆汤,很,解,暑",
        audioToSpeak = "喝点绿豆汤很解暑"
    )
)
