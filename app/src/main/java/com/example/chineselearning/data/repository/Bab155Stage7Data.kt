package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab155Stage7Part1Exercises = listOf(
    Exercise(
        id = "u155_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "健康是无价之宝。",
        targetPinyin = "Jiànkāng shì wújià zhī bǎo.",
        targetTranslation = "Kesehatan adalah harta yang tak ternilai.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("之:zhī", "健康:Jiànkāng", "是:shì", "宝。:bǎo.", "无价:wújià"),
        correctAnswer = "健康,是,无价,之,宝。",
        audioToSpeak = "健康是无价之宝。"
    ),
    Exercise(
        id = "u155_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "窗户玻璃很干净。",
        targetPinyin = "Chuānghu bōli hěn gānjìng.",
        targetTranslation = "Kaca jendelanya sangat bersih.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("窗户:Chuānghu", "很:hěn", "干净。:gānjìng.", "玻璃:bōli"),
        correctAnswer = "窗户,玻璃,很,干净。",
        audioToSpeak = "窗户玻璃很干净。"
    ),
    Exercise(
        id = "u155_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "健康是无价之宝。",
        targetPinyin = "Jiànkāng shì wújià zhī bǎo.",
        targetTranslation = "Kesehatan adalah harta yang tak ternilai.",
        sentenceWithBlank = "____ 是 无价 之 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("健康:Jiànkāng", "宝。:bǎo.", "之:zhī", "是:shì"),
        correctAnswer = "健康,宝。",
        audioToSpeak = "健康是无价之宝。"
    ),
    Exercise(
        id = "u155_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "窗户玻璃很干净。",
        targetPinyin = "Chuānghu bōli hěn gānjìng.",
        targetTranslation = "Kaca jendelanya sangat bersih.",
        sentenceWithBlank = "____ 玻璃 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("窗户:Chuānghu", "干净。:gānjìng.", "很:hěn", "玻璃:bōli"),
        correctAnswer = "窗户,干净。",
        audioToSpeak = "窗户玻璃很干净。"
    ),
    Exercise(
        id = "u155_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宝",
        targetPinyin = "bǎo",
        targetTranslation = "Harta berharga / pusaka",
        correctAnswer = "Harta berharga / pusaka",
        audioToSpeak = "宝",
        pictureOptions = listOf(
            PictureOption("u155_s7_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u155_s7_p1_opt1_1", "Harta berharga / pusaka", "", R.drawable.art_yuan_currency, true),
            PictureOption("u155_s7_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u155_s7_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u155_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "玻璃",
        targetPinyin = "bōli",
        targetTranslation = "Kaca",
        correctAnswer = "Kaca",
        audioToSpeak = "玻璃",
        pictureOptions = listOf(
            PictureOption("u155_s7_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u155_s7_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u155_s7_p1_opt2_1", "Kaca", "", R.drawable.art_rel_couple, true),
            PictureOption("u155_s7_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u155_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u155_s7_p1_m3_1", "宝", "bǎo", "Harta berharga / pusaka"),
            MatchPairItem("u155_s7_p1_m3_2", "玻璃", "bōli", "Kaca")
        )
    ),

    Exercise(
        id = "u155_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Harta berharga / pusaka",
        sentenceWithBlank = "宝 (________)",
        targetHanzi = "宝",
        targetPinyin = "bǎo",
        correctAnswer = "bao",
        keyboardKeys = listOf("b", "a", "o", "e", "i", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "宝"
    ),

    Exercise(
        id = "u155_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kaca",
        sentenceWithBlank = "玻璃 (________)",
        targetHanzi = "玻璃",
        targetPinyin = "bōli",
        correctAnswer = "boli",
        keyboardKeys = listOf("b", "o", "l", "i", "a", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "玻璃"
    ),

    Exercise(
        id = "u155_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "健康 是 无价 之 宝。",
        targetPinyin = "Jiànkāng shì wújià zhī bǎo.",
        targetTranslation = "Kesehatan adalah harta yang tak ternilai.",
        correctAnswer = "Kesehatan adalah harta yang tak ternilai.",
        audioToSpeak = "健康是无价之宝。",
        options = listOf(
            "Kesehatan adalah harta yang tak ternilai.",
            "Dia meraih penghargaan aktor terbaik.",
            "Harus meningkatkan kemampuan diri sendiri.",
            "Dia menggenggam saya dengan erat."
        )
    ),

    Exercise(
        id = "u155_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "窗户 玻璃 很 干净。",
        targetPinyin = "Chuānghu bōli hěn gānjìng.",
        targetTranslation = "Kaca jendelanya sangat bersih.",
        correctAnswer = "Kaca jendelanya sangat bersih.",
        illustrationRes = 0,
        audioToSpeak = "窗户玻璃很干净。",
        options = listOf(
            "Kaca jendelanya sangat bersih.",
            "Kelas kami seluruhnya ada tiga puluh murid.",
            "Kesehatan adalah harta yang tak ternilai.",
            "Hati-hati, di lantai ada pecahan kaca!"
        )
    ),

    Exercise(
        id = "u155_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kesehatan adalah harta yang tak ternilai.",
        targetHanzi = "健康 是 无价 之 宝。",
        targetPinyin = "Jiànkāng shì wújià zhī bǎo.",
        wordChips = listOf("之:zhī", "健康:Jiànkāng", "是:shì", "宝。:bǎo.", "无价:wújià"),
        correctAnswer = "健康,是,无价,之,宝。",
        illustrationRes = 0,
        audioToSpeak = "健康是无价之宝。"
    ),

    Exercise(
        id = "u155_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kaca jendelanya sangat bersih.",
        targetHanzi = "窗户 玻璃 很 干净。",
        targetPinyin = "Chuānghu bōli hěn gānjìng.",
        wordChips = listOf("窗户:Chuānghu", "很:hěn", "干净。:gānjìng.", "玻璃:bōli"),
        correctAnswer = "窗户,玻璃,很,干净。",
        audioToSpeak = "窗户玻璃很干净。"
    )
)

val bab155Stage7Part2Exercises = listOf(
    Exercise(
        id = "u155_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "玻璃",
        targetPinyin = "bōli",
        targetTranslation = "Kaca",
        correctAnswer = "Kaca",
        audioToSpeak = "玻璃",
        pictureOptions = listOf(
            PictureOption("u155_s7_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u155_s7_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u155_s7_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u155_s7_p2_opt1_1", "Kaca", "", R.drawable.art_med_healthy, true)
        )
    ),

    Exercise(
        id = "u155_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宝",
        targetPinyin = "bǎo",
        targetTranslation = "Harta berharga / pusaka",
        correctAnswer = "Harta berharga / pusaka",
        audioToSpeak = "宝",
        pictureOptions = listOf(
            PictureOption("u155_s7_p2_q2_pc1_opt4", "Harta berharga / pusaka", "", R.drawable.art_yuan_currency, true),
            PictureOption("u155_s7_p2_q2_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u155_s7_p2_q2_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u155_s7_p2_q2_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u155_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u155_s7_p2_m2_1", "宝", "bǎo", "Harta berharga / pusaka"),
            MatchPairItem("u155_s7_p2_m2_2", "玻璃", "bōli", "Kaca")
        )
    ),

    Exercise(
        id = "u155_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kaca",
        sentenceWithBlank = "玻璃 (________)",
        targetHanzi = "玻璃",
        targetPinyin = "bōli",
        correctAnswer = "boli",
        keyboardKeys = listOf("b", "o", "l", "i", "a", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "玻璃"
    ),

    Exercise(
        id = "u155_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小心， 地上 有 碎 玻璃！",
        targetPinyin = "Xiǎoxīn, dìshàng yǒu suì bōli!",
        targetTranslation = "Hati-hati, di lantai ada pecahan kaca!",
        correctAnswer = "Hati-hati, di lantai ada pecahan kaca!",
        audioToSpeak = "小心，地上有碎玻璃！",
        options = listOf(
            "Hati-hati, di lantai ada pecahan kaca!",
            "Harus meningkatkan kemampuan diri sendiri.",
            "Dia menggenggam saya dengan erat.",
            "Karya ini mencerminkan realitas sosial."
        )
    ),

    Exercise(
        id = "u155_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "孩子 是 父母 心中 的 宝。",
        targetPinyin = "Háizi shì fùmǔ xīnzhōng de bǎo.",
        targetTranslation = "Anak adalah harta berharga di hati orang tua.",
        correctAnswer = "Anak adalah harta berharga di hati orang tua.",
        illustrationRes = 0,
        audioToSpeak = "孩子是父母心中的宝。",
        options = listOf(
            "Anak adalah harta berharga di hati orang tua.",
            "Kesehatan adalah harta yang tak ternilai.",
            "Kaca jendelanya sangat bersih.",
            "Hati-hati, di lantai ada pecahan kaca!"
        )
    ),

    Exercise(
        id = "u155_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hati-hati, di lantai ada pecahan kaca!",
        targetHanzi = "小心， 地上 有 碎 玻璃！",
        targetPinyin = "Xiǎoxīn, dìshàng yǒu suì bōli!",
        wordChips = listOf("有:yǒu", "地上:dìshàng", "玻璃！:bōli!", "小心，:Xiǎoxīn,", "碎:suì"),
        correctAnswer = "小心，,地上,有,碎,玻璃！",
        illustrationRes = 0,
        audioToSpeak = "小心，地上有碎玻璃！"
    ),

    Exercise(
        id = "u155_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Anak adalah harta berharga di hati orang tua.",
        targetHanzi = "孩子 是 父母 心中 的 宝。",
        targetPinyin = "Háizi shì fùmǔ xīnzhōng de bǎo.",
        wordChips = listOf("是:shì", "的:de", "心中:xīnzhōng", "孩子:Háizi", "父母:fùmǔ", "宝。:bǎo."),
        correctAnswer = "孩子,是,父母,心中,的,宝。",
        audioToSpeak = "孩子是父母心中的宝。"
    )
)
