package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab139Stage7Part1Exercises = listOf(
    Exercise(
        id = "u139_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这条路很宽。",
        targetPinyin = "Zhètiáo lù hěn kuān.",
        targetTranslation = "Jalan ini sangat lebar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这条:Zhètiáo", "宽。:kuān.", "路:lù", "很:hěn"),
        correctAnswer = "这条,路,很,宽。",
        audioToSpeak = "这条路很宽。"
    ),
    Exercise(
        id = "u139_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他穿着牛仔裤。",
        targetPinyin = "Tā chuān zhe niúzǎikù.",
        targetTranslation = "Dia memakai celana jins.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("他:Tā", "牛仔裤。:niúzǎikù.", "穿:chuān", "着:zhe"),
        correctAnswer = "他,穿,着,牛仔裤。",
        audioToSpeak = "他穿着牛仔裤。"
    ),
    Exercise(
        id = "u139_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这条路很宽。",
        targetPinyin = "Zhètiáo lù hěn kuān.",
        targetTranslation = "Jalan ini sangat lebar.",
        sentenceWithBlank = "____ 路 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这条:Zhètiáo", "宽。:kuān.", "路:lù", "很:hěn"),
        correctAnswer = "这条,宽。",
        audioToSpeak = "这条路很宽。"
    ),
    Exercise(
        id = "u139_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他穿着牛仔裤。",
        targetPinyin = "Tā chuān zhe niúzǎikù.",
        targetTranslation = "Dia memakai celana jins.",
        sentenceWithBlank = "____ 穿 着 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "牛仔裤。:niúzǎikù.", "穿:chuān", "着:zhe"),
        correctAnswer = "他,牛仔裤。",
        audioToSpeak = "他穿着牛仔裤。"
    ),
    Exercise(
        id = "u139_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宽",
        targetPinyin = "kuān",
        targetTranslation = "lebar, luas",
        correctAnswer = "lebar, luas",
        audioToSpeak = "宽",
        pictureOptions = listOf(
            PictureOption("u139_s7_p1_opt1_1", "lebar, luas", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u139_s7_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u139_s7_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u139_s7_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u139_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "牛仔裤",
        targetPinyin = "niúzǎikù",
        targetTranslation = "celana jins",
        correctAnswer = "celana jins",
        audioToSpeak = "牛仔裤",
        pictureOptions = listOf(
            PictureOption("u139_s7_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u139_s7_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u139_s7_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u139_s7_p1_opt2_1", "celana jins", "", R.drawable.art_cloth_pants, true)
        )
    ),

    Exercise(
        id = "u139_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u139_s7_p1_m3_1", "宽", "kuān", "lebar, luas"),
            MatchPairItem("u139_s7_p1_m3_2", "牛仔裤", "niúzǎikù", "celana jins")
        )
    ),

    Exercise(
        id = "u139_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lebar, luas",
        sentenceWithBlank = "宽 (________)",
        targetHanzi = "宽",
        targetPinyin = "kuān",
        correctAnswer = "kuan",
        keyboardKeys = listOf("k", "u", "a", "n", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "宽"
    ),

    Exercise(
        id = "u139_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "celana jins",
        sentenceWithBlank = "牛仔裤 (________)",
        targetHanzi = "牛仔裤",
        targetPinyin = "niúzǎikù",
        correctAnswer = "niuzaiku",
        keyboardKeys = listOf("n", "i", "u", "z", "a", "k", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "牛仔裤"
    ),

    Exercise(
        id = "u139_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这条 路 很 宽。",
        targetPinyin = "Zhètiáo lù hěn kuān.",
        targetTranslation = "Jalan ini sangat lebar.",
        correctAnswer = "Jalan ini sangat lebar.",
        audioToSpeak = "这条路很宽。",
        options = listOf(
            "Jalan ini sangat lebar.",
            "Buku ini ditulis dengan sangat hidup.",
            "Kita harus menghindari kesalahan.",
            "Semoga kamu bahagia setiap hari."
        )
    ),

    Exercise(
        id = "u139_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 穿 着 牛仔裤。",
        targetPinyin = "Tā chuān zhe niúzǎikù.",
        targetTranslation = "Dia memakai celana jins.",
        correctAnswer = "Dia memakai celana jins.",
        illustrationRes = 0,
        audioToSpeak = "他穿着牛仔裤。",
        options = listOf(
            "Dia memakai celana jins.",
            "Di dalam album foto ada banyak foto bagus.",
            "Jalan ini sangat lebar.",
            "Saya ingin membeli sehelai celana jins baru."
        )
    ),

    Exercise(
        id = "u139_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jalan ini sangat lebar.",
        targetHanzi = "这条 路 很 宽。",
        targetPinyin = "Zhètiáo lù hěn kuān.",
        wordChips = listOf("这条:Zhètiáo", "宽。:kuān.", "路:lù", "很:hěn"),
        correctAnswer = "这条,路,很,宽。",
        illustrationRes = 0,
        audioToSpeak = "这条路很宽。"
    ),

    Exercise(
        id = "u139_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia memakai celana jins.",
        targetHanzi = "他 穿 着 牛仔裤。",
        targetPinyin = "Tā chuān zhe niúzǎikù.",
        wordChips = listOf("他:Tā", "牛仔裤。:niúzǎikù.", "穿:chuān", "着:zhe"),
        correctAnswer = "他,穿,着,牛仔裤。",
        audioToSpeak = "他穿着牛仔裤。"
    )
)

val bab139Stage7Part2Exercises = listOf(
    Exercise(
        id = "u139_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "牛仔裤",
        targetPinyin = "niúzǎikù",
        targetTranslation = "celana jins",
        correctAnswer = "celana jins",
        audioToSpeak = "牛仔裤",
        pictureOptions = listOf(
            PictureOption("u139_s7_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u139_s7_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u139_s7_p2_opt1_1", "celana jins", "", R.drawable.art_cloth_pants, true),
            PictureOption("u139_s7_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u139_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宽",
        targetPinyin = "kuān",
        targetTranslation = "lebar, luas",
        correctAnswer = "lebar, luas",
        audioToSpeak = "宽",
        pictureOptions = listOf(
            PictureOption("u139_s7_p2_q2_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u139_s7_p2_q2_pc1_opt2", "lebar, luas", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u139_s7_p2_q2_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u139_s7_p2_q2_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u139_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u139_s7_p2_m2_1", "宽", "kuān", "lebar, luas"),
            MatchPairItem("u139_s7_p2_m2_2", "牛仔裤", "niúzǎikù", "celana jins")
        )
    ),

    Exercise(
        id = "u139_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "celana jins",
        sentenceWithBlank = "牛仔裤 (________)",
        targetHanzi = "牛仔裤",
        targetPinyin = "niúzǎikù",
        correctAnswer = "niuzaiku",
        keyboardKeys = listOf("n", "i", "u", "z", "a", "k", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "牛仔裤"
    ),

    Exercise(
        id = "u139_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 想 买 一条 新 牛仔裤。",
        targetPinyin = "Wǒ xiǎng mǎi yītiáo xīn niúzǎikù.",
        targetTranslation = "Saya ingin membeli sehelai celana jins baru.",
        correctAnswer = "Saya ingin membeli sehelai celana jins baru.",
        audioToSpeak = "我想买一条新牛仔裤。",
        options = listOf(
            "Saya ingin membeli sehelai celana jins baru.",
            "Kita harus menghindari kesalahan.",
            "Semoga kamu bahagia setiap hari.",
            "Dia tidak tahan lalu tertawa."
        )
    ),

    Exercise(
        id = "u139_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "学校 前面 的 马路 非常 宽。",
        targetPinyin = "Xuéxiào qiánmiàn de mǎlù fēicháng kuān.",
        targetTranslation = "Jalan raya di depan sekolah sangat lebar.",
        correctAnswer = "Jalan raya di depan sekolah sangat lebar.",
        illustrationRes = 0,
        audioToSpeak = "学校前面的马路非常宽。",
        options = listOf(
            "Jalan raya di depan sekolah sangat lebar.",
            "Jalan ini sangat lebar.",
            "Dia memakai celana jins.",
            "Saya ingin membeli sehelai celana jins baru."
        )
    ),

    Exercise(
        id = "u139_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya ingin membeli sehelai celana jins baru.",
        targetHanzi = "我 想 买 一条 新 牛仔裤。",
        targetPinyin = "Wǒ xiǎng mǎi yītiáo xīn niúzǎikù.",
        wordChips = listOf("新:xīn", "我:Wǒ", "想:xiǎng", "牛仔裤。:niúzǎikù.", "一条:yītiáo", "买:mǎi"),
        correctAnswer = "我,想,买,一条,新,牛仔裤。",
        illustrationRes = 0,
        audioToSpeak = "我想买一条新牛仔裤。"
    ),

    Exercise(
        id = "u139_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jalan raya di depan sekolah sangat lebar.",
        targetHanzi = "学校 前面 的 马路 非常 宽。",
        targetPinyin = "Xuéxiào qiánmiàn de mǎlù fēicháng kuān.",
        wordChips = listOf("宽。:kuān.", "非常:fēicháng", "马路:mǎlù", "前面:qiánmiàn", "的:de", "学校:Xuéxiào"),
        correctAnswer = "学校,前面,的,马路,非常,宽。",
        audioToSpeak = "学校前面的马路非常宽。"
    )
)
