package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab178Stage1Part1Exercises = listOf(
    Exercise(
        id = "u178_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大雨导致堵车了。",
        targetPinyin = "Dàyǔ dǎozhì dǔchē le.",
        targetTranslation = "Hujan deras menyebabkan kemacetan.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("导致:dǎozhì", "了。:le.", "堵车:dǔchē", "大雨:Dàyǔ"),
        correctAnswer = "大雨,导致,堵车,了。",
        audioToSpeak = "大雨导致堵车了。"
    ),
    Exercise(
        id = "u178_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这样后果很严重。",
        targetPinyin = "Zhè yàng hòuguǒ hěn yánzhòng.",
        targetTranslation = "Kalau begini akibatnya sangat serius.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("后果:hòuguǒ", "样:yàng", "很:hěn", "这:Zhè", "严重。:yánzhòng."),
        correctAnswer = "这,样,后果,很,严重。",
        audioToSpeak = "这样后果很严重。"
    ),
    Exercise(
        id = "u178_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大雨导致堵车了。",
        targetPinyin = "Dàyǔ dǎozhì dǔchē le.",
        targetTranslation = "Hujan deras menyebabkan kemacetan.",
        sentenceWithBlank = "____ 导致 堵车 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大雨:Dàyǔ", "了。:le.", "导致:dǎozhì", "堵车:dǔchē"),
        correctAnswer = "大雨,了。",
        audioToSpeak = "大雨导致堵车了。"
    ),
    Exercise(
        id = "u178_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这样后果很严重。",
        targetPinyin = "Zhè yàng hòuguǒ hěn yánzhòng.",
        targetTranslation = "Kalau begini akibatnya sangat serius.",
        sentenceWithBlank = "____ 样 后果 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "严重。:yánzhòng.", "后果:hòuguǒ", "样:yàng"),
        correctAnswer = "这,严重。",
        audioToSpeak = "这样后果很严重。"
    ),
    Exercise(
        id = "u178_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "导致",
        targetPinyin = "dǎozhì",
        targetTranslation = "menyebabkan, mengakibatkan",
        correctAnswer = "menyebabkan, mengakibatkan",
        audioToSpeak = "导致",
        pictureOptions = listOf(
            PictureOption("u178_s1_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u178_s1_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u178_s1_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u178_s1_p1_opt1_1", "menyebabkan, mengakibatkan", "", R.drawable.art_edu_classroom, true)
        )
    ),

    Exercise(
        id = "u178_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "使得",
        targetPinyin = "shǐde",
        targetTranslation = "membuat, menyebabkan",
        correctAnswer = "membuat, menyebabkan",
        audioToSpeak = "使得",
        pictureOptions = listOf(
            PictureOption("u178_s1_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u178_s1_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u178_s1_p1_opt2_1", "membuat, menyebabkan", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u178_s1_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u178_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "后果",
        targetPinyin = "hòuguǒ",
        targetTranslation = "konsekuensi, akibat",
        correctAnswer = "konsekuensi, akibat",
        audioToSpeak = "后果",
        pictureOptions = listOf(
            PictureOption("u178_s1_p1_q3_pc1_opt2", "konsekuensi, akibat", "", R.drawable.art_eval_trophy, true),
            PictureOption("u178_s1_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u178_s1_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u178_s1_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u178_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u178_s1_p1_m3_1", "导致", "dǎozhì", "menyebabkan, mengakibatkan"),
            MatchPairItem("u178_s1_p1_m3_2", "使得", "shǐde", "membuat, menyebabkan"),
            MatchPairItem("u178_s1_p1_m3_3", "后果", "hòuguǒ", "konsekuensi, akibat")
        )
    ),

    Exercise(
        id = "u178_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyebabkan, mengakibatkan",
        sentenceWithBlank = "导致 (________)",
        targetHanzi = "导致",
        targetPinyin = "dǎozhì",
        correctAnswer = "daozhi",
        keyboardKeys = listOf("d", "a", "o", "z", "h", "i", "e", "u", "n", "g", "s", "t"),
        audioToSpeak = "导致"
    ),

    Exercise(
        id = "u178_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membuat, menyebabkan",
        sentenceWithBlank = "使得 (________)",
        targetHanzi = "使得",
        targetPinyin = "shǐde",
        correctAnswer = "shide",
        keyboardKeys = listOf("s", "h", "i", "d", "e", "a", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "使得"
    ),

    Exercise(
        id = "u178_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大雨 导致 堵车 了。",
        targetPinyin = "Dàyǔ dǎozhì dǔchē le.",
        targetTranslation = "Hujan deras menyebabkan kemacetan.",
        correctAnswer = "Hujan deras menyebabkan kemacetan.",
        audioToSpeak = "大雨导致堵车了。",
        options = listOf(
            "Hujan deras menyebabkan kemacetan.",
            "Kamu punya alasan apa?",
            "Waktu adalah faktor penting.",
            "Ia berlatih setiap hari sehingga kemajuannya sangat cepat."
        )
    ),

    Exercise(
        id = "u178_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 样 后果 很 严重。",
        targetPinyin = "Zhè yàng hòuguǒ hěn yánzhòng.",
        targetTranslation = "Kalau begini akibatnya sangat serius.",
        correctAnswer = "Kalau begini akibatnya sangat serius.",
        illustrationRes = 0,
        audioToSpeak = "这样后果很严重。",
        options = listOf(
            "Kalau begini akibatnya sangat serius.",
            "Ia berlatih setiap hari sehingga kemajuannya sangat cepat.",
            "Alasan ini terdengar sangat masuk akal.",
            "Pendapat semua orang sangat sejalan."
        )
    ),

    Exercise(
        id = "u178_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hujan deras menyebabkan kemacetan.",
        targetHanzi = "大雨 导致 堵车 了。",
        targetPinyin = "Dàyǔ dǎozhì dǔchē le.",
        wordChips = listOf("导致:dǎozhì", "了。:le.", "堵车:dǔchē", "大雨:Dàyǔ"),
        correctAnswer = "大雨,导致,堵车,了。",
        illustrationRes = 0,
        audioToSpeak = "大雨导致堵车了。"
    ),

    Exercise(
        id = "u178_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kalau begini akibatnya sangat serius.",
        targetHanzi = "这 样 后果 很 严重。",
        targetPinyin = "Zhè yàng hòuguǒ hěn yánzhòng.",
        wordChips = listOf("后果:hòuguǒ", "样:yàng", "很:hěn", "这:Zhè", "严重。:yánzhòng."),
        correctAnswer = "这,样,后果,很,严重。",
        audioToSpeak = "这样后果很严重。"
    )
)

val bab178Stage1Part2Exercises = listOf(
    Exercise(
        id = "u178_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "使得",
        targetPinyin = "shǐde",
        targetTranslation = "membuat, menyebabkan",
        correctAnswer = "membuat, menyebabkan",
        audioToSpeak = "使得",
        pictureOptions = listOf(
            PictureOption("u178_s1_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u178_s1_p2_opt1_1", "membuat, menyebabkan", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u178_s1_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u178_s1_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u178_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "后果",
        targetPinyin = "hòuguǒ",
        targetTranslation = "konsekuensi, akibat",
        correctAnswer = "konsekuensi, akibat",
        audioToSpeak = "后果",
        pictureOptions = listOf(
            PictureOption("u178_s1_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u178_s1_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u178_s1_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u178_s1_p2_opt2_1", "konsekuensi, akibat", "", R.drawable.art_eval_trophy, true)
        )
    ),

    Exercise(
        id = "u178_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "导致",
        targetPinyin = "dǎozhì",
        targetTranslation = "menyebabkan, mengakibatkan",
        correctAnswer = "menyebabkan, mengakibatkan",
        audioToSpeak = "导致",
        pictureOptions = listOf(
            PictureOption("u178_s1_p2_q3_pc1_opt3", "menyebabkan, mengakibatkan", "", R.drawable.art_edu_classroom, true),
            PictureOption("u178_s1_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u178_s1_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u178_s1_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u178_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u178_s1_p2_m3_1", "导致", "dǎozhì", "menyebabkan, mengakibatkan"),
            MatchPairItem("u178_s1_p2_m3_2", "使得", "shǐde", "membuat, menyebabkan"),
            MatchPairItem("u178_s1_p2_m3_3", "后果", "hòuguǒ", "konsekuensi, akibat")
        )
    ),

    Exercise(
        id = "u178_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membuat, menyebabkan",
        sentenceWithBlank = "使得 (________)",
        targetHanzi = "使得",
        targetPinyin = "shǐde",
        correctAnswer = "shide",
        keyboardKeys = listOf("s", "h", "i", "d", "e", "a", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "使得"
    ),

    Exercise(
        id = "u178_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "konsekuensi, akibat",
        sentenceWithBlank = "后果 (________)",
        targetHanzi = "后果",
        targetPinyin = "hòuguǒ",
        correctAnswer = "houguo",
        keyboardKeys = listOf("h", "o", "u", "g", "a", "e", "i", "n", "s", "t", "l", "m"),
        audioToSpeak = "后果"
    ),

    Exercise(
        id = "u178_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "好 天气 使得 大家 都 很高兴。",
        targetPinyin = "Hǎo tiānqì shǐde dàjiā dōu hěngāoxìng.",
        targetTranslation = "Cuaca bagus membuat semua orang sangat senang.",
        correctAnswer = "Cuaca bagus membuat semua orang sangat senang.",
        audioToSpeak = "好天气使得大家都很高兴。",
        options = listOf(
            "Cuaca bagus membuat semua orang sangat senang.",
            "Waktu adalah faktor penting.",
            "Ia berlatih setiap hari sehingga kemajuannya sangat cepat.",
            "Alasan ini terdengar sangat masuk akal."
        )
    ),

    Exercise(
        id = "u178_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "做事 以前 要 想 清楚 后果。",
        targetPinyin = "Zuòshì yǐqián yào xiǎng qīngchu hòuguǒ.",
        targetTranslation = "Sebelum bertindak harus memikirkan akibatnya dengan jelas.",
        correctAnswer = "Sebelum bertindak harus memikirkan akibatnya dengan jelas.",
        illustrationRes = 0,
        audioToSpeak = "做事以前要想清楚后果。",
        options = listOf(
            "Sebelum bertindak harus memikirkan akibatnya dengan jelas.",
            "Alasan ini terdengar sangat masuk akal.",
            "Pendapat semua orang sangat sejalan.",
            "Hingga kini saya masih mengingatnya."
        )
    ),

    Exercise(
        id = "u178_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cuaca bagus membuat semua orang sangat senang.",
        targetHanzi = "好 天气 使得 大家 都 很高兴。",
        targetPinyin = "Hǎo tiānqì shǐde dàjiā dōu hěngāoxìng.",
        wordChips = listOf("天气:tiānqì", "好:Hǎo", "大家:dàjiā", "使得:shǐde", "都:dōu", "很高兴。:hěngāoxìng."),
        correctAnswer = "好,天气,使得,大家,都,很高兴。",
        illustrationRes = 0,
        audioToSpeak = "好天气使得大家都很高兴。"
    ),

    Exercise(
        id = "u178_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum bertindak harus memikirkan akibatnya dengan jelas.",
        targetHanzi = "做事 以前 要 想 清楚 后果。",
        targetPinyin = "Zuòshì yǐqián yào xiǎng qīngchu hòuguǒ.",
        wordChips = listOf("后果。:hòuguǒ.", "清楚:qīngchu", "要:yào", "想:xiǎng", "做事:Zuòshì", "以前:yǐqián"),
        correctAnswer = "做事,以前,要,想,清楚,后果。",
        audioToSpeak = "做事以前要想清楚后果。"
    )
)
