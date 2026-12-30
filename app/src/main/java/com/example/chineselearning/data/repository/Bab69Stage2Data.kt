package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab69Stage2Part1Exercises = listOf(
    Exercise(
        id = "u69_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "祝贺你获奖！",
        targetPinyin = "Zhùhè nǐ huòjiǎng!",
        targetTranslation = "Selamat meraih penghargaan!",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("你:nǐ", "祝贺:Zhùhè", "获奖！:huòjiǎng!"),
        correctAnswer = "祝贺,你,获奖！",
        audioToSpeak = "祝贺你获奖！"
    ),
    Exercise(
        id = "u69_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "年底有奖金。",
        targetPinyin = "Niándǐ yǒu jiǎngjīn.",
        targetTranslation = "Akhir tahun ada bonus.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("有:yǒu", "奖金。:jiǎngjīn.", "年底:Niándǐ"),
        correctAnswer = "年底,有,奖金。",
        audioToSpeak = "年底有奖金。"
    ),
    Exercise(
        id = "u69_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "祝贺你获奖！",
        targetPinyin = "Zhùhè nǐ huòjiǎng!",
        targetTranslation = "Selamat meraih penghargaan!",
        sentenceWithBlank = "____ 你 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("祝贺:Zhùhè", "获奖！:huòjiǎng!", "你:nǐ", "有:yǒu"),
        correctAnswer = "祝贺,获奖！",
        audioToSpeak = "祝贺你获奖！"
    ),
    Exercise(
        id = "u69_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "年底有奖金。",
        targetPinyin = "Niándǐ yǒu jiǎngjīn.",
        targetTranslation = "Akhir tahun ada bonus.",
        sentenceWithBlank = "____ 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("年底:Niándǐ", "奖金。:jiǎngjīn.", "有:yǒu", "你:nǐ"),
        correctAnswer = "年底,奖金。",
        audioToSpeak = "年底有奖金。"
    ),
    Exercise(
        id = "u69_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奖",
        targetPinyin = "jiǎng",
        targetTranslation = "Penghargaan / hadiah",
        correctAnswer = "Penghargaan / hadiah",
        audioToSpeak = "奖",
        pictureOptions = listOf(
            PictureOption("u69_s2_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u69_s2_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u69_s2_p1_opt1_1", "Penghargaan / hadiah", "", R.drawable.art_eval_trophy, true),
            PictureOption("u69_s2_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u69_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "获奖",
        targetPinyin = "huòjiǎng",
        targetTranslation = "Meraih penghargaan",
        correctAnswer = "Meraih penghargaan",
        audioToSpeak = "获奖",
        pictureOptions = listOf(
            PictureOption("u69_s2_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u69_s2_p1_opt2_1", "Meraih penghargaan", "", R.drawable.art_yuan_currency, true),
            PictureOption("u69_s2_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u69_s2_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u69_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奖金",
        targetPinyin = "jiǎngjīn",
        targetTranslation = "Bonus / hadiah uang",
        correctAnswer = "Bonus / hadiah uang",
        audioToSpeak = "奖金",
        pictureOptions = listOf(
            PictureOption("u69_s2_p1_q3_pc1_opt3", "Bonus / hadiah uang", "", R.drawable.art_eval_trophy, true),
            PictureOption("u69_s2_p1_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u69_s2_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u69_s2_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u69_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u69_s2_p1_m3_1", "奖", "jiǎng", "Penghargaan / hadiah"),
            MatchPairItem("u69_s2_p1_m3_2", "获奖", "huòjiǎng", "Meraih penghargaan"),
            MatchPairItem("u69_s2_p1_m3_3", "奖金", "jiǎngjīn", "Bonus / hadiah uang")
        )
    ),

    Exercise(
        id = "u69_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Penghargaan / hadiah",
        sentenceWithBlank = "奖 (________)",
        targetHanzi = "奖",
        targetPinyin = "jiǎng",
        correctAnswer = "jiang",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "奖"
    ),

    Exercise(
        id = "u69_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Meraih penghargaan",
        sentenceWithBlank = "获奖 (________)",
        targetHanzi = "获奖",
        targetPinyin = "huòjiǎng",
        correctAnswer = "huojiang",
        keyboardKeys = listOf("h", "u", "o", "j", "i", "a", "n", "g", "e", "s", "t", "l"),
        audioToSpeak = "获奖"
    ),

    Exercise(
        id = "u69_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "祝贺 你 获奖！",
        targetPinyin = "Zhùhè nǐ huòjiǎng!",
        targetTranslation = "Selamat meraih penghargaan!",
        correctAnswer = "Selamat meraih penghargaan!",
        audioToSpeak = "祝贺你获奖！",
        options = listOf(
            "Selamat meraih penghargaan!",
            "Karyanya meraih penghargaan juara pertama.",
            "Karyawan berprestasi mendapatkan bonus.",
            "Hasilnya sangat memuaskan."
        )
    ),

    Exercise(
        id = "u69_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "年底 有 奖金。",
        targetPinyin = "Niándǐ yǒu jiǎngjīn.",
        targetTranslation = "Akhir tahun ada bonus.",
        correctAnswer = "Akhir tahun ada bonus.",
        illustrationRes = 0,
        audioToSpeak = "年底有奖金。",
        options = listOf(
            "Akhir tahun ada bonus.",
            "Metode ini sangat efektif.",
            "Efek obat ini sangat bagus.",
            "Semua orang sedang menunggu hasil pertandingan."
        )
    ),

    Exercise(
        id = "u69_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selamat meraih penghargaan!",
        targetHanzi = "祝贺 你 获奖！",
        targetPinyin = "Zhùhè nǐ huòjiǎng!",
        wordChips = listOf("你:nǐ", "祝贺:Zhùhè", "获奖！:huòjiǎng!"),
        correctAnswer = "祝贺,你,获奖！",
        illustrationRes = 0,
        audioToSpeak = "祝贺你获奖！"
    ),

    Exercise(
        id = "u69_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir tahun ada bonus.",
        targetHanzi = "年底 有 奖金。",
        targetPinyin = "Niándǐ yǒu jiǎngjīn.",
        wordChips = listOf("有:yǒu", "奖金。:jiǎngjīn.", "年底:Niándǐ"),
        correctAnswer = "年底,有,奖金。",
        audioToSpeak = "年底有奖金。"
    )
)

val bab69Stage2Part2Exercises = listOf(
    Exercise(
        id = "u69_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "获奖",
        targetPinyin = "huòjiǎng",
        targetTranslation = "Meraih penghargaan",
        correctAnswer = "Meraih penghargaan",
        audioToSpeak = "获奖",
        pictureOptions = listOf(
            PictureOption("u69_s2_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u69_s2_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u69_s2_p2_opt1_1", "Meraih penghargaan", "", R.drawable.art_yuan_currency, true),
            PictureOption("u69_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u69_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奖金",
        targetPinyin = "jiǎngjīn",
        targetTranslation = "Bonus / hadiah uang",
        correctAnswer = "Bonus / hadiah uang",
        audioToSpeak = "奖金",
        pictureOptions = listOf(
            PictureOption("u69_s2_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u69_s2_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u69_s2_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u69_s2_p2_opt2_1", "Bonus / hadiah uang", "", R.drawable.art_eval_trophy, true)
        )
    ),

    Exercise(
        id = "u69_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奖",
        targetPinyin = "jiǎng",
        targetTranslation = "Penghargaan / hadiah",
        correctAnswer = "Penghargaan / hadiah",
        audioToSpeak = "奖",
        pictureOptions = listOf(
            PictureOption("u69_s2_p2_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u69_s2_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u69_s2_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u69_s2_p2_q3_pc1_opt1", "Penghargaan / hadiah", "", R.drawable.art_eval_trophy, true)
        )
    ),
    Exercise(
        id = "u69_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u69_s2_p2_m3_1", "奖", "jiǎng", "Penghargaan / hadiah"),
            MatchPairItem("u69_s2_p2_m3_2", "获奖", "huòjiǎng", "Meraih penghargaan"),
            MatchPairItem("u69_s2_p2_m3_3", "奖金", "jiǎngjīn", "Bonus / hadiah uang")
        )
    ),

    Exercise(
        id = "u69_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Meraih penghargaan",
        sentenceWithBlank = "获奖 (________)",
        targetHanzi = "获奖",
        targetPinyin = "huòjiǎng",
        correctAnswer = "huojiang",
        keyboardKeys = listOf("h", "u", "o", "j", "i", "a", "n", "g", "e", "s", "t", "l"),
        audioToSpeak = "获奖"
    ),

    Exercise(
        id = "u69_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bonus / hadiah uang",
        sentenceWithBlank = "奖金 (________)",
        targetHanzi = "奖金",
        targetPinyin = "jiǎngjīn",
        correctAnswer = "jiangjin",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "奖金"
    ),

    Exercise(
        id = "u69_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他的 作品 得了 一 等 奖。",
        targetPinyin = "Tāde zuòpǐn déle yī děng jiǎng.",
        targetTranslation = "Karyanya meraih penghargaan juara pertama.",
        correctAnswer = "Karyanya meraih penghargaan juara pertama.",
        audioToSpeak = "他的作品得了一等奖。",
        options = listOf(
            "Karyanya meraih penghargaan juara pertama.",
            "Karyawan berprestasi mendapatkan bonus.",
            "Hasilnya sangat memuaskan.",
            "Metode ini sangat efektif."
        )
    ),

    Exercise(
        id = "u69_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "表现 好 的 员工 有 奖金。",
        targetPinyin = "Biǎoxiàn hǎo de yuángōng yǒu jiǎngjīn.",
        targetTranslation = "Karyawan berprestasi mendapatkan bonus.",
        correctAnswer = "Karyawan berprestasi mendapatkan bonus.",
        illustrationRes = 0,
        audioToSpeak = "表现好的员工有奖金。",
        options = listOf(
            "Karyawan berprestasi mendapatkan bonus.",
            "Efek obat ini sangat bagus.",
            "Semua orang sedang menunggu hasil pertandingan.",
            "Bahasa Mandarin-nya sangat standar."
        )
    ),

    Exercise(
        id = "u69_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Karyanya meraih penghargaan juara pertama.",
        targetHanzi = "他的 作品 得了 一 等 奖。",
        targetPinyin = "Tāde zuòpǐn déle yī děng jiǎng.",
        wordChips = listOf("他的:Tāde", "一:yī", "奖。:jiǎng.", "等:děng", "作品:zuòpǐn", "得了:déle"),
        correctAnswer = "他的,作品,得了,一,等,奖。",
        illustrationRes = 0,
        audioToSpeak = "他的作品得了一等奖。"
    ),

    Exercise(
        id = "u69_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Karyawan berprestasi mendapatkan bonus.",
        targetHanzi = "表现 好 的 员工 有 奖金。",
        targetPinyin = "Biǎoxiàn hǎo de yuángōng yǒu jiǎngjīn.",
        wordChips = listOf("有:yǒu", "员工:yuángōng", "奖金。:jiǎngjīn.", "的:de", "好:hǎo", "表现:Biǎoxiàn"),
        correctAnswer = "表现,好,的,员工,有,奖金。",
        audioToSpeak = "表现好的员工有奖金。"
    )
)
