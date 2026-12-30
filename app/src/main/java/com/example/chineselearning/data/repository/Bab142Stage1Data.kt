package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab142Stage1Part1Exercises = listOf(
    Exercise(
        id = "u142_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们要节省用水。",
        targetPinyin = "Wǒmen yào jiéshěng yòngshuǐ.",
        targetTranslation = "Kita harus menghemat pemakaian air.",
        dialogueSpeakerText = "纸张可以回收。",
        dialogueSpeakerPinyin = "Zhǐzhāng kěyǐ huíshōu.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("要:yào", "我们:Wǒmen", "节省:jiéshěng", "用水。:yòngshuǐ."),
        correctAnswer = "我们,要,节省,用水。",
        audioToSpeak = "我们要节省用水。"
    ),
    Exercise(
        id = "u142_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "纸张可以回收。",
        targetPinyin = "Zhǐzhāng kěyǐ huíshōu.",
        targetTranslation = "Kertas bisa didaur ulang.",
        dialogueSpeakerText = "我们要节省用水。",
        dialogueSpeakerPinyin = "Wǒmen yào jiéshěng yòngshuǐ.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("回收。:huíshōu.", "可以:kěyǐ", "纸张:Zhǐzhāng"),
        correctAnswer = "纸张,可以,回收。",
        audioToSpeak = "纸张可以回收。"
    ),
    Exercise(
        id = "u142_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们要节省用水。",
        targetPinyin = "Wǒmen yào jiéshěng yòngshuǐ.",
        targetTranslation = "Kita harus menghemat pemakaian air.",
        sentenceWithBlank = "____ 要 节省 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "用水。:yòngshuǐ.", "要:yào", "节省:jiéshěng"),
        correctAnswer = "我们,用水。",
        audioToSpeak = "我们要节省用水。"
    ),
    Exercise(
        id = "u142_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "纸张可以回收。",
        targetPinyin = "Zhǐzhāng kěyǐ huíshōu.",
        targetTranslation = "Kertas bisa didaur ulang.",
        sentenceWithBlank = "____ 可以 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("纸张:Zhǐzhāng", "回收。:huíshōu.", "可以:kěyǐ", "要:yào"),
        correctAnswer = "纸张,回收。",
        audioToSpeak = "纸张可以回收。"
    ),
    Exercise(
        id = "u142_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "回收",
        targetPinyin = "huíshōu",
        targetTranslation = "mendaur ulang",
        correctAnswer = "mendaur ulang",
        audioToSpeak = "回收",
        pictureOptions = listOf(
            PictureOption("u142_s1_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u142_s1_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u142_s1_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u142_s1_p1_opt1_1", "mendaur ulang", "", R.drawable.art_eco_recycle, true)
        )
    ),

    Exercise(
        id = "u142_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "收集",
        targetPinyin = "shōují",
        targetTranslation = "mengumpulkan",
        correctAnswer = "mengumpulkan",
        audioToSpeak = "收集",
        pictureOptions = listOf(
            PictureOption("u142_s1_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u142_s1_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u142_s1_p1_opt2_1", "mengumpulkan", "", R.drawable.art_yuan_currency, true),
            PictureOption("u142_s1_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u142_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "节省",
        targetPinyin = "jiéshěng",
        targetTranslation = "menghemat",
        correctAnswer = "menghemat",
        audioToSpeak = "节省",
        pictureOptions = listOf(
            PictureOption("u142_s1_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u142_s1_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u142_s1_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u142_s1_p1_q3_pc1_opt2", "menghemat", "", R.drawable.art_edu_book_chinese, true)
        )
    ),
    Exercise(
        id = "u142_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u142_s1_p1_m3_1", "回收", "huíshōu", "mendaur ulang"),
            MatchPairItem("u142_s1_p1_m3_2", "收集", "shōují", "mengumpulkan"),
            MatchPairItem("u142_s1_p1_m3_3", "节省", "jiéshěng", "menghemat")
        )
    ),

    Exercise(
        id = "u142_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendaur ulang",
        sentenceWithBlank = "回收 (________)",
        targetHanzi = "回收",
        targetPinyin = "huíshōu",
        correctAnswer = "huishou",
        keyboardKeys = listOf("h", "u", "i", "s", "o", "a", "e", "n", "g", "t", "l", "m"),
        audioToSpeak = "回收"
    ),

    Exercise(
        id = "u142_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengumpulkan",
        sentenceWithBlank = "收集 (________)",
        targetHanzi = "收集",
        targetPinyin = "shōují",
        correctAnswer = "shouji",
        keyboardKeys = listOf("s", "h", "o", "u", "j", "i", "a", "e", "n", "g", "t", "l"),
        audioToSpeak = "收集"
    ),

    Exercise(
        id = "u142_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 要 节省 用水。",
        targetPinyin = "Wǒmen yào jiéshěng yòngshuǐ.",
        targetTranslation = "Kita harus menghemat pemakaian air.",
        correctAnswer = "Kita harus menghemat pemakaian air.",
        audioToSpeak = "我们要节省用水。",
        options = listOf(
            "Kita harus menghemat pemakaian air.",
            "Tolong simpan foto dengan baik.",
            "Kita harus memastikan keselamatan.",
            "Cuaca dingin, perhatikan untuk menjaga kehangatan."
        )
    ),

    Exercise(
        id = "u142_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "纸张 可以 回收。",
        targetPinyin = "Zhǐzhāng kěyǐ huíshōu.",
        targetTranslation = "Kertas bisa didaur ulang.",
        correctAnswer = "Kertas bisa didaur ulang.",
        illustrationRes = 0,
        audioToSpeak = "纸张可以回收。",
        options = listOf(
            "Kertas bisa didaur ulang.",
            "Cuaca dingin, perhatikan untuk menjaga kehangatan.",
            "Susu sebaiknya disimpan di dalam kulkas.",
            "Rasanya sangat unik."
        )
    ),

    Exercise(
        id = "u142_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus menghemat pemakaian air.",
        targetHanzi = "我们 要 节省 用水。",
        targetPinyin = "Wǒmen yào jiéshěng yòngshuǐ.",
        wordChips = listOf("要:yào", "我们:Wǒmen", "节省:jiéshěng", "用水。:yòngshuǐ."),
        correctAnswer = "我们,要,节省,用水。",
        illustrationRes = 0,
        audioToSpeak = "我们要节省用水。"
    ),

    Exercise(
        id = "u142_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kertas bisa didaur ulang.",
        targetHanzi = "纸张 可以 回收。",
        targetPinyin = "Zhǐzhāng kěyǐ huíshōu.",
        wordChips = listOf("回收。:huíshōu.", "可以:kěyǐ", "纸张:Zhǐzhāng"),
        correctAnswer = "纸张,可以,回收。",
        audioToSpeak = "纸张可以回收。"
    )
)

val bab142Stage1Part2Exercises = listOf(
    Exercise(
        id = "u142_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "收集",
        targetPinyin = "shōují",
        targetTranslation = "mengumpulkan",
        correctAnswer = "mengumpulkan",
        audioToSpeak = "收集",
        pictureOptions = listOf(
            PictureOption("u142_s1_p2_opt1_1", "mengumpulkan", "", R.drawable.art_yuan_currency, true),
            PictureOption("u142_s1_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u142_s1_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u142_s1_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u142_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "节省",
        targetPinyin = "jiéshěng",
        targetTranslation = "menghemat",
        correctAnswer = "menghemat",
        audioToSpeak = "节省",
        pictureOptions = listOf(
            PictureOption("u142_s1_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u142_s1_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u142_s1_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u142_s1_p2_opt2_1", "menghemat", "", R.drawable.art_edu_book_chinese, true)
        )
    ),

    Exercise(
        id = "u142_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "回收",
        targetPinyin = "huíshōu",
        targetTranslation = "mendaur ulang",
        correctAnswer = "mendaur ulang",
        audioToSpeak = "回收",
        pictureOptions = listOf(
            PictureOption("u142_s1_p2_q3_pc1_opt1", "mendaur ulang", "", R.drawable.art_eco_recycle, true),
            PictureOption("u142_s1_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u142_s1_p2_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u142_s1_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u142_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u142_s1_p2_m3_1", "回收", "huíshōu", "mendaur ulang"),
            MatchPairItem("u142_s1_p2_m3_2", "收集", "shōují", "mengumpulkan"),
            MatchPairItem("u142_s1_p2_m3_3", "节省", "jiéshěng", "menghemat")
        )
    ),

    Exercise(
        id = "u142_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengumpulkan",
        sentenceWithBlank = "收集 (________)",
        targetHanzi = "收集",
        targetPinyin = "shōují",
        correctAnswer = "shouji",
        keyboardKeys = listOf("s", "h", "o", "u", "j", "i", "a", "e", "n", "g", "t", "l"),
        audioToSpeak = "收集"
    ),

    Exercise(
        id = "u142_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghemat",
        sentenceWithBlank = "节省 (________)",
        targetHanzi = "节省",
        targetPinyin = "jiéshěng",
        correctAnswer = "jiesheng",
        keyboardKeys = listOf("j", "i", "e", "s", "h", "n", "g", "a", "o", "u", "t", "l"),
        audioToSpeak = "节省"
    ),

    Exercise(
        id = "u142_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妹妹 喜欢 收集 漂亮 的 树叶。",
        targetPinyin = "Mèimei xǐhuan shōují piàoliang de shùyè.",
        targetTranslation = "Adik perempuan suka mengumpulkan daun yang indah.",
        correctAnswer = "Adik perempuan suka mengumpulkan daun yang indah.",
        audioToSpeak = "妹妹喜欢收集漂亮的树叶。",
        options = listOf(
            "Adik perempuan suka mengumpulkan daun yang indah.",
            "Kita harus memastikan keselamatan.",
            "Cuaca dingin, perhatikan untuk menjaga kehangatan.",
            "Susu sebaiknya disimpan di dalam kulkas."
        )
    ),

    Exercise(
        id = "u142_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "坐 地铁 可以 节省 很多 时间。",
        targetPinyin = "Zuò dìtiě kěyǐ jiéshěng hěnduō shíjiān.",
        targetTranslation = "Naik kereta bawah tanah bisa menghemat banyak waktu.",
        correctAnswer = "Naik kereta bawah tanah bisa menghemat banyak waktu.",
        illustrationRes = 0,
        audioToSpeak = "坐地铁可以节省很多时间。",
        options = listOf(
            "Naik kereta bawah tanah bisa menghemat banyak waktu.",
            "Susu sebaiknya disimpan di dalam kulkas.",
            "Rasanya sangat unik.",
            "Sifat kedua hal ini berbeda."
        )
    ),

    Exercise(
        id = "u142_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Adik perempuan suka mengumpulkan daun yang indah.",
        targetHanzi = "妹妹 喜欢 收集 漂亮 的 树叶。",
        targetPinyin = "Mèimei xǐhuan shōují piàoliang de shùyè.",
        wordChips = listOf("收集:shōují", "树叶。:shùyè.", "喜欢:xǐhuan", "妹妹:Mèimei", "的:de", "漂亮:piàoliang"),
        correctAnswer = "妹妹,喜欢,收集,漂亮,的,树叶。",
        illustrationRes = 0,
        audioToSpeak = "妹妹喜欢收集漂亮的树叶。"
    ),

    Exercise(
        id = "u142_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Naik kereta bawah tanah bisa menghemat banyak waktu.",
        targetHanzi = "坐 地铁 可以 节省 很多 时间。",
        targetPinyin = "Zuò dìtiě kěyǐ jiéshěng hěnduō shíjiān.",
        wordChips = listOf("地铁:dìtiě", "可以:kěyǐ", "很多:hěnduō", "时间。:shíjiān.", "坐:Zuò", "节省:jiéshěng"),
        correctAnswer = "坐,地铁,可以,节省,很多,时间。",
        audioToSpeak = "坐地铁可以节省很多时间。"
    )
)
