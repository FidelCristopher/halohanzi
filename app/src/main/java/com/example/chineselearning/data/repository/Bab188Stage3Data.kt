package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab188Stage3Part1Exercises = listOf(
    Exercise(
        id = "u188_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "失败一次千万别灰心",
        targetPinyin = "Shībài yí cì qiānwàn bié huīxīn",
        targetTranslation = "Gagal sekali jangan sampai patah semangat.",
        dialogueSpeakerText = "哪怕遇到困境也不要绝望",
        dialogueSpeakerPinyin = "Nǎpà yùdào kùnjìng yě búyào juéwàng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("失败:Shībài", "一:yí", "别:bié", "灰心:huīxīn", "次:cì", "千万:qiānwàn"),
        correctAnswer = "失败,一,次,千万,别,灰心",
        audioToSpeak = "失败一次千万别灰心"
    ),
    Exercise(
        id = "u188_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "哪怕遇到困境也不要绝望",
        targetPinyin = "Nǎpà yùdào kùnjìng yě búyào juéwàng",
        targetTranslation = "Meskipun menghadapi kesulitan jangan pernah putus asa.",
        dialogueSpeakerText = "失败一次千万别灰心",
        dialogueSpeakerPinyin = "Shībài yí cì qiānwàn bié huīxīn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("不要:búyào", "困境:kùnjìng", "绝望:juéwàng", "也:yě", "遇到:yùdào", "哪怕:Nǎpà"),
        correctAnswer = "哪怕,遇到,困境,也,不要,绝望",
        audioToSpeak = "哪怕遇到困境也不要绝望"
    ),
    Exercise(
        id = "u188_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "失败一次千万别灰心",
        targetPinyin = "Shībài yí cì qiānwàn bié huīxīn",
        targetTranslation = "Gagal sekali jangan sampai patah semangat.",
        sentenceWithBlank = "____ 一 次 千万 别 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("失败:Shībài", "灰心:huīxīn", "一:yí", "别:bié"),
        correctAnswer = "失败,灰心",
        audioToSpeak = "失败一次千万别灰心"
    ),
    Exercise(
        id = "u188_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "哪怕遇到困境也不要绝望",
        targetPinyin = "Nǎpà yùdào kùnjìng yě búyào juéwàng",
        targetTranslation = "Meskipun menghadapi kesulitan jangan pernah putus asa.",
        sentenceWithBlank = "____ 遇到 困境 也 不要 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("哪怕:Nǎpà", "绝望:juéwàng", "不要:búyào", "困境:kùnjìng"),
        correctAnswer = "哪怕,绝望",
        audioToSpeak = "哪怕遇到困境也不要绝望"
    ),
    Exercise(
        id = "u188_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "灰心",
        targetPinyin = "huīxīn",
        targetTranslation = "patah semangat",
        correctAnswer = "patah semangat",
        audioToSpeak = "灰心",
        pictureOptions = listOf(
            PictureOption("u188_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u188_s3_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u188_s3_p1_opt1_1", "patah semangat", "", R.drawable.art_mod_wrong, true),
            PictureOption("u188_s3_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u188_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "绝望",
        targetPinyin = "juéwàng",
        targetTranslation = "putus asa",
        correctAnswer = "putus asa",
        audioToSpeak = "绝望",
        pictureOptions = listOf(
            PictureOption("u188_s3_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u188_s3_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u188_s3_p1_opt2_1", "putus asa", "", R.drawable.art_mod_wrong, true),
            PictureOption("u188_s3_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u188_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "恐惧",
        targetPinyin = "kǒngjù",
        targetTranslation = "ketakutan / rasa takut",
        correctAnswer = "ketakutan / rasa takut",
        audioToSpeak = "恐惧",
        pictureOptions = listOf(
            PictureOption("u188_s3_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u188_s3_p1_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u188_s3_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u188_s3_p1_q3_pc1_opt3", "ketakutan / rasa takut", "", R.drawable.art_mod_wrong, true)
        )
    ),
    Exercise(
        id = "u188_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u188_s3_p1_m3_1", "灰心", "huīxīn", "patah semangat"),
            MatchPairItem("u188_s3_p1_m3_2", "绝望", "juéwàng", "putus asa"),
            MatchPairItem("u188_s3_p1_m3_3", "恐惧", "kǒngjù", "ketakutan / rasa takut")
        )
    ),

    Exercise(
        id = "u188_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "patah semangat",
        sentenceWithBlank = "灰心 (________)",
        targetHanzi = "灰心",
        targetPinyin = "huīxīn",
        correctAnswer = "huixin",
        keyboardKeys = listOf("h", "u", "i", "x", "n", "a", "e", "o", "g", "s", "t", "l"),
        audioToSpeak = "灰心"
    ),

    Exercise(
        id = "u188_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "putus asa",
        sentenceWithBlank = "绝望 (________)",
        targetHanzi = "绝望",
        targetPinyin = "juéwàng",
        correctAnswer = "juewang",
        keyboardKeys = listOf("j", "u", "e", "w", "a", "n", "g", "i", "o", "h", "s", "t"),
        audioToSpeak = "绝望"
    ),

    Exercise(
        id = "u188_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "失败 一 次 千万 别 灰心",
        targetPinyin = "Shībài yí cì qiānwàn bié huīxīn",
        targetTranslation = "Gagal sekali jangan sampai patah semangat.",
        correctAnswer = "Gagal sekali jangan sampai patah semangat.",
        audioToSpeak = "失败一次千万别灰心",
        options = listOf(
            "Gagal sekali jangan sampai patah semangat.",
            "Baru tiba di kota asing pasti terasa kesepian.",
            "Meskipun menghadapi kesulitan jangan pernah putus asa.",
            "Dia berusaha mengatasi ketakutannya pada gelap."
        )
    ),

    Exercise(
        id = "u188_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "哪怕 遇到 困境 也 不要 绝望",
        targetPinyin = "Nǎpà yùdào kùnjìng yě búyào juéwàng",
        targetTranslation = "Meskipun menghadapi kesulitan jangan pernah putus asa.",
        correctAnswer = "Meskipun menghadapi kesulitan jangan pernah putus asa.",
        illustrationRes = 0,
        audioToSpeak = "哪怕遇到困境也不要绝望",
        options = listOf(
            "Meskipun menghadapi kesulitan jangan pernah putus asa.",
            "Masalah insomnia sudah lama mengganggunya.",
            "Guru dengan sabar menjawab keraguan saya.",
            "Pekerjaan berulang ini agak membosankan."
        )
    ),

    Exercise(
        id = "u188_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Gagal sekali jangan sampai patah semangat.",
        targetHanzi = "失败 一 次 千万 别 灰心",
        targetPinyin = "Shībài yí cì qiānwàn bié huīxīn",
        wordChips = listOf("失败:Shībài", "一:yí", "别:bié", "灰心:huīxīn", "次:cì", "千万:qiānwàn"),
        correctAnswer = "失败,一,次,千万,别,灰心",
        illustrationRes = 0,
        audioToSpeak = "失败一次千万别灰心"
    ),

    Exercise(
        id = "u188_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Meskipun menghadapi kesulitan jangan pernah putus asa.",
        targetHanzi = "哪怕 遇到 困境 也 不要 绝望",
        targetPinyin = "Nǎpà yùdào kùnjìng yě búyào juéwàng",
        wordChips = listOf("不要:búyào", "困境:kùnjìng", "绝望:juéwàng", "也:yě", "遇到:yùdào", "哪怕:Nǎpà"),
        correctAnswer = "哪怕,遇到,困境,也,不要,绝望",
        audioToSpeak = "哪怕遇到困境也不要绝望"
    )
)

val bab188Stage3Part2Exercises = listOf(
    Exercise(
        id = "u188_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "绝望",
        targetPinyin = "juéwàng",
        targetTranslation = "putus asa",
        correctAnswer = "putus asa",
        audioToSpeak = "绝望",
        pictureOptions = listOf(
            PictureOption("u188_s3_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u188_s3_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u188_s3_p2_opt1_1", "putus asa", "", R.drawable.art_mod_wrong, true),
            PictureOption("u188_s3_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u188_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "恐惧",
        targetPinyin = "kǒngjù",
        targetTranslation = "ketakutan / rasa takut",
        correctAnswer = "ketakutan / rasa takut",
        audioToSpeak = "恐惧",
        pictureOptions = listOf(
            PictureOption("u188_s3_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u188_s3_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u188_s3_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u188_s3_p2_opt2_1", "ketakutan / rasa takut", "", R.drawable.art_mod_wrong, true)
        )
    ),

    Exercise(
        id = "u188_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "灰心",
        targetPinyin = "huīxīn",
        targetTranslation = "patah semangat",
        correctAnswer = "patah semangat",
        audioToSpeak = "灰心",
        pictureOptions = listOf(
            PictureOption("u188_s3_p2_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u188_s3_p2_q3_pc1_opt4", "patah semangat", "", R.drawable.art_mod_wrong, true),
            PictureOption("u188_s3_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u188_s3_p2_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u188_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u188_s3_p2_m3_1", "灰心", "huīxīn", "patah semangat"),
            MatchPairItem("u188_s3_p2_m3_2", "绝望", "juéwàng", "putus asa"),
            MatchPairItem("u188_s3_p2_m3_3", "恐惧", "kǒngjù", "ketakutan / rasa takut")
        )
    ),

    Exercise(
        id = "u188_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "putus asa",
        sentenceWithBlank = "绝望 (________)",
        targetHanzi = "绝望",
        targetPinyin = "juéwàng",
        correctAnswer = "juewang",
        keyboardKeys = listOf("j", "u", "e", "w", "a", "n", "g", "i", "o", "h", "s", "t"),
        audioToSpeak = "绝望"
    ),

    Exercise(
        id = "u188_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ketakutan / rasa takut",
        sentenceWithBlank = "恐惧 (________)",
        targetHanzi = "恐惧",
        targetPinyin = "kǒngjù",
        correctAnswer = "kongju",
        keyboardKeys = listOf("k", "o", "n", "g", "j", "u", "a", "e", "i", "h", "s", "t"),
        audioToSpeak = "恐惧"
    ),

    Exercise(
        id = "u188_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 努力 克服 对 黑暗 的 恐惧",
        targetPinyin = "Tā nǔlì kèfú duì hēi’àn de kǒngjù",
        targetTranslation = "Dia berusaha mengatasi ketakutannya pada gelap.",
        correctAnswer = "Dia berusaha mengatasi ketakutannya pada gelap.",
        audioToSpeak = "她努力克服对黑暗的恐惧",
        options = listOf(
            "Dia berusaha mengatasi ketakutannya pada gelap.",
            "Gagal sekali jangan sampai patah semangat.",
            "Meskipun menghadapi kesulitan jangan pernah putus asa.",
            "Jangan berkecil hati, lain kali pasti lebih baik."
        )
    ),

    Exercise(
        id = "u188_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "别 灰心 下 次 一定 会 更 好",
        targetPinyin = "Bié huīxīn xià cì yídìng huì gèng hǎo",
        targetTranslation = "Jangan berkecil hati, lain kali pasti lebih baik.",
        correctAnswer = "Jangan berkecil hati, lain kali pasti lebih baik.",
        illustrationRes = 0,
        audioToSpeak = "别灰心下次一定会更好",
        options = listOf(
            "Jangan berkecil hati, lain kali pasti lebih baik.",
            "Guru dengan sabar menjawab keraguan saya.",
            "Pekerjaan berulang ini agak membosankan.",
            "Dia menatapku dengan wajah penuh kebingungan."
        )
    ),

    Exercise(
        id = "u188_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia berusaha mengatasi ketakutannya pada gelap.",
        targetHanzi = "她 努力 克服 对 黑暗 的 恐惧",
        targetPinyin = "Tā nǔlì kèfú duì hēi’àn de kǒngjù",
        wordChips = listOf("的:de", "恐惧:kǒngjù", "对:duì", "克服:kèfú", "努力:nǔlì", "黑暗:hēi’àn", "她:Tā"),
        correctAnswer = "她,努力,克服,对,黑暗,的,恐惧",
        illustrationRes = 0,
        audioToSpeak = "她努力克服对黑暗的恐惧"
    ),

    Exercise(
        id = "u188_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan berkecil hati, lain kali pasti lebih baik.",
        targetHanzi = "别 灰心 下 次 一定 会 更 好",
        targetPinyin = "Bié huīxīn xià cì yídìng huì gèng hǎo",
        wordChips = listOf("次:cì", "一定:yídìng", "好:hǎo", "别:Bié", "更:gèng", "下:xià", "灰心:huīxīn", "会:huì"),
        correctAnswer = "别,灰心,下,次,一定,会,更,好",
        audioToSpeak = "别灰心下次一定会更好"
    )
)
