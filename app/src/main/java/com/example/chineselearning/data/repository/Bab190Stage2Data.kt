package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab190Stage2Part1Exercises = listOf(
    Exercise(
        id = "u190_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这瓶蜂蜜味道很纯",
        targetPinyin = "Zhè píng fēngmì wèidào hěn chún",
        targetTranslation = "Rasa madu botol ini sangat murni.",
        dialogueSpeakerText = "她的想法很单纯没有坏心",
        dialogueSpeakerPinyin = "Tā de xiǎngfǎ hěn dānchún méiyǒu huàixīn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这:Zhè", "纯:chún", "瓶:píng", "很:hěn", "味道:wèidào", "蜂蜜:fēngmì"),
        correctAnswer = "这,瓶,蜂蜜,味道,很,纯",
        audioToSpeak = "这瓶蜂蜜味道很纯"
    ),
    Exercise(
        id = "u190_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她的想法很单纯没有坏心",
        targetPinyin = "Tā de xiǎngfǎ hěn dānchún méiyǒu huàixīn",
        targetTranslation = "Pikirannya sangat polos tidak ada niat buruk.",
        dialogueSpeakerText = "这瓶蜂蜜味道很纯",
        dialogueSpeakerPinyin = "Zhè píng fēngmì wèidào hěn chún",
        dialogueBlankIsFirst = false,
        wordChips = listOf("的:de", "没有:méiyǒu", "她:Tā", "想法:xiǎngfǎ", "很:hěn", "单纯:dānchún", "坏心:huàixīn"),
        correctAnswer = "她,的,想法,很,单纯,没有,坏心",
        audioToSpeak = "她的想法很单纯没有坏心"
    ),
    Exercise(
        id = "u190_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这瓶蜂蜜味道很纯",
        targetPinyin = "Zhè píng fēngmì wèidào hěn chún",
        targetTranslation = "Rasa madu botol ini sangat murni.",
        sentenceWithBlank = "____ 瓶 蜂蜜 味道 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "纯:chún", "瓶:píng", "很:hěn"),
        correctAnswer = "这,纯",
        audioToSpeak = "这瓶蜂蜜味道很纯"
    ),
    Exercise(
        id = "u190_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她的想法很单纯没有坏心",
        targetPinyin = "Tā de xiǎngfǎ hěn dānchún méiyǒu huàixīn",
        targetTranslation = "Pikirannya sangat polos tidak ada niat buruk.",
        sentenceWithBlank = "____ 的 想法 很 单纯 没有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "坏心:huàixīn", "的:de", "没有:méiyǒu"),
        correctAnswer = "她,坏心",
        audioToSpeak = "她的想法很单纯没有坏心"
    ),
    Exercise(
        id = "u190_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "纯",
        targetPinyin = "chún",
        targetTranslation = "murni / asli",
        correctAnswer = "murni / asli",
        audioToSpeak = "纯",
        pictureOptions = listOf(
            PictureOption("u190_s2_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u190_s2_p1_opt1_1", "murni / asli", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u190_s2_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u190_s2_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u190_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "单纯",
        targetPinyin = "dānchún",
        targetTranslation = "polos / sederhana",
        correctAnswer = "polos / sederhana",
        audioToSpeak = "单纯",
        pictureOptions = listOf(
            PictureOption("u190_s2_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u190_s2_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u190_s2_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u190_s2_p1_opt2_1", "polos / sederhana", "", R.drawable.art_edu_notebook, true)
        )
    ),

    Exercise(
        id = "u190_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "天真",
        targetPinyin = "tiānzhēn",
        targetTranslation = "polos / lugu",
        correctAnswer = "polos / lugu",
        audioToSpeak = "天真",
        pictureOptions = listOf(
            PictureOption("u190_s2_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u190_s2_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u190_s2_p1_q3_pc1_opt4", "polos / lugu", "", R.drawable.art_child_girl, true),
            PictureOption("u190_s2_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u190_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u190_s2_p1_m3_1", "纯", "chún", "murni / asli"),
            MatchPairItem("u190_s2_p1_m3_2", "单纯", "dānchún", "polos / sederhana"),
            MatchPairItem("u190_s2_p1_m3_3", "天真", "tiānzhēn", "polos / lugu")
        )
    ),

    Exercise(
        id = "u190_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "murni / asli",
        sentenceWithBlank = "纯 (________)",
        targetHanzi = "纯",
        targetPinyin = "chún",
        correctAnswer = "chun",
        keyboardKeys = listOf("c", "h", "u", "n", "a", "e", "i", "o", "g", "s", "t", "l"),
        audioToSpeak = "纯"
    ),

    Exercise(
        id = "u190_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "polos / sederhana",
        sentenceWithBlank = "单纯 (________)",
        targetHanzi = "单纯",
        targetPinyin = "dānchún",
        correctAnswer = "danchun",
        keyboardKeys = listOf("d", "a", "n", "c", "h", "u", "e", "i", "o", "g", "s", "t"),
        audioToSpeak = "单纯"
    ),

    Exercise(
        id = "u190_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 瓶 蜂蜜 味道 很 纯",
        targetPinyin = "Zhè píng fēngmì wèidào hěn chún",
        targetTranslation = "Rasa madu botol ini sangat murni.",
        correctAnswer = "Rasa madu botol ini sangat murni.",
        audioToSpeak = "这瓶蜂蜜味道很纯",
        options = listOf(
            "Rasa madu botol ini sangat murni.",
            "Senyuman anak-anak betapa polosnya.",
            "Persahabatan di antara mereka sangat tulus dan sederhana.",
            "Dia terhadap teman selalu sangat dermawan."
        )
    ),

    Exercise(
        id = "u190_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 的 想法 很 单纯 没有 坏心",
        targetPinyin = "Tā de xiǎngfǎ hěn dānchún méiyǒu huàixīn",
        targetTranslation = "Pikirannya sangat polos tidak ada niat buruk.",
        correctAnswer = "Pikirannya sangat polos tidak ada niat buruk.",
        illustrationRes = 0,
        audioToSpeak = "她的想法很单纯没有坏心",
        options = listOf(
            "Pikirannya sangat polos tidak ada niat buruk.",
            "Adik laki-laki sangat mengidolakan ilmuwan itu.",
            "Keahlian medis dokter ini sangat piawai.",
            "Cara bicara dan sikapnya sangat luwes."
        )
    ),

    Exercise(
        id = "u190_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rasa madu botol ini sangat murni.",
        targetHanzi = "这 瓶 蜂蜜 味道 很 纯",
        targetPinyin = "Zhè píng fēngmì wèidào hěn chún",
        wordChips = listOf("这:Zhè", "纯:chún", "瓶:píng", "很:hěn", "味道:wèidào", "蜂蜜:fēngmì"),
        correctAnswer = "这,瓶,蜂蜜,味道,很,纯",
        illustrationRes = 0,
        audioToSpeak = "这瓶蜂蜜味道很纯"
    ),

    Exercise(
        id = "u190_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pikirannya sangat polos tidak ada niat buruk.",
        targetHanzi = "她 的 想法 很 单纯 没有 坏心",
        targetPinyin = "Tā de xiǎngfǎ hěn dānchún méiyǒu huàixīn",
        wordChips = listOf("的:de", "没有:méiyǒu", "她:Tā", "想法:xiǎngfǎ", "很:hěn", "单纯:dānchún", "坏心:huàixīn"),
        correctAnswer = "她,的,想法,很,单纯,没有,坏心",
        audioToSpeak = "她的想法很单纯没有坏心"
    )
)

val bab190Stage2Part2Exercises = listOf(
    Exercise(
        id = "u190_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "单纯",
        targetPinyin = "dānchún",
        targetTranslation = "polos / sederhana",
        correctAnswer = "polos / sederhana",
        audioToSpeak = "单纯",
        pictureOptions = listOf(
            PictureOption("u190_s2_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u190_s2_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u190_s2_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u190_s2_p2_opt1_1", "polos / sederhana", "", R.drawable.art_edu_notebook, true)
        )
    ),

    Exercise(
        id = "u190_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "天真",
        targetPinyin = "tiānzhēn",
        targetTranslation = "polos / lugu",
        correctAnswer = "polos / lugu",
        audioToSpeak = "天真",
        pictureOptions = listOf(
            PictureOption("u190_s2_p2_opt2_1", "polos / lugu", "", R.drawable.art_child_girl, true),
            PictureOption("u190_s2_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u190_s2_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u190_s2_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u190_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "纯",
        targetPinyin = "chún",
        targetTranslation = "murni / asli",
        correctAnswer = "murni / asli",
        audioToSpeak = "纯",
        pictureOptions = listOf(
            PictureOption("u190_s2_p2_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u190_s2_p2_q3_pc1_opt3", "murni / asli", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u190_s2_p2_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u190_s2_p2_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u190_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u190_s2_p2_m3_1", "纯", "chún", "murni / asli"),
            MatchPairItem("u190_s2_p2_m3_2", "单纯", "dānchún", "polos / sederhana"),
            MatchPairItem("u190_s2_p2_m3_3", "天真", "tiānzhēn", "polos / lugu")
        )
    ),

    Exercise(
        id = "u190_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "polos / sederhana",
        sentenceWithBlank = "单纯 (________)",
        targetHanzi = "单纯",
        targetPinyin = "dānchún",
        correctAnswer = "danchun",
        keyboardKeys = listOf("d", "a", "n", "c", "h", "u", "e", "i", "o", "g", "s", "t"),
        audioToSpeak = "单纯"
    ),

    Exercise(
        id = "u190_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "polos / lugu",
        sentenceWithBlank = "天真 (________)",
        targetHanzi = "天真",
        targetPinyin = "tiānzhēn",
        correctAnswer = "tianzhen",
        keyboardKeys = listOf("t", "i", "a", "n", "z", "h", "e", "o", "u", "g", "s", "l"),
        audioToSpeak = "天真"
    ),

    Exercise(
        id = "u190_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "孩子 们 的 笑容 多么 天真",
        targetPinyin = "Háizi men de xiàoróng duōme tiānzhēn",
        targetTranslation = "Senyuman anak-anak betapa polosnya.",
        correctAnswer = "Senyuman anak-anak betapa polosnya.",
        audioToSpeak = "孩子们的笑容多么天真",
        options = listOf(
            "Senyuman anak-anak betapa polosnya.",
            "Persahabatan di antara mereka sangat tulus dan sederhana.",
            "Dia terhadap teman selalu sangat dermawan.",
            "Adik laki-laki sangat mengidolakan ilmuwan itu."
        )
    ),

    Exercise(
        id = "u190_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他们 之间 的 友谊 非常 单纯",
        targetPinyin = "Tāmen zhījiān de yǒuyì fēicháng dānchún",
        targetTranslation = "Persahabatan di antara mereka sangat tulus dan sederhana.",
        correctAnswer = "Persahabatan di antara mereka sangat tulus dan sederhana.",
        illustrationRes = 0,
        audioToSpeak = "他们之间的友谊非常单纯",
        options = listOf(
            "Persahabatan di antara mereka sangat tulus dan sederhana.",
            "Keahlian medis dokter ini sangat piawai.",
            "Cara bicara dan sikapnya sangat luwes.",
            "Dia dengan hati-hati mengelap gitar kesayangannya."
        )
    ),

    Exercise(
        id = "u190_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Senyuman anak-anak betapa polosnya.",
        targetHanzi = "孩子 们 的 笑容 多么 天真",
        targetPinyin = "Háizi men de xiàoróng duōme tiānzhēn",
        wordChips = listOf("多么:duōme", "们:men", "的:de", "天真:tiānzhēn", "孩子:Háizi", "笑容:xiàoróng"),
        correctAnswer = "孩子,们,的,笑容,多么,天真",
        illustrationRes = 0,
        audioToSpeak = "孩子们的笑容多么天真"
    ),

    Exercise(
        id = "u190_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Persahabatan di antara mereka sangat tulus dan sederhana.",
        targetHanzi = "他们 之间 的 友谊 非常 单纯",
        targetPinyin = "Tāmen zhījiān de yǒuyì fēicháng dānchún",
        wordChips = listOf("之间:zhījiān", "的:de", "他们:Tāmen", "非常:fēicháng", "单纯:dānchún", "友谊:yǒuyì"),
        correctAnswer = "他们,之间,的,友谊,非常,单纯",
        audioToSpeak = "他们之间的友谊非常单纯"
    )
)
