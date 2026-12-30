package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab177Stage6Part1Exercises = listOf(
    Exercise(
        id = "u177_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我对花粉过敏。",
        targetPinyin = "Wǒ duì huāfěn guòmǐn.",
        targetTranslation = "Saya alergi terhadap serbuk sari.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("对:duì", "过敏。:guòmǐn.", "花粉:huāfěn", "我:Wǒ"),
        correctAnswer = "我,对,花粉,过敏。",
        audioToSpeak = "我对花粉过敏。"
    ),
    Exercise(
        id = "u177_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这瓶牛奶过期了。",
        targetPinyin = "Zhè píng niúnǎi guòqī le.",
        targetTranslation = "Susu botol ini sudah kedaluwarsa.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("过期:guòqī", "牛奶:niúnǎi", "瓶:píng", "这:Zhè", "了。:le."),
        correctAnswer = "这,瓶,牛奶,过期,了。",
        audioToSpeak = "这瓶牛奶过期了。"
    ),
    Exercise(
        id = "u177_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我对花粉过敏。",
        targetPinyin = "Wǒ duì huāfěn guòmǐn.",
        targetTranslation = "Saya alergi terhadap serbuk sari.",
        sentenceWithBlank = "____ 对 花粉 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "过敏。:guòmǐn.", "对:duì", "花粉:huāfěn"),
        correctAnswer = "我,过敏。",
        audioToSpeak = "我对花粉过敏。"
    ),
    Exercise(
        id = "u177_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这瓶牛奶过期了。",
        targetPinyin = "Zhè píng niúnǎi guòqī le.",
        targetTranslation = "Susu botol ini sudah kedaluwarsa.",
        sentenceWithBlank = "____ 瓶 牛奶 过期 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "了。:le.", "过期:guòqī", "牛奶:niúnǎi"),
        correctAnswer = "这,了。",
        audioToSpeak = "这瓶牛奶过期了。"
    ),
    Exercise(
        id = "u177_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "过敏",
        targetPinyin = "guòmǐn",
        targetTranslation = "alergi",
        correctAnswer = "alergi",
        audioToSpeak = "过敏",
        pictureOptions = listOf(
            PictureOption("u177_s6_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u177_s6_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u177_s6_p1_opt1_1", "alergi", "", R.drawable.art_calendar_clock, true),
            PictureOption("u177_s6_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u177_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "过期",
        targetPinyin = "guòqī",
        targetTranslation = "kedaluwarsa",
        correctAnswer = "kedaluwarsa",
        audioToSpeak = "过期",
        pictureOptions = listOf(
            PictureOption("u177_s6_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u177_s6_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u177_s6_p1_opt2_1", "kedaluwarsa", "", R.drawable.art_calendar_clock, true),
            PictureOption("u177_s6_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u177_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "过于",
        targetPinyin = "guòyú",
        targetTranslation = "terlalu, berlebihan",
        correctAnswer = "terlalu, berlebihan",
        audioToSpeak = "过于",
        pictureOptions = listOf(
            PictureOption("u177_s6_p1_q3_pc1_opt2", "terlalu, berlebihan", "", R.drawable.art_med_healthy, true),
            PictureOption("u177_s6_p1_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u177_s6_p1_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u177_s6_p1_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u177_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u177_s6_p1_m3_1", "过敏", "guòmǐn", "alergi"),
            MatchPairItem("u177_s6_p1_m3_2", "过期", "guòqī", "kedaluwarsa"),
            MatchPairItem("u177_s6_p1_m3_3", "过于", "guòyú", "terlalu, berlebihan")
        )
    ),

    Exercise(
        id = "u177_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "alergi",
        sentenceWithBlank = "过敏 (________)",
        targetHanzi = "过敏",
        targetPinyin = "guòmǐn",
        correctAnswer = "guomin",
        keyboardKeys = listOf("g", "u", "o", "m", "i", "n", "a", "e", "h", "s", "t", "l"),
        audioToSpeak = "过敏"
    ),

    Exercise(
        id = "u177_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kedaluwarsa",
        sentenceWithBlank = "过期 (________)",
        targetHanzi = "过期",
        targetPinyin = "guòqī",
        correctAnswer = "guoqi",
        keyboardKeys = listOf("g", "u", "o", "q", "i", "a", "e", "n", "h", "s", "t", "l"),
        audioToSpeak = "过期"
    ),

    Exercise(
        id = "u177_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 对 花粉 过敏。",
        targetPinyin = "Wǒ duì huāfěn guòmǐn.",
        targetTranslation = "Saya alergi terhadap serbuk sari.",
        correctAnswer = "Saya alergi terhadap serbuk sari.",
        audioToSpeak = "我对花粉过敏。",
        options = listOf(
            "Saya alergi terhadap serbuk sari.",
            "Sekolah melaksanakan kegiatan baru.",
            "Pabrik ini khusus mengolah buah-buahan.",
            "Mereka sedang mengembangkan sebuah ponsel baru."
        )
    ),

    Exercise(
        id = "u177_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 瓶 牛奶 过期 了。",
        targetPinyin = "Zhè píng niúnǎi guòqī le.",
        targetTranslation = "Susu botol ini sudah kedaluwarsa.",
        correctAnswer = "Susu botol ini sudah kedaluwarsa.",
        illustrationRes = 0,
        audioToSpeak = "这瓶牛奶过期了。",
        options = listOf(
            "Susu botol ini sudah kedaluwarsa.",
            "Saya alergi terhadap serbuk sari.",
            "Kamu jangan terlalu khawatir tentang hal ini.",
            "Makanan yang kedaluwarsa tidak boleh dimakan lagi."
        )
    ),

    Exercise(
        id = "u177_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya alergi terhadap serbuk sari.",
        targetHanzi = "我 对 花粉 过敏。",
        targetPinyin = "Wǒ duì huāfěn guòmǐn.",
        wordChips = listOf("对:duì", "过敏。:guòmǐn.", "花粉:huāfěn", "我:Wǒ"),
        correctAnswer = "我,对,花粉,过敏。",
        illustrationRes = 0,
        audioToSpeak = "我对花粉过敏。"
    ),

    Exercise(
        id = "u177_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Susu botol ini sudah kedaluwarsa.",
        targetHanzi = "这 瓶 牛奶 过期 了。",
        targetPinyin = "Zhè píng niúnǎi guòqī le.",
        wordChips = listOf("过期:guòqī", "牛奶:niúnǎi", "瓶:píng", "这:Zhè", "了。:le."),
        correctAnswer = "这,瓶,牛奶,过期,了。",
        audioToSpeak = "这瓶牛奶过期了。"
    )
)

val bab177Stage6Part2Exercises = listOf(
    Exercise(
        id = "u177_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "过期",
        targetPinyin = "guòqī",
        targetTranslation = "kedaluwarsa",
        correctAnswer = "kedaluwarsa",
        audioToSpeak = "过期",
        pictureOptions = listOf(
            PictureOption("u177_s6_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u177_s6_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u177_s6_p2_opt1_1", "kedaluwarsa", "", R.drawable.art_calendar_clock, true),
            PictureOption("u177_s6_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u177_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "过于",
        targetPinyin = "guòyú",
        targetTranslation = "terlalu, berlebihan",
        correctAnswer = "terlalu, berlebihan",
        audioToSpeak = "过于",
        pictureOptions = listOf(
            PictureOption("u177_s6_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u177_s6_p2_opt2_1", "terlalu, berlebihan", "", R.drawable.art_med_healthy, true),
            PictureOption("u177_s6_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u177_s6_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u177_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "过敏",
        targetPinyin = "guòmǐn",
        targetTranslation = "alergi",
        correctAnswer = "alergi",
        audioToSpeak = "过敏",
        pictureOptions = listOf(
            PictureOption("u177_s6_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u177_s6_p2_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u177_s6_p2_q3_pc1_opt2", "alergi", "", R.drawable.art_calendar_clock, true),
            PictureOption("u177_s6_p2_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u177_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u177_s6_p2_m3_1", "过敏", "guòmǐn", "alergi"),
            MatchPairItem("u177_s6_p2_m3_2", "过期", "guòqī", "kedaluwarsa"),
            MatchPairItem("u177_s6_p2_m3_3", "过于", "guòyú", "terlalu, berlebihan")
        )
    ),

    Exercise(
        id = "u177_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kedaluwarsa",
        sentenceWithBlank = "过期 (________)",
        targetHanzi = "过期",
        targetPinyin = "guòqī",
        correctAnswer = "guoqi",
        keyboardKeys = listOf("g", "u", "o", "q", "i", "a", "e", "n", "h", "s", "t", "l"),
        audioToSpeak = "过期"
    ),

    Exercise(
        id = "u177_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terlalu, berlebihan",
        sentenceWithBlank = "过于 (________)",
        targetHanzi = "过于",
        targetPinyin = "guòyú",
        correctAnswer = "guoyu",
        keyboardKeys = listOf("g", "u", "o", "y", "a", "e", "i", "n", "h", "s", "t", "l"),
        audioToSpeak = "过于"
    ),

    Exercise(
        id = "u177_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你不 要 过于 担心 这 事。",
        targetPinyin = "Nǐbù yào guòyú dānxīn zhè shì.",
        targetTranslation = "Kamu jangan terlalu khawatir tentang hal ini.",
        correctAnswer = "Kamu jangan terlalu khawatir tentang hal ini.",
        audioToSpeak = "你不要过于担心这事。",
        options = listOf(
            "Kamu jangan terlalu khawatir tentang hal ini.",
            "Pabrik ini khusus mengolah buah-buahan.",
            "Mereka sedang mengembangkan sebuah ponsel baru.",
            "Transportasi di sini sangat maju."
        )
    ),

    Exercise(
        id = "u177_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "过期 的 食物 不能 再 吃了。",
        targetPinyin = "Guòqī de shíwù bùnéng zài chīle.",
        targetTranslation = "Makanan yang kedaluwarsa tidak boleh dimakan lagi.",
        correctAnswer = "Makanan yang kedaluwarsa tidak boleh dimakan lagi.",
        illustrationRes = 0,
        audioToSpeak = "过期的食物不能再吃了。",
        options = listOf(
            "Makanan yang kedaluwarsa tidak boleh dimakan lagi.",
            "Susu botol ini sudah kedaluwarsa.",
            "Kamu jangan terlalu khawatir tentang hal ini.",
            "Saya ingin mengganti dengan ponsel baru."
        )
    ),

    Exercise(
        id = "u177_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamu jangan terlalu khawatir tentang hal ini.",
        targetHanzi = "你不 要 过于 担心 这 事。",
        targetPinyin = "Nǐbù yào guòyú dānxīn zhè shì.",
        wordChips = listOf("要:yào", "担心:dānxīn", "事。:shì.", "你不:Nǐbù", "过于:guòyú", "这:zhè"),
        correctAnswer = "你不,要,过于,担心,这,事。",
        illustrationRes = 0,
        audioToSpeak = "你不要过于担心这事。"
    ),

    Exercise(
        id = "u177_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Makanan yang kedaluwarsa tidak boleh dimakan lagi.",
        targetHanzi = "过期 的 食物 不能 再 吃了。",
        targetPinyin = "Guòqī de shíwù bùnéng zài chīle.",
        wordChips = listOf("不能:bùnéng", "的:de", "再:zài", "吃了。:chīle.", "食物:shíwù", "过期:Guòqī"),
        correctAnswer = "过期,的,食物,不能,再,吃了。",
        audioToSpeak = "过期的食物不能再吃了。"
    )
)
