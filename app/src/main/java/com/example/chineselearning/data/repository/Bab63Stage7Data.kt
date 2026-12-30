package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab63Stage7Part1Exercises = listOf(
    Exercise(
        id = "u63_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我很爱我父母。",
        targetPinyin = "Wǒ hěn ài wǒ fùmǔ.",
        targetTranslation = "Saya sangat menyayangi orang tua saya.",
        dialogueSpeakerText = "我也很喜欢！",
        dialogueSpeakerPinyin = "Wǒ yě hěn xǐhuan!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("父母。:fùmǔ.", "我:wǒ", "我:Wǒ", "爱:ài", "很:hěn"),
        correctAnswer = "我,很,爱,我,父母。",
        audioToSpeak = "我很爱我父母。"
    ),
    Exercise(
        id = "u63_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我买一两茶。",
        targetPinyin = "Wǒ mǎi yì liǎng chá.",
        targetTranslation = "Saya membeli 50 gram teh.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("两:liǎng", "一:yì", "买:mǎi", "我:Wǒ", "茶。:chá."),
        correctAnswer = "我,买,一,两,茶。",
        audioToSpeak = "我买一两茶。"
    ),
    Exercise(
        id = "u63_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我很爱我父母。",
        targetPinyin = "Wǒ hěn ài wǒ fùmǔ.",
        targetTranslation = "Saya sangat menyayangi orang tua saya.",
        sentenceWithBlank = "____ 很 爱 我 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:wǒ", "父母。:fùmǔ.", "爱:ài", "很:hěn"),
        correctAnswer = "我,父母。",
        audioToSpeak = "我很爱我父母。"
    ),
    Exercise(
        id = "u63_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我买一两茶。",
        targetPinyin = "Wǒ mǎi yì liǎng chá.",
        targetTranslation = "Saya membeli 50 gram teh.",
        sentenceWithBlank = "____ 买 一 两 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "茶。:chá.", "两:liǎng", "一:yì"),
        correctAnswer = "我,茶。",
        audioToSpeak = "我买一两茶。"
    ),
    Exercise(
        id = "u63_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "父母",
        targetPinyin = "fùmǔ",
        targetTranslation = "Orang tua",
        correctAnswer = "Orang tua",
        audioToSpeak = "父母",
        pictureOptions = listOf(
            PictureOption("u63_s7_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u63_s7_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u63_s7_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u63_s7_p1_opt1_1", "Orang tua", "", R.drawable.art_fam_father, true)
        )
    ),

    Exercise(
        id = "u63_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "两",
        targetPinyin = "liǎng",
        targetTranslation = "Satuan 50 gram (tael)",
        correctAnswer = "Satuan 50 gram (tael)",
        audioToSpeak = "两",
        pictureOptions = listOf(
            PictureOption("u63_s7_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u63_s7_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u63_s7_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u63_s7_p1_opt2_1", "Satuan 50 gram (tael)", "", R.drawable.art_pos_left, true)
        )
    ),

    Exercise(
        id = "u63_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u63_s7_p1_m3_1", "父母", "fùmǔ", "Orang tua"),
            MatchPairItem("u63_s7_p1_m3_2", "两", "liǎng", "Satuan 50 gram (tael)")
        )
    ),

    Exercise(
        id = "u63_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Orang tua",
        sentenceWithBlank = "父母 (________)",
        targetHanzi = "父母",
        targetPinyin = "fùmǔ",
        correctAnswer = "fumu",
        keyboardKeys = listOf("f", "u", "m", "a", "e", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "父母"
    ),

    Exercise(
        id = "u63_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Satuan 50 gram (tael)",
        sentenceWithBlank = "两 (________)",
        targetHanzi = "两",
        targetPinyin = "liǎng",
        correctAnswer = "liang",
        keyboardKeys = listOf("l", "i", "a", "n", "g", "e", "o", "u", "h", "s", "t", "m"),
        audioToSpeak = "两"
    ),

    Exercise(
        id = "u63_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 很 爱 我 父母。",
        targetPinyin = "Wǒ hěn ài wǒ fùmǔ.",
        targetTranslation = "Saya sangat menyayangi orang tua saya.",
        correctAnswer = "Saya sangat menyayangi orang tua saya.",
        audioToSpeak = "我很爱我父母。",
        options = listOf(
            "Saya sangat menyayangi orang tua saya.",
            "Sejak kecil saya ingin menjadi penulis.",
            "Saya menulis buku harian setiap hari.",
            "Tanggal berapa hari ini?"
        )
    ),

    Exercise(
        id = "u63_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 买 一 两 茶。",
        targetPinyin = "Wǒ mǎi yì liǎng chá.",
        targetTranslation = "Saya membeli 50 gram teh.",
        correctAnswer = "Saya membeli 50 gram teh.",
        illustrationRes = 0,
        audioToSpeak = "我买一两茶。",
        options = listOf(
            "Saya membeli 50 gram teh.",
            "Besok saya membalas surat teman lama.",
            "Saya sangat menyayangi orang tua saya.",
            "Akhir pekan saya sering pulang menjenguk orang tua."
        )
    ),

    Exercise(
        id = "u63_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sangat menyayangi orang tua saya.",
        targetHanzi = "我 很 爱 我 父母。",
        targetPinyin = "Wǒ hěn ài wǒ fùmǔ.",
        wordChips = listOf("父母。:fùmǔ.", "我:wǒ", "我:Wǒ", "爱:ài", "很:hěn"),
        correctAnswer = "我,很,爱,我,父母。",
        illustrationRes = 0,
        audioToSpeak = "我很爱我父母。"
    ),

    Exercise(
        id = "u63_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya membeli 50 gram teh.",
        targetHanzi = "我 买 一 两 茶。",
        targetPinyin = "Wǒ mǎi yì liǎng chá.",
        wordChips = listOf("两:liǎng", "一:yì", "买:mǎi", "我:Wǒ", "茶。:chá."),
        correctAnswer = "我,买,一,两,茶。",
        audioToSpeak = "我买一两茶。"
    )
)

val bab63Stage7Part2Exercises = listOf(
    Exercise(
        id = "u63_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "两",
        targetPinyin = "liǎng",
        targetTranslation = "Satuan 50 gram (tael)",
        correctAnswer = "Satuan 50 gram (tael)",
        audioToSpeak = "两",
        pictureOptions = listOf(
            PictureOption("u63_s7_p2_opt1_1", "Satuan 50 gram (tael)", "", R.drawable.art_pos_left, true),
            PictureOption("u63_s7_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u63_s7_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u63_s7_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u63_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "父母",
        targetPinyin = "fùmǔ",
        targetTranslation = "Orang tua",
        correctAnswer = "Orang tua",
        audioToSpeak = "父母",
        pictureOptions = listOf(
            PictureOption("u63_s7_p2_q2_pc1_opt4", "Orang tua", "", R.drawable.art_fam_father, true),
            PictureOption("u63_s7_p2_q2_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u63_s7_p2_q2_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u63_s7_p2_q2_pc1_opt3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u63_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u63_s7_p2_m2_1", "父母", "fùmǔ", "Orang tua"),
            MatchPairItem("u63_s7_p2_m2_2", "两", "liǎng", "Satuan 50 gram (tael)")
        )
    ),

    Exercise(
        id = "u63_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Satuan 50 gram (tael)",
        sentenceWithBlank = "两 (________)",
        targetHanzi = "两",
        targetPinyin = "liǎng",
        correctAnswer = "liang",
        keyboardKeys = listOf("l", "i", "a", "n", "g", "e", "o", "u", "h", "s", "t", "m"),
        audioToSpeak = "两"
    ),

    Exercise(
        id = "u63_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 我 常常 回家 看 父母。",
        targetPinyin = "Zhōumò wǒ chángcháng huíjiā kàn fùmǔ.",
        targetTranslation = "Akhir pekan saya sering pulang menjenguk orang tua.",
        correctAnswer = "Akhir pekan saya sering pulang menjenguk orang tua.",
        audioToSpeak = "周末我常常回家看父母。",
        options = listOf(
            "Akhir pekan saya sering pulang menjenguk orang tua.",
            "Saya menulis buku harian setiap hari.",
            "Tanggal berapa hari ini?",
            "Kehidupan kita semakin baik."
        )
    ),

    Exercise(
        id = "u63_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 给 我 二 两 饺子。",
        targetPinyin = "Qǐng gěi wǒ èr liǎng jiǎozi.",
        targetTranslation = "Tolong beri saya 100 gram pangsit.",
        correctAnswer = "Tolong beri saya 100 gram pangsit.",
        illustrationRes = 0,
        audioToSpeak = "请给我二两饺子。",
        options = listOf(
            "Tolong beri saya 100 gram pangsit.",
            "Saya sangat menyayangi orang tua saya.",
            "Saya membeli 50 gram teh.",
            "Akhir pekan saya sering pulang menjenguk orang tua."
        )
    ),

    Exercise(
        id = "u63_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan saya sering pulang menjenguk orang tua.",
        targetHanzi = "周末 我 常常 回家 看 父母。",
        targetPinyin = "Zhōumò wǒ chángcháng huíjiā kàn fùmǔ.",
        wordChips = listOf("回家:huíjiā", "看:kàn", "常常:chángcháng", "我:wǒ", "周末:Zhōumò", "父母。:fùmǔ."),
        correctAnswer = "周末,我,常常,回家,看,父母。",
        illustrationRes = 0,
        audioToSpeak = "周末我常常回家看父母。"
    ),

    Exercise(
        id = "u63_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong beri saya 100 gram pangsit.",
        targetHanzi = "请 给 我 二 两 饺子。",
        targetPinyin = "Qǐng gěi wǒ èr liǎng jiǎozi.",
        wordChips = listOf("两:liǎng", "给:gěi", "请:Qǐng", "二:èr", "饺子。:jiǎozi.", "我:wǒ"),
        correctAnswer = "请,给,我,二,两,饺子。",
        audioToSpeak = "请给我二两饺子。"
    )
)
