package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab100Stage2Part1Exercises = listOf(
    Exercise(
        id = "u100_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是普通朋友。",
        targetPinyin = "Zhè shì pǔtōng péngyou.",
        targetTranslation = "Ini hanya teman biasa.",
        dialogueSpeakerText = "很高兴认识你！",
        dialogueSpeakerPinyin = "Hěn gāoxìng rènshi nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这:Zhè", "普通:pǔtōng", "朋友。:péngyou.", "是:shì"),
        correctAnswer = "这,是,普通,朋友。",
        audioToSpeak = "这是普通朋友。"
    ),
    Exercise(
        id = "u100_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里有什么特点？",
        targetPinyin = "Zhèlǐ yǒu shénme tèdiǎn?",
        targetTranslation = "Apa ciri khas tempat ini?",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这里:Zhèlǐ", "特点？:tèdiǎn?", "什么:shénme", "有:yǒu"),
        correctAnswer = "这里,有,什么,特点？",
        audioToSpeak = "这里有什么特点？"
    ),
    Exercise(
        id = "u100_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是普通朋友。",
        targetPinyin = "Zhè shì pǔtōng péngyou.",
        targetTranslation = "Ini hanya teman biasa.",
        sentenceWithBlank = "____ 是 普通 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "朋友。:péngyou.", "普通:pǔtōng", "是:shì"),
        correctAnswer = "这,朋友。",
        audioToSpeak = "这是普通朋友。"
    ),
    Exercise(
        id = "u100_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里有什么特点？",
        targetPinyin = "Zhèlǐ yǒu shénme tèdiǎn?",
        targetTranslation = "Apa ciri khas tempat ini?",
        sentenceWithBlank = "____ 有 什么 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "特点？:tèdiǎn?", "什么:shénme", "有:yǒu"),
        correctAnswer = "这里,特点？",
        audioToSpeak = "这里有什么特点？"
    ),
    Exercise(
        id = "u100_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "区别",
        targetPinyin = "qūbié",
        targetTranslation = "Perbedaan / membedakan",
        correctAnswer = "Perbedaan / membedakan",
        audioToSpeak = "区别",
        pictureOptions = listOf(
            PictureOption("u100_s2_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u100_s2_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u100_s2_p1_opt1_1", "Perbedaan / membedakan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u100_s2_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u100_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "特点",
        targetPinyin = "tèdiǎn",
        targetTranslation = "Ciri khas / karakteristik",
        correctAnswer = "Ciri khas / karakteristik",
        audioToSpeak = "特点",
        pictureOptions = listOf(
            PictureOption("u100_s2_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u100_s2_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u100_s2_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u100_s2_p1_opt2_1", "Ciri khas / karakteristik", "", R.drawable.art_time_clock, true)
        )
    ),

    Exercise(
        id = "u100_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "普通",
        targetPinyin = "pǔtōng",
        targetTranslation = "Biasa / umum",
        correctAnswer = "Biasa / umum",
        audioToSpeak = "普通",
        pictureOptions = listOf(
            PictureOption("u100_s2_p1_q3_pc1_opt3", "Biasa / umum", "", R.drawable.art_work_clipboard, true),
            PictureOption("u100_s2_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u100_s2_p1_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u100_s2_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u100_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u100_s2_p1_m3_1", "区别", "qūbié", "Perbedaan / membedakan"),
            MatchPairItem("u100_s2_p1_m3_2", "特点", "tèdiǎn", "Ciri khas / karakteristik"),
            MatchPairItem("u100_s2_p1_m3_3", "普通", "pǔtōng", "Biasa / umum")
        )
    ),

    Exercise(
        id = "u100_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Perbedaan / membedakan",
        sentenceWithBlank = "区别 (________)",
        targetHanzi = "区别",
        targetPinyin = "qūbié",
        correctAnswer = "qubie",
        keyboardKeys = listOf("q", "u", "b", "i", "e", "a", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "区别"
    ),

    Exercise(
        id = "u100_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ciri khas / karakteristik",
        sentenceWithBlank = "特点 (________)",
        targetHanzi = "特点",
        targetPinyin = "tèdiǎn",
        correctAnswer = "tedian",
        keyboardKeys = listOf("t", "e", "d", "i", "a", "n", "o", "u", "g", "h", "s", "l"),
        audioToSpeak = "特点"
    ),

    Exercise(
        id = "u100_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 是 普通 朋友。",
        targetPinyin = "Zhè shì pǔtōng péngyou.",
        targetTranslation = "Ini hanya teman biasa.",
        correctAnswer = "Ini hanya teman biasa.",
        audioToSpeak = "这是普通朋友。",
        options = listOf(
            "Ini hanya teman biasa.",
            "Apa perbedaan antara kedua kata ini?",
            "Meskipun biasa saja, tetapi sangat enak dipakai.",
            "Dia adalah siswa yang unggul."
        )
    ),

    Exercise(
        id = "u100_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这里 有 什么 特点？",
        targetPinyin = "Zhèlǐ yǒu shénme tèdiǎn?",
        targetTranslation = "Apa ciri khas tempat ini?",
        correctAnswer = "Apa ciri khas tempat ini?",
        illustrationRes = 0,
        audioToSpeak = "这里有什么特点？",
        options = listOf(
            "Apa ciri khas tempat ini?",
            "Tas ini sungguh sepadan harganya!",
            "Setiap orang memiliki kelebihannya masing-masing.",
            "Buku ini sangat bagus, sepadan dengan harganya."
        )
    ),

    Exercise(
        id = "u100_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini hanya teman biasa.",
        targetHanzi = "这 是 普通 朋友。",
        targetPinyin = "Zhè shì pǔtōng péngyou.",
        wordChips = listOf("这:Zhè", "普通:pǔtōng", "朋友。:péngyou.", "是:shì"),
        correctAnswer = "这,是,普通,朋友。",
        illustrationRes = 0,
        audioToSpeak = "这是普通朋友。"
    ),

    Exercise(
        id = "u100_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Apa ciri khas tempat ini?",
        targetHanzi = "这里 有 什么 特点？",
        targetPinyin = "Zhèlǐ yǒu shénme tèdiǎn?",
        wordChips = listOf("这里:Zhèlǐ", "特点？:tèdiǎn?", "什么:shénme", "有:yǒu"),
        correctAnswer = "这里,有,什么,特点？",
        audioToSpeak = "这里有什么特点？"
    )
)

val bab100Stage2Part2Exercises = listOf(
    Exercise(
        id = "u100_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "特点",
        targetPinyin = "tèdiǎn",
        targetTranslation = "Ciri khas / karakteristik",
        correctAnswer = "Ciri khas / karakteristik",
        audioToSpeak = "特点",
        pictureOptions = listOf(
            PictureOption("u100_s2_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u100_s2_p2_opt1_1", "Ciri khas / karakteristik", "", R.drawable.art_time_clock, true),
            PictureOption("u100_s2_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u100_s2_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u100_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "普通",
        targetPinyin = "pǔtōng",
        targetTranslation = "Biasa / umum",
        correctAnswer = "Biasa / umum",
        audioToSpeak = "普通",
        pictureOptions = listOf(
            PictureOption("u100_s2_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u100_s2_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u100_s2_p2_opt2_1", "Biasa / umum", "", R.drawable.art_work_clipboard, true),
            PictureOption("u100_s2_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u100_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "区别",
        targetPinyin = "qūbié",
        targetTranslation = "Perbedaan / membedakan",
        correctAnswer = "Perbedaan / membedakan",
        audioToSpeak = "区别",
        pictureOptions = listOf(
            PictureOption("u100_s2_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u100_s2_p2_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u100_s2_p2_q3_pc1_opt4", "Perbedaan / membedakan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u100_s2_p2_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u100_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u100_s2_p2_m3_1", "区别", "qūbié", "Perbedaan / membedakan"),
            MatchPairItem("u100_s2_p2_m3_2", "特点", "tèdiǎn", "Ciri khas / karakteristik"),
            MatchPairItem("u100_s2_p2_m3_3", "普通", "pǔtōng", "Biasa / umum")
        )
    ),

    Exercise(
        id = "u100_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ciri khas / karakteristik",
        sentenceWithBlank = "特点 (________)",
        targetHanzi = "特点",
        targetPinyin = "tèdiǎn",
        correctAnswer = "tedian",
        keyboardKeys = listOf("t", "e", "d", "i", "a", "n", "o", "u", "g", "h", "s", "l"),
        audioToSpeak = "特点"
    ),

    Exercise(
        id = "u100_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Biasa / umum",
        sentenceWithBlank = "普通 (________)",
        targetHanzi = "普通",
        targetPinyin = "pǔtōng",
        correctAnswer = "putong",
        keyboardKeys = listOf("p", "u", "t", "o", "n", "g", "a", "e", "i", "h", "s", "l"),
        audioToSpeak = "普通"
    ),

    Exercise(
        id = "u100_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这两个 词 有 什么 区别？",
        targetPinyin = "Zhèliǎnggè cí yǒu shénme qūbié?",
        targetTranslation = "Apa perbedaan antara kedua kata ini?",
        correctAnswer = "Apa perbedaan antara kedua kata ini?",
        audioToSpeak = "这两个词有什么区别？",
        options = listOf(
            "Apa perbedaan antara kedua kata ini?",
            "Meskipun biasa saja, tetapi sangat enak dipakai.",
            "Dia adalah siswa yang unggul.",
            "Tas ini sungguh sepadan harganya!"
        )
    ),

    Exercise(
        id = "u100_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "虽然 很 普通， 但是 很 好用。",
        targetPinyin = "Suīrán hěn pǔtōng, dànshì hěn hǎoyòng.",
        targetTranslation = "Meskipun biasa saja, tetapi sangat enak dipakai.",
        correctAnswer = "Meskipun biasa saja, tetapi sangat enak dipakai.",
        illustrationRes = 0,
        audioToSpeak = "虽然很普通，但是很好用。",
        options = listOf(
            "Meskipun biasa saja, tetapi sangat enak dipakai.",
            "Setiap orang memiliki kelebihannya masing-masing.",
            "Buku ini sangat bagus, sepadan dengan harganya.",
            "Koper ini sangat berat."
        )
    ),

    Exercise(
        id = "u100_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Apa perbedaan antara kedua kata ini?",
        targetHanzi = "这两个 词 有 什么 区别？",
        targetPinyin = "Zhèliǎnggè cí yǒu shénme qūbié?",
        wordChips = listOf("词:cí", "这两个:Zhèliǎnggè", "区别？:qūbié?", "有:yǒu", "什么:shénme"),
        correctAnswer = "这两个,词,有,什么,区别？",
        illustrationRes = 0,
        audioToSpeak = "这两个词有什么区别？"
    ),

    Exercise(
        id = "u100_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Meskipun biasa saja, tetapi sangat enak dipakai.",
        targetHanzi = "虽然 很 普通， 但是 很 好用。",
        targetPinyin = "Suīrán hěn pǔtōng, dànshì hěn hǎoyòng.",
        wordChips = listOf("但是:dànshì", "普通，:pǔtōng,", "很:hěn", "很:hěn", "虽然:Suīrán", "好用。:hǎoyòng."),
        correctAnswer = "虽然,很,普通，,但是,很,好用。",
        audioToSpeak = "虽然很普通，但是很好用。"
    )
)
