package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab167Stage7Part1Exercises = listOf(
    Exercise(
        id = "u167_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请输入你的名字。",
        targetPinyin = "Qǐng shūrù nǐ de míngzi.",
        targetTranslation = "Silakan masukkan nama kamu.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("请:Qǐng", "输入:shūrù", "的:de", "名字。:míngzi.", "你:nǐ"),
        correctAnswer = "请,输入,你,的,名字。",
        audioToSpeak = "请输入你的名字。"
    ),
    Exercise(
        id = "u167_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他们在运东西。",
        targetPinyin = "Tāmen zài yùn dōngxi.",
        targetTranslation = "Mereka sedang mengangkut barang.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("他们:Tāmen", "在:zài", "东西。:dōngxi.", "运:yùn"),
        correctAnswer = "他们,在,运,东西。",
        audioToSpeak = "他们在运东西。"
    ),
    Exercise(
        id = "u167_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请输入你的名字。",
        targetPinyin = "Qǐng shūrù nǐ de míngzi.",
        targetTranslation = "Silakan masukkan nama kamu.",
        sentenceWithBlank = "____ 输入 你 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "名字。:míngzi.", "输入:shūrù", "的:de"),
        correctAnswer = "请,名字。",
        audioToSpeak = "请输入你的名字。"
    ),
    Exercise(
        id = "u167_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他们在运东西。",
        targetPinyin = "Tāmen zài yùn dōngxi.",
        targetTranslation = "Mereka sedang mengangkut barang.",
        sentenceWithBlank = "____ 在 运 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他们:Tāmen", "东西。:dōngxi.", "在:zài", "运:yùn"),
        correctAnswer = "他们,东西。",
        audioToSpeak = "他们在运东西。"
    ),
    Exercise(
        id = "u167_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运",
        targetPinyin = "yùn",
        targetTranslation = "Mengangkut",
        correctAnswer = "Mengangkut",
        audioToSpeak = "运",
        pictureOptions = listOf(
            PictureOption("u167_s7_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u167_s7_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u167_s7_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u167_s7_p1_opt1_1", "Mengangkut", "", R.drawable.art_edu_school, true)
        )
    ),

    Exercise(
        id = "u167_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运输",
        targetPinyin = "yùnshū",
        targetTranslation = "Mengangkut / transportasi",
        correctAnswer = "Mengangkut / transportasi",
        audioToSpeak = "运输",
        pictureOptions = listOf(
            PictureOption("u167_s7_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u167_s7_p1_opt2_2", "tas", "", R.drawable.art_food_cake, false),
            PictureOption("u167_s7_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u167_s7_p1_opt2_1", "Mengangkut / transportasi", "", R.drawable.art_cloth_bag, true)
        )
    ),

    Exercise(
        id = "u167_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "输入",
        targetPinyin = "shūrù",
        targetTranslation = "Memasukkan / input",
        correctAnswer = "Memasukkan / input",
        audioToSpeak = "输入",
        pictureOptions = listOf(
            PictureOption("u167_s7_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u167_s7_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u167_s7_p1_q3_pc1_opt4", "Memasukkan / input", "", R.drawable.art_pos_in, true),
            PictureOption("u167_s7_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u167_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u167_s7_p1_m3_1", "运", "yùn", "Mengangkut"),
            MatchPairItem("u167_s7_p1_m3_2", "运输", "yùnshū", "Mengangkut / transportasi"),
            MatchPairItem("u167_s7_p1_m3_3", "输入", "shūrù", "Memasukkan / input")
        )
    ),

    Exercise(
        id = "u167_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengangkut",
        sentenceWithBlank = "运 (________)",
        targetHanzi = "运",
        targetPinyin = "yùn",
        correctAnswer = "yun",
        keyboardKeys = listOf("y", "u", "n", "a", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "运"
    ),

    Exercise(
        id = "u167_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengangkut / transportasi",
        sentenceWithBlank = "运输 (________)",
        targetHanzi = "运输",
        targetPinyin = "yùnshū",
        correctAnswer = "yunshu",
        keyboardKeys = listOf("y", "u", "n", "s", "h", "a", "e", "i", "o", "g", "t", "l"),
        audioToSpeak = "运输"
    ),

    Exercise(
        id = "u167_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 输入 你 的 名字。",
        targetPinyin = "Qǐng shūrù nǐ de míngzi.",
        targetTranslation = "Silakan masukkan nama kamu.",
        correctAnswer = "Silakan masukkan nama kamu.",
        audioToSpeak = "请输入你的名字。",
        options = listOf(
            "Silakan masukkan nama kamu.",
            "Dia sejak kecil sudah ingin menjadi pilot.",
            "Rute ini sangat dekat.",
            "Jadwal perjalanan besok sangat padat."
        )
    ),

    Exercise(
        id = "u167_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他们 在 运 东西。",
        targetPinyin = "Tāmen zài yùn dōngxi.",
        targetTranslation = "Mereka sedang mengangkut barang.",
        correctAnswer = "Mereka sedang mengangkut barang.",
        illustrationRes = 0,
        audioToSpeak = "他们在运东西。",
        options = listOf(
            "Mereka sedang mengangkut barang.",
            "Kita bisa membeli tiket kereta secara online.",
            "Silakan masukkan nama kamu.",
            "Buah-buahan ini akan diangkut ke Beijing."
        )
    ),

    Exercise(
        id = "u167_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan masukkan nama kamu.",
        targetHanzi = "请 输入 你 的 名字。",
        targetPinyin = "Qǐng shūrù nǐ de míngzi.",
        wordChips = listOf("请:Qǐng", "输入:shūrù", "的:de", "名字。:míngzi.", "你:nǐ"),
        correctAnswer = "请,输入,你,的,名字。",
        illustrationRes = 0,
        audioToSpeak = "请输入你的名字。"
    ),

    Exercise(
        id = "u167_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mereka sedang mengangkut barang.",
        targetHanzi = "他们 在 运 东西。",
        targetPinyin = "Tāmen zài yùn dōngxi.",
        wordChips = listOf("他们:Tāmen", "在:zài", "东西。:dōngxi.", "运:yùn"),
        correctAnswer = "他们,在,运,东西。",
        audioToSpeak = "他们在运东西。"
    )
)

val bab167Stage7Part2Exercises = listOf(
    Exercise(
        id = "u167_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运输",
        targetPinyin = "yùnshū",
        targetTranslation = "Mengangkut / transportasi",
        correctAnswer = "Mengangkut / transportasi",
        audioToSpeak = "运输",
        pictureOptions = listOf(
            PictureOption("u167_s7_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u167_s7_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u167_s7_p2_opt1_1", "Mengangkut / transportasi", "", R.drawable.art_cloth_bag, true),
            PictureOption("u167_s7_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u167_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "输入",
        targetPinyin = "shūrù",
        targetTranslation = "Memasukkan / input",
        correctAnswer = "Memasukkan / input",
        audioToSpeak = "输入",
        pictureOptions = listOf(
            PictureOption("u167_s7_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u167_s7_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u167_s7_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u167_s7_p2_opt2_1", "Memasukkan / input", "", R.drawable.art_pos_in, true)
        )
    ),

    Exercise(
        id = "u167_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运",
        targetPinyin = "yùn",
        targetTranslation = "Mengangkut",
        correctAnswer = "Mengangkut",
        audioToSpeak = "运",
        pictureOptions = listOf(
            PictureOption("u167_s7_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u167_s7_p2_q3_pc1_opt1", "Mengangkut", "", R.drawable.art_edu_school, true),
            PictureOption("u167_s7_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u167_s7_p2_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u167_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u167_s7_p2_m3_1", "运", "yùn", "Mengangkut"),
            MatchPairItem("u167_s7_p2_m3_2", "运输", "yùnshū", "Mengangkut / transportasi"),
            MatchPairItem("u167_s7_p2_m3_3", "输入", "shūrù", "Memasukkan / input")
        )
    ),

    Exercise(
        id = "u167_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengangkut / transportasi",
        sentenceWithBlank = "运输 (________)",
        targetHanzi = "运输",
        targetPinyin = "yùnshū",
        correctAnswer = "yunshu",
        keyboardKeys = listOf("y", "u", "n", "s", "h", "a", "e", "i", "o", "g", "t", "l"),
        audioToSpeak = "运输"
    ),

    Exercise(
        id = "u167_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memasukkan / input",
        sentenceWithBlank = "输入 (________)",
        targetHanzi = "输入",
        targetPinyin = "shūrù",
        correctAnswer = "shuru",
        keyboardKeys = listOf("s", "h", "u", "r", "a", "e", "i", "o", "n", "g", "t", "l"),
        audioToSpeak = "输入"
    ),

    Exercise(
        id = "u167_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这些 水果 要 运 到 北京。",
        targetPinyin = "Zhèxiē shuǐguǒ yào yùn dào Běijīng.",
        targetTranslation = "Buah-buahan ini akan diangkut ke Beijing.",
        correctAnswer = "Buah-buahan ini akan diangkut ke Beijing.",
        audioToSpeak = "这些水果要运到北京。",
        options = listOf(
            "Buah-buahan ini akan diangkut ke Beijing.",
            "Rute ini sangat dekat.",
            "Jadwal perjalanan besok sangat padat.",
            "Mari kita ganti ke jalur kereta bawah tanah lain."
        )
    ),

    Exercise(
        id = "u167_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "现在 火车 运输 非常 方便。",
        targetPinyin = "Xiànzài huǒchē yùnshū fēicháng fāngbiàn.",
        targetTranslation = "Sekarang transportasi kereta api sangat praktis.",
        correctAnswer = "Sekarang transportasi kereta api sangat praktis.",
        illustrationRes = 0,
        audioToSpeak = "现在火车运输非常方便。",
        options = listOf(
            "Sekarang transportasi kereta api sangat praktis.",
            "Silakan masukkan nama kamu.",
            "Mereka sedang mengangkut barang.",
            "Buah-buahan ini akan diangkut ke Beijing."
        )
    ),

    Exercise(
        id = "u167_s7_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Buah-buahan ini akan diangkut ke Beijing.",
        targetHanzi = "这些 水果 要 运 到 北京。",
        targetPinyin = "Zhèxiē shuǐguǒ yào yùn dào Běijīng.",
        wordChips = listOf("要:yào", "水果:shuǐguǒ", "到:dào", "这些:Zhèxiē", "运:yùn", "北京。:Běijīng."),
        correctAnswer = "这些,水果,要,运,到,北京。",
        illustrationRes = 0,
        audioToSpeak = "这些水果要运到北京。"
    ),

    Exercise(
        id = "u167_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekarang transportasi kereta api sangat praktis.",
        targetHanzi = "现在 火车 运输 非常 方便。",
        targetPinyin = "Xiànzài huǒchē yùnshū fēicháng fāngbiàn.",
        wordChips = listOf("火车:huǒchē", "现在:Xiànzài", "运输:yùnshū", "非常:fēicháng", "方便。:fāngbiàn."),
        correctAnswer = "现在,火车,运输,非常,方便。",
        audioToSpeak = "现在火车运输非常方便。"
    )
)
