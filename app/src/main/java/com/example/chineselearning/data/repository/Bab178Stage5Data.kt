package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab178Stage5Part1Exercises = listOf(
    Exercise(
        id = "u178_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这道题目很难。",
        targetPinyin = "Zhè dào tímù hěn nán.",
        targetTranslation = "Soal ini sangat sulit.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这:Zhè", "题目:tímù", "难。:nán.", "道:dào", "很:hěn"),
        correctAnswer = "这,道,题目,很,难。",
        audioToSpeak = "这道题目很难。"
    ),
    Exercise(
        id = "u178_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "妈妈劝我早点睡。",
        targetPinyin = "Māma quàn wǒ zǎodiǎn shuì.",
        targetTranslation = "Ibu menasihati saya agar tidur lebih awal.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("早点:zǎodiǎn", "劝:quàn", "睡。:shuì.", "妈妈:Māma", "我:wǒ"),
        correctAnswer = "妈妈,劝,我,早点,睡。",
        audioToSpeak = "妈妈劝我早点睡。"
    ),
    Exercise(
        id = "u178_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这道题目很难。",
        targetPinyin = "Zhè dào tímù hěn nán.",
        targetTranslation = "Soal ini sangat sulit.",
        sentenceWithBlank = "____ 道 题目 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "难。:nán.", "题目:tímù", "道:dào"),
        correctAnswer = "这,难。",
        audioToSpeak = "这道题目很难。"
    ),
    Exercise(
        id = "u178_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "妈妈劝我早点睡。",
        targetPinyin = "Māma quàn wǒ zǎodiǎn shuì.",
        targetTranslation = "Ibu menasihati saya agar tidur lebih awal.",
        sentenceWithBlank = "____ 劝 我 早点 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("妈妈:Māma", "睡。:shuì.", "早点:zǎodiǎn", "劝:quàn"),
        correctAnswer = "妈妈,睡。",
        audioToSpeak = "妈妈劝我早点睡。"
    ),
    Exercise(
        id = "u178_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "事件",
        targetPinyin = "shìjiàn",
        targetTranslation = "peristiwa, kejadian",
        correctAnswer = "peristiwa, kejadian",
        audioToSpeak = "事件",
        pictureOptions = listOf(
            PictureOption("u178_s5_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u178_s5_p1_opt1_1", "peristiwa, kejadian", "", R.drawable.art_cal_today, true),
            PictureOption("u178_s5_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u178_s5_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u178_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "题目",
        targetPinyin = "tímù",
        targetTranslation = "judul, topik, soal",
        correctAnswer = "judul, topik, soal",
        audioToSpeak = "题目",
        pictureOptions = listOf(
            PictureOption("u178_s5_p1_opt2_1", "judul, topik, soal", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u178_s5_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u178_s5_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u178_s5_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u178_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "劝",
        targetPinyin = "quàn",
        targetTranslation = "menasihati, membujuk",
        correctAnswer = "menasihati, membujuk",
        audioToSpeak = "劝",
        pictureOptions = listOf(
            PictureOption("u178_s5_p1_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u178_s5_p1_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u178_s5_p1_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u178_s5_p1_q3_pc1_opt2", "menasihati, membujuk", "", R.drawable.art_food_rice, true)
        )
    ),
    Exercise(
        id = "u178_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u178_s5_p1_m3_1", "事件", "shìjiàn", "peristiwa, kejadian"),
            MatchPairItem("u178_s5_p1_m3_2", "题目", "tímù", "judul, topik, soal"),
            MatchPairItem("u178_s5_p1_m3_3", "劝", "quàn", "menasihati, membujuk")
        )
    ),

    Exercise(
        id = "u178_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "peristiwa, kejadian",
        sentenceWithBlank = "事件 (________)",
        targetHanzi = "事件",
        targetPinyin = "shìjiàn",
        correctAnswer = "shijian",
        keyboardKeys = listOf("s", "h", "i", "j", "a", "n", "e", "o", "u", "g", "t", "l"),
        audioToSpeak = "事件"
    ),

    Exercise(
        id = "u178_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "judul, topik, soal",
        sentenceWithBlank = "题目 (________)",
        targetHanzi = "题目",
        targetPinyin = "tímù",
        correctAnswer = "timu",
        keyboardKeys = listOf("t", "i", "m", "u", "a", "e", "o", "n", "g", "h", "s", "l"),
        audioToSpeak = "题目"
    ),

    Exercise(
        id = "u178_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 道 题目 很 难。",
        targetPinyin = "Zhè dào tímù hěn nán.",
        targetTranslation = "Soal ini sangat sulit.",
        correctAnswer = "Soal ini sangat sulit.",
        audioToSpeak = "这道题目很难。",
        options = listOf(
            "Soal ini sangat sulit.",
            "Pandangan kita terhadap hal ini sepenuhnya sama.",
            "Sekolah mendirikan program beasiswa.",
            "Kegunaan ponsel ini sangat banyak."
        )
    ),

    Exercise(
        id = "u178_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "妈妈 劝 我 早点 睡。",
        targetPinyin = "Māma quàn wǒ zǎodiǎn shuì.",
        targetTranslation = "Ibu menasihati saya agar tidur lebih awal.",
        correctAnswer = "Ibu menasihati saya agar tidur lebih awal.",
        illustrationRes = 0,
        audioToSpeak = "妈妈劝我早点睡。",
        options = listOf(
            "Ibu menasihati saya agar tidur lebih awal.",
            "Peristiwa itu menarik perhatian semua orang.",
            "Temannya menasihatinya agar jangan terlalu lelah.",
            "Foto ini sangat buram."
        )
    ),

    Exercise(
        id = "u178_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Soal ini sangat sulit.",
        targetHanzi = "这 道 题目 很 难。",
        targetPinyin = "Zhè dào tímù hěn nán.",
        wordChips = listOf("这:Zhè", "题目:tímù", "难。:nán.", "道:dào", "很:hěn"),
        correctAnswer = "这,道,题目,很,难。",
        illustrationRes = 0,
        audioToSpeak = "这道题目很难。"
    ),

    Exercise(
        id = "u178_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ibu menasihati saya agar tidur lebih awal.",
        targetHanzi = "妈妈 劝 我 早点 睡。",
        targetPinyin = "Māma quàn wǒ zǎodiǎn shuì.",
        wordChips = listOf("早点:zǎodiǎn", "劝:quàn", "睡。:shuì.", "妈妈:Māma", "我:wǒ"),
        correctAnswer = "妈妈,劝,我,早点,睡。",
        audioToSpeak = "妈妈劝我早点睡。"
    )
)

val bab178Stage5Part2Exercises = listOf(
    Exercise(
        id = "u178_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "题目",
        targetPinyin = "tímù",
        targetTranslation = "judul, topik, soal",
        correctAnswer = "judul, topik, soal",
        audioToSpeak = "题目",
        pictureOptions = listOf(
            PictureOption("u178_s5_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u178_s5_p2_opt1_1", "judul, topik, soal", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u178_s5_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u178_s5_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u178_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "劝",
        targetPinyin = "quàn",
        targetTranslation = "menasihati, membujuk",
        correctAnswer = "menasihati, membujuk",
        audioToSpeak = "劝",
        pictureOptions = listOf(
            PictureOption("u178_s5_p2_opt2_1", "menasihati, membujuk", "", R.drawable.art_food_rice, true),
            PictureOption("u178_s5_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u178_s5_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u178_s5_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u178_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "事件",
        targetPinyin = "shìjiàn",
        targetTranslation = "peristiwa, kejadian",
        correctAnswer = "peristiwa, kejadian",
        audioToSpeak = "事件",
        pictureOptions = listOf(
            PictureOption("u178_s5_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u178_s5_p2_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u178_s5_p2_q3_pc1_opt4", "peristiwa, kejadian", "", R.drawable.art_cal_today, true),
            PictureOption("u178_s5_p2_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u178_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u178_s5_p2_m3_1", "事件", "shìjiàn", "peristiwa, kejadian"),
            MatchPairItem("u178_s5_p2_m3_2", "题目", "tímù", "judul, topik, soal"),
            MatchPairItem("u178_s5_p2_m3_3", "劝", "quàn", "menasihati, membujuk")
        )
    ),

    Exercise(
        id = "u178_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "judul, topik, soal",
        sentenceWithBlank = "题目 (________)",
        targetHanzi = "题目",
        targetPinyin = "tímù",
        correctAnswer = "timu",
        keyboardKeys = listOf("t", "i", "m", "u", "a", "e", "o", "n", "g", "h", "s", "l"),
        audioToSpeak = "题目"
    ),

    Exercise(
        id = "u178_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menasihati, membujuk",
        sentenceWithBlank = "劝 (________)",
        targetHanzi = "劝",
        targetPinyin = "quàn",
        correctAnswer = "quan",
        keyboardKeys = listOf("q", "u", "a", "n", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "劝"
    ),

    Exercise(
        id = "u178_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那 次 事件 引起 大家 注意。",
        targetPinyin = "Nà cì shìjiàn yǐnqǐ dàjiā zhùyì.",
        targetTranslation = "Peristiwa itu menarik perhatian semua orang.",
        correctAnswer = "Peristiwa itu menarik perhatian semua orang.",
        audioToSpeak = "那次事件引起大家注意。",
        options = listOf(
            "Peristiwa itu menarik perhatian semua orang.",
            "Sekolah mendirikan program beasiswa.",
            "Kegunaan ponsel ini sangat banyak.",
            "Silakan atur kata sandi barumu terlebih dahulu."
        )
    ),

    Exercise(
        id = "u178_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "朋友 劝 他不 要 太 累。",
        targetPinyin = "Péngyou quàn tābù yào tài lèi.",
        targetTranslation = "Temannya menasihatinya agar jangan terlalu lelah.",
        correctAnswer = "Temannya menasihatinya agar jangan terlalu lelah.",
        illustrationRes = 0,
        audioToSpeak = "朋友劝他不要太累。",
        options = listOf(
            "Temannya menasihatinya agar jangan terlalu lelah.",
            "Peristiwa itu menarik perhatian semua orang.",
            "Foto ini sangat buram.",
            "Ia seperti anak kecil."
        )
    ),

    Exercise(
        id = "u178_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Peristiwa itu menarik perhatian semua orang.",
        targetHanzi = "那 次 事件 引起 大家 注意。",
        targetPinyin = "Nà cì shìjiàn yǐnqǐ dàjiā zhùyì.",
        wordChips = listOf("注意。:zhùyì.", "事件:shìjiàn", "引起:yǐnqǐ", "次:cì", "大家:dàjiā", "那:Nà"),
        correctAnswer = "那,次,事件,引起,大家,注意。",
        illustrationRes = 0,
        audioToSpeak = "那次事件引起大家注意。"
    ),

    Exercise(
        id = "u178_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Temannya menasihatinya agar jangan terlalu lelah.",
        targetHanzi = "朋友 劝 他不 要 太 累。",
        targetPinyin = "Péngyou quàn tābù yào tài lèi.",
        wordChips = listOf("劝:quàn", "要:yào", "累。:lèi.", "太:tài", "朋友:Péngyou", "他不:tābù"),
        correctAnswer = "朋友,劝,他不,要,太,累。",
        audioToSpeak = "朋友劝他不要太累。"
    )
)
