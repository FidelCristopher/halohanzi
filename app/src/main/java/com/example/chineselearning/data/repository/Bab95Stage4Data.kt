package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab95Stage4Part1Exercises = listOf(
    Exercise(
        id = "u95_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "动物园里有老虎。",
        targetPinyin = "Dòngwùyuán lǐ yǒu lǎohǔ.",
        targetTranslation = "Di kebun binatang ada harimau.",
        dialogueSpeakerText = "这只熊很可爱。",
        dialogueSpeakerPinyin = "Zhè zhī xióng hěn kě'ài.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("动物园:Dòngwùyuán", "里:lǐ", "有:yǒu", "老虎。:lǎohǔ."),
        correctAnswer = "动物园,里,有,老虎。",
        audioToSpeak = "动物园里有老虎。"
    ),
    Exercise(
        id = "u95_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这只熊很可爱。",
        targetPinyin = "Zhè zhī xióng hěn kě'ài.",
        targetTranslation = "Beruang ini sangat lucu.",
        dialogueSpeakerText = "动物园里有老虎。",
        dialogueSpeakerPinyin = "Dòngwùyuán lǐ yǒu lǎohǔ.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "可爱。:kě'ài.", "熊:xióng", "这:Zhè", "只:zhī"),
        correctAnswer = "这,只,熊,很,可爱。",
        audioToSpeak = "这只熊很可爱。"
    ),
    Exercise(
        id = "u95_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "动物园里有老虎。",
        targetPinyin = "Dòngwùyuán lǐ yǒu lǎohǔ.",
        targetTranslation = "Di kebun binatang ada harimau.",
        sentenceWithBlank = "____ 里 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("动物园:Dòngwùyuán", "老虎。:lǎohǔ.", "里:lǐ", "有:yǒu"),
        correctAnswer = "动物园,老虎。",
        audioToSpeak = "动物园里有老虎。"
    ),
    Exercise(
        id = "u95_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这只熊很可爱。",
        targetPinyin = "Zhè zhī xióng hěn kě'ài.",
        targetTranslation = "Beruang ini sangat lucu.",
        sentenceWithBlank = "____ 只 熊 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "可爱。:kě'ài.", "很:hěn", "熊:xióng"),
        correctAnswer = "这,可爱。",
        audioToSpeak = "这只熊很可爱。"
    ),
    Exercise(
        id = "u95_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "老虎",
        targetPinyin = "lǎohǔ",
        targetTranslation = "Harimau",
        correctAnswer = "Harimau",
        audioToSpeak = "老虎",
        pictureOptions = listOf(
            PictureOption("u95_s4_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u95_s4_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u95_s4_p1_opt1_1", "Harimau", "", R.drawable.art_fam_grandfather, true),
            PictureOption("u95_s4_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u95_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "熊",
        targetPinyin = "xióng",
        targetTranslation = "Beruang",
        correctAnswer = "Beruang",
        audioToSpeak = "熊",
        pictureOptions = listOf(
            PictureOption("u95_s4_p1_opt2_1", "Beruang", "", R.drawable.art_yuan_currency, true),
            PictureOption("u95_s4_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u95_s4_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u95_s4_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u95_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "食物",
        targetPinyin = "shíwù",
        targetTranslation = "Makanan",
        correctAnswer = "Makanan",
        audioToSpeak = "食物",
        pictureOptions = listOf(
            PictureOption("u95_s4_p1_q3_pc1_opt1", "Makanan", "", R.drawable.art_action_eat, true),
            PictureOption("u95_s4_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u95_s4_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u95_s4_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u95_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u95_s4_p1_m3_1", "老虎", "lǎohǔ", "Harimau"),
            MatchPairItem("u95_s4_p1_m3_2", "熊", "xióng", "Beruang"),
            MatchPairItem("u95_s4_p1_m3_3", "食物", "shíwù", "Makanan")
        )
    ),

    Exercise(
        id = "u95_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Harimau",
        sentenceWithBlank = "老虎 (________)",
        targetHanzi = "老虎",
        targetPinyin = "lǎohǔ",
        correctAnswer = "laohu",
        keyboardKeys = listOf("l", "a", "o", "h", "u", "e", "i", "n", "g", "s", "t", "m"),
        audioToSpeak = "老虎"
    ),

    Exercise(
        id = "u95_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Beruang",
        sentenceWithBlank = "熊 (________)",
        targetHanzi = "熊",
        targetPinyin = "xióng",
        correctAnswer = "xiong",
        keyboardKeys = listOf("x", "i", "o", "n", "g", "a", "e", "u", "h", "s", "t", "l"),
        audioToSpeak = "熊"
    ),

    Exercise(
        id = "u95_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "动物园 里 有 老虎。",
        targetPinyin = "Dòngwùyuán lǐ yǒu lǎohǔ.",
        targetTranslation = "Di kebun binatang ada harimau.",
        correctAnswer = "Di kebun binatang ada harimau.",
        audioToSpeak = "动物园里有老虎。",
        options = listOf(
            "Di kebun binatang ada harimau.",
            "Ayah membeli daun teh baru.",
            "Di dalam hutan kecil udaranya sangat segar.",
            "Daun teh jenis ini sangat harum."
        )
    ),

    Exercise(
        id = "u95_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 只 熊 很 可爱。",
        targetPinyin = "Zhè zhī xióng hěn kě'ài.",
        targetTranslation = "Beruang ini sangat lucu.",
        correctAnswer = "Beruang ini sangat lucu.",
        illustrationRes = 0,
        audioToSpeak = "这只熊很可爱。",
        options = listOf(
            "Beruang ini sangat lucu.",
            "Harimau mencari makanan di dalam hutan.",
            "Kita harus memperhatikan kebersihan.",
            "Adik laki-laki berbaring di atas tempat tidur."
        )
    ),

    Exercise(
        id = "u95_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di kebun binatang ada harimau.",
        targetHanzi = "动物园 里 有 老虎。",
        targetPinyin = "Dòngwùyuán lǐ yǒu lǎohǔ.",
        wordChips = listOf("动物园:Dòngwùyuán", "里:lǐ", "有:yǒu", "老虎。:lǎohǔ."),
        correctAnswer = "动物园,里,有,老虎。",
        illustrationRes = 0,
        audioToSpeak = "动物园里有老虎。"
    ),

    Exercise(
        id = "u95_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Beruang ini sangat lucu.",
        targetHanzi = "这 只 熊 很 可爱。",
        targetPinyin = "Zhè zhī xióng hěn kě'ài.",
        wordChips = listOf("很:hěn", "可爱。:kě'ài.", "熊:xióng", "这:Zhè", "只:zhī"),
        correctAnswer = "这,只,熊,很,可爱。",
        audioToSpeak = "这只熊很可爱。"
    )
)

val bab95Stage4Part2Exercises = listOf(
    Exercise(
        id = "u95_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "熊",
        targetPinyin = "xióng",
        targetTranslation = "Beruang",
        correctAnswer = "Beruang",
        audioToSpeak = "熊",
        pictureOptions = listOf(
            PictureOption("u95_s4_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u95_s4_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u95_s4_p2_opt1_1", "Beruang", "", R.drawable.art_yuan_currency, true),
            PictureOption("u95_s4_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u95_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "食物",
        targetPinyin = "shíwù",
        targetTranslation = "Makanan",
        correctAnswer = "Makanan",
        audioToSpeak = "食物",
        pictureOptions = listOf(
            PictureOption("u95_s4_p2_opt2_1", "Makanan", "", R.drawable.art_action_eat, true),
            PictureOption("u95_s4_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u95_s4_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u95_s4_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u95_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "老虎",
        targetPinyin = "lǎohǔ",
        targetTranslation = "Harimau",
        correctAnswer = "Harimau",
        audioToSpeak = "老虎",
        pictureOptions = listOf(
            PictureOption("u95_s4_p2_q3_pc1_opt1", "Harimau", "", R.drawable.art_fam_grandfather, true),
            PictureOption("u95_s4_p2_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u95_s4_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u95_s4_p2_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u95_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u95_s4_p2_m3_1", "老虎", "lǎohǔ", "Harimau"),
            MatchPairItem("u95_s4_p2_m3_2", "熊", "xióng", "Beruang"),
            MatchPairItem("u95_s4_p2_m3_3", "食物", "shíwù", "Makanan")
        )
    ),

    Exercise(
        id = "u95_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Beruang",
        sentenceWithBlank = "熊 (________)",
        targetHanzi = "熊",
        targetPinyin = "xióng",
        correctAnswer = "xiong",
        keyboardKeys = listOf("x", "i", "o", "n", "g", "a", "e", "u", "h", "s", "t", "l"),
        audioToSpeak = "熊"
    ),

    Exercise(
        id = "u95_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Makanan",
        sentenceWithBlank = "食物 (________)",
        targetHanzi = "食物",
        targetPinyin = "shíwù",
        correctAnswer = "shiwu",
        keyboardKeys = listOf("s", "h", "i", "w", "u", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "食物"
    ),

    Exercise(
        id = "u95_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "动物 都 需要 足够 的 食物。",
        targetPinyin = "Dòngwù dōu xūyào zúgòu de shíwù.",
        targetTranslation = "Semua hewan membutuhkan makanan yang cukup.",
        correctAnswer = "Semua hewan membutuhkan makanan yang cukup.",
        audioToSpeak = "动物都需要足够的食物。",
        options = listOf(
            "Semua hewan membutuhkan makanan yang cukup.",
            "Di dalam hutan kecil udaranya sangat segar.",
            "Daun teh jenis ini sangat harum.",
            "Di kebun binatang ada harimau."
        )
    ),

    Exercise(
        id = "u95_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "老虎 在 树林 里 找 食物。",
        targetPinyin = "Lǎohǔ zài shùlín lǐ zhǎo shíwù.",
        targetTranslation = "Harimau mencari makanan di dalam hutan.",
        correctAnswer = "Harimau mencari makanan di dalam hutan.",
        illustrationRes = 0,
        audioToSpeak = "老虎在树林里找食物。",
        options = listOf(
            "Harimau mencari makanan di dalam hutan.",
            "Kita harus memperhatikan kebersihan.",
            "Adik laki-laki berbaring di atas tempat tidur.",
            "Jangan sekali-kali lupa membawa ponsel!"
        )
    ),

    Exercise(
        id = "u95_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua hewan membutuhkan makanan yang cukup.",
        targetHanzi = "动物 都 需要 足够 的 食物。",
        targetPinyin = "Dòngwù dōu xūyào zúgòu de shíwù.",
        wordChips = listOf("都:dōu", "动物:Dòngwù", "足够:zúgòu", "的:de", "需要:xūyào", "食物。:shíwù."),
        correctAnswer = "动物,都,需要,足够,的,食物。",
        illustrationRes = 0,
        audioToSpeak = "动物都需要足够的食物。"
    ),

    Exercise(
        id = "u95_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harimau mencari makanan di dalam hutan.",
        targetHanzi = "老虎 在 树林 里 找 食物。",
        targetPinyin = "Lǎohǔ zài shùlín lǐ zhǎo shíwù.",
        wordChips = listOf("老虎:Lǎohǔ", "里:lǐ", "食物。:shíwù.", "在:zài", "找:zhǎo", "树林:shùlín"),
        correctAnswer = "老虎,在,树林,里,找,食物。",
        audioToSpeak = "老虎在树林里找食物。"
    )
)
