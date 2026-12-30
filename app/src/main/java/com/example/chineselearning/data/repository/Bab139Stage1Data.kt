package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab139Stage1Part1Exercises = listOf(
    Exercise(
        id = "u139_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大象很高大。",
        targetPinyin = "Dàxiàng hěn gāodà.",
        targetTranslation = "Gajah sangat besar dan tinggi.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("高大。:gāodà.", "大象:Dàxiàng", "很:hěn"),
        correctAnswer = "大象,很,高大。",
        audioToSpeak = "大象很高大。"
    ),
    Exercise(
        id = "u139_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "猴子爱吃香蕉。",
        targetPinyin = "Hóuzi ài chī xiāngjiāo.",
        targetTranslation = "Monyet suka makan pisang.",
        dialogueSpeakerText = "你平时喜欢什么？",
        dialogueSpeakerPinyin = "Nǐ píngshí xǐhuan shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("猴子:Hóuzi", "爱:ài", "香蕉。:xiāngjiāo.", "吃:chī"),
        correctAnswer = "猴子,爱,吃,香蕉。",
        audioToSpeak = "猴子爱吃香蕉。"
    ),
    Exercise(
        id = "u139_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大象很高大。",
        targetPinyin = "Dàxiàng hěn gāodà.",
        targetTranslation = "Gajah sangat besar dan tinggi.",
        sentenceWithBlank = "____ 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大象:Dàxiàng", "高大。:gāodà.", "很:hěn", "猴子:Hóuzi"),
        correctAnswer = "大象,高大。",
        audioToSpeak = "大象很高大。"
    ),
    Exercise(
        id = "u139_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "猴子爱吃香蕉。",
        targetPinyin = "Hóuzi ài chī xiāngjiāo.",
        targetTranslation = "Monyet suka makan pisang.",
        sentenceWithBlank = "____ 爱 吃 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("猴子:Hóuzi", "香蕉。:xiāngjiāo.", "爱:ài", "吃:chī"),
        correctAnswer = "猴子,香蕉。",
        audioToSpeak = "猴子爱吃香蕉。"
    ),
    Exercise(
        id = "u139_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大象",
        targetPinyin = "dàxiàng",
        targetTranslation = "gajah",
        correctAnswer = "gajah",
        audioToSpeak = "大象",
        pictureOptions = listOf(
            PictureOption("u139_s1_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u139_s1_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u139_s1_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u139_s1_p1_opt1_1", "gajah", "", R.drawable.art_work_gentleman, true)
        )
    ),

    Exercise(
        id = "u139_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "猴子",
        targetPinyin = "hóuzi",
        targetTranslation = "monyet",
        correctAnswer = "monyet",
        audioToSpeak = "猴子",
        pictureOptions = listOf(
            PictureOption("u139_s1_p1_opt2_1", "monyet", "", R.drawable.art_child_boy, true),
            PictureOption("u139_s1_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u139_s1_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u139_s1_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u139_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "猪",
        targetPinyin = "zhū",
        targetTranslation = "babi",
        correctAnswer = "babi",
        audioToSpeak = "猪",
        pictureOptions = listOf(
            PictureOption("u139_s1_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u139_s1_p1_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u139_s1_p1_q3_pc1_opt4", "babi", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u139_s1_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u139_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u139_s1_p1_m3_1", "大象", "dàxiàng", "gajah"),
            MatchPairItem("u139_s1_p1_m3_2", "猴子", "hóuzi", "monyet"),
            MatchPairItem("u139_s1_p1_m3_3", "猪", "zhū", "babi")
        )
    ),

    Exercise(
        id = "u139_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gajah",
        sentenceWithBlank = "大象 (________)",
        targetHanzi = "大象",
        targetPinyin = "dàxiàng",
        correctAnswer = "daxiang",
        keyboardKeys = listOf("d", "a", "x", "i", "n", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "大象"
    ),

    Exercise(
        id = "u139_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "monyet",
        sentenceWithBlank = "猴子 (________)",
        targetHanzi = "猴子",
        targetPinyin = "hóuzi",
        correctAnswer = "houzi",
        keyboardKeys = listOf("h", "o", "u", "z", "i", "a", "e", "n", "g", "s", "t", "l"),
        audioToSpeak = "猴子"
    ),

    Exercise(
        id = "u139_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大象 很 高大。",
        targetPinyin = "Dàxiàng hěn gāodà.",
        targetTranslation = "Gajah sangat besar dan tinggi.",
        correctAnswer = "Gajah sangat besar dan tinggi.",
        audioToSpeak = "大象很高大。",
        options = listOf(
            "Gajah sangat besar dan tinggi.",
            "Kupu-kupu sungguh cantik.",
            "Di atas daun ada ulat.",
            "Kupu-kupu adalah jenis serangga yang indah."
        )
    ),

    Exercise(
        id = "u139_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "猴子 爱 吃 香蕉。",
        targetPinyin = "Hóuzi ài chī xiāngjiāo.",
        targetTranslation = "Monyet suka makan pisang.",
        correctAnswer = "Monyet suka makan pisang.",
        illustrationRes = 0,
        audioToSpeak = "猴子爱吃香蕉。",
        options = listOf(
            "Monyet suka makan pisang.",
            "Kupu-kupu adalah jenis serangga yang indah.",
            "Burung kecil suka makan serangga di pohon.",
            "Saya punya seekor hewan peliharaan."
        )
    ),

    Exercise(
        id = "u139_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Gajah sangat besar dan tinggi.",
        targetHanzi = "大象 很 高大。",
        targetPinyin = "Dàxiàng hěn gāodà.",
        wordChips = listOf("高大。:gāodà.", "大象:Dàxiàng", "很:hěn"),
        correctAnswer = "大象,很,高大。",
        illustrationRes = 0,
        audioToSpeak = "大象很高大。"
    ),

    Exercise(
        id = "u139_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Monyet suka makan pisang.",
        targetHanzi = "猴子 爱 吃 香蕉。",
        targetPinyin = "Hóuzi ài chī xiāngjiāo.",
        wordChips = listOf("猴子:Hóuzi", "爱:ài", "香蕉。:xiāngjiāo.", "吃:chī"),
        correctAnswer = "猴子,爱,吃,香蕉。",
        audioToSpeak = "猴子爱吃香蕉。"
    )
)

val bab139Stage1Part2Exercises = listOf(
    Exercise(
        id = "u139_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "猴子",
        targetPinyin = "hóuzi",
        targetTranslation = "monyet",
        correctAnswer = "monyet",
        audioToSpeak = "猴子",
        pictureOptions = listOf(
            PictureOption("u139_s1_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u139_s1_p2_opt1_1", "monyet", "", R.drawable.art_child_boy, true),
            PictureOption("u139_s1_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u139_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u139_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "猪",
        targetPinyin = "zhū",
        targetTranslation = "babi",
        correctAnswer = "babi",
        audioToSpeak = "猪",
        pictureOptions = listOf(
            PictureOption("u139_s1_p2_opt2_1", "babi", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u139_s1_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u139_s1_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u139_s1_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u139_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大象",
        targetPinyin = "dàxiàng",
        targetTranslation = "gajah",
        correctAnswer = "gajah",
        audioToSpeak = "大象",
        pictureOptions = listOf(
            PictureOption("u139_s1_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u139_s1_p2_q3_pc1_opt2", "gajah", "", R.drawable.art_work_gentleman, true),
            PictureOption("u139_s1_p2_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u139_s1_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u139_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u139_s1_p2_m3_1", "大象", "dàxiàng", "gajah"),
            MatchPairItem("u139_s1_p2_m3_2", "猴子", "hóuzi", "monyet"),
            MatchPairItem("u139_s1_p2_m3_3", "猪", "zhū", "babi")
        )
    ),

    Exercise(
        id = "u139_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "monyet",
        sentenceWithBlank = "猴子 (________)",
        targetHanzi = "猴子",
        targetPinyin = "hóuzi",
        correctAnswer = "houzi",
        keyboardKeys = listOf("h", "o", "u", "z", "i", "a", "e", "n", "g", "s", "t", "l"),
        audioToSpeak = "猴子"
    ),

    Exercise(
        id = "u139_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "babi",
        sentenceWithBlank = "猪 (________)",
        targetHanzi = "猪",
        targetPinyin = "zhū",
        correctAnswer = "zhu",
        keyboardKeys = listOf("z", "h", "u", "a", "e", "i", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "猪"
    ),

    Exercise(
        id = "u139_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "动物园 里 有 大象 和 猴子。",
        targetPinyin = "Dòngwùyuán lǐ yǒu dàxiàng hé hóuzi.",
        targetTranslation = "Di kebun binatang ada gajah dan monyet.",
        correctAnswer = "Di kebun binatang ada gajah dan monyet.",
        audioToSpeak = "动物园里有大象和猴子。",
        options = listOf(
            "Di kebun binatang ada gajah dan monyet.",
            "Di atas daun ada ulat.",
            "Kupu-kupu adalah jenis serangga yang indah.",
            "Burung kecil suka makan serangga di pohon."
        )
    ),

    Exercise(
        id = "u139_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "那只 小 猪 正在 睡觉。",
        targetPinyin = "Nàzhī xiǎo zhū zhèngzài shuìjiào.",
        targetTranslation = "Babi kecil itu sedang tidur.",
        correctAnswer = "Babi kecil itu sedang tidur.",
        illustrationRes = 0,
        audioToSpeak = "那只小猪正在睡觉。",
        options = listOf(
            "Babi kecil itu sedang tidur.",
            "Burung kecil suka makan serangga di pohon.",
            "Saya punya seekor hewan peliharaan.",
            "Di dalam rumput ada ular."
        )
    ),

    Exercise(
        id = "u139_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di kebun binatang ada gajah dan monyet.",
        targetHanzi = "动物园 里 有 大象 和 猴子。",
        targetPinyin = "Dòngwùyuán lǐ yǒu dàxiàng hé hóuzi.",
        wordChips = listOf("里:lǐ", "和:hé", "猴子。:hóuzi.", "有:yǒu", "大象:dàxiàng", "动物园:Dòngwùyuán"),
        correctAnswer = "动物园,里,有,大象,和,猴子。",
        illustrationRes = 0,
        audioToSpeak = "动物园里有大象和猴子。"
    ),

    Exercise(
        id = "u139_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Babi kecil itu sedang tidur.",
        targetHanzi = "那只 小 猪 正在 睡觉。",
        targetPinyin = "Nàzhī xiǎo zhū zhèngzài shuìjiào.",
        wordChips = listOf("那只:Nàzhī", "猪:zhū", "睡觉。:shuìjiào.", "小:xiǎo", "正在:zhèngzài"),
        correctAnswer = "那只,小,猪,正在,睡觉。",
        audioToSpeak = "那只小猪正在睡觉。"
    )
)
