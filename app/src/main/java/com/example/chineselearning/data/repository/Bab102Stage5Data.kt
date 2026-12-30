package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab102Stage5Part1Exercises = listOf(
    Exercise(
        id = "u102_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我坐在第三排。",
        targetPinyin = "Wǒ zuò zài dìsān pái.",
        targetTranslation = "Aku duduk di baris ketiga.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("坐:zuò", "第三:dìsān", "在:zài", "我:Wǒ", "排。:pái."),
        correctAnswer = "我,坐,在,第三,排。",
        audioToSpeak = "我坐在第三排。"
    ),
    Exercise(
        id = "u102_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "一列火车过去了。",
        targetPinyin = "Yí liè huǒchē guòqù le.",
        targetTranslation = "Serangkaian kereta api baru saja lewat.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("一:Yí", "火车:huǒchē", "了。:le.", "列:liè", "过去:guòqù"),
        correctAnswer = "一,列,火车,过去,了。",
        audioToSpeak = "一列火车过去了。"
    ),
    Exercise(
        id = "u102_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我坐在第三排。",
        targetPinyin = "Wǒ zuò zài dìsān pái.",
        targetTranslation = "Aku duduk di baris ketiga.",
        sentenceWithBlank = "____ 坐 在 第三 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "排。:pái.", "坐:zuò", "第三:dìsān"),
        correctAnswer = "我,排。",
        audioToSpeak = "我坐在第三排。"
    ),
    Exercise(
        id = "u102_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "一列火车过去了。",
        targetPinyin = "Yí liè huǒchē guòqù le.",
        targetTranslation = "Serangkaian kereta api baru saja lewat.",
        sentenceWithBlank = "____ 列 火车 过去 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("一:Yí", "了。:le.", "火车:huǒchē", "列:liè"),
        correctAnswer = "一,了。",
        audioToSpeak = "一列火车过去了。"
    ),
    Exercise(
        id = "u102_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "排",
        targetPinyin = "pái",
        targetTranslation = "Baris / berbaris",
        correctAnswer = "Baris / berbaris",
        audioToSpeak = "排",
        pictureOptions = listOf(
            PictureOption("u102_s5_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u102_s5_p1_opt1_1", "Baris / berbaris", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u102_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u102_s5_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u102_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "列",
        targetPinyin = "liè",
        targetTranslation = "Satuan kereta / deretan",
        correctAnswer = "Satuan kereta / deretan",
        audioToSpeak = "列",
        pictureOptions = listOf(
            PictureOption("u102_s5_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u102_s5_p1_opt2_1", "Satuan kereta / deretan", "", R.drawable.art_trans_train, true),
            PictureOption("u102_s5_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u102_s5_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u102_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "整个",
        targetPinyin = "zhěnggè",
        targetTranslation = "Keseluruhan / seluruh",
        correctAnswer = "Keseluruhan / seluruh",
        audioToSpeak = "整个",
        pictureOptions = listOf(
            PictureOption("u102_s5_p1_q3_pc1_opt3", "Keseluruhan / seluruh", "", R.drawable.art_person_single, true),
            PictureOption("u102_s5_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u102_s5_p1_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u102_s5_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u102_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u102_s5_p1_m3_1", "排", "pái", "Baris / berbaris"),
            MatchPairItem("u102_s5_p1_m3_2", "列", "liè", "Satuan kereta / deretan"),
            MatchPairItem("u102_s5_p1_m3_3", "整个", "zhěnggè", "Keseluruhan / seluruh")
        )
    ),

    Exercise(
        id = "u102_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Baris / berbaris",
        sentenceWithBlank = "排 (________)",
        targetHanzi = "排",
        targetPinyin = "pái",
        correctAnswer = "pai",
        keyboardKeys = listOf("p", "a", "i", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "排"
    ),

    Exercise(
        id = "u102_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Satuan kereta / deretan",
        sentenceWithBlank = "列 (________)",
        targetHanzi = "列",
        targetPinyin = "liè",
        correctAnswer = "lie",
        keyboardKeys = listOf("l", "i", "e", "a", "o", "u", "n", "g", "h", "s", "t", "m"),
        audioToSpeak = "列"
    ),

    Exercise(
        id = "u102_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 坐 在 第三 排。",
        targetPinyin = "Wǒ zuò zài dìsān pái.",
        targetTranslation = "Aku duduk di baris ketiga.",
        correctAnswer = "Aku duduk di baris ketiga.",
        audioToSpeak = "我坐在第三排。",
        options = listOf(
            "Aku duduk di baris ketiga.",
            "Malam ini aku mampir ke supermarket sebentar.",
            "Tolong pesan dua porsi mi.",
            "Aku makan dua iris roti."
        )
    ),

    Exercise(
        id = "u102_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "一 列 火车 过去 了。",
        targetPinyin = "Yí liè huǒchē guòqù le.",
        targetTranslation = "Serangkaian kereta api baru saja lewat.",
        correctAnswer = "Serangkaian kereta api baru saja lewat.",
        illustrationRes = 0,
        audioToSpeak = "一列火车过去了。",
        options = listOf(
            "Serangkaian kereta api baru saja lewat.",
            "Seluruh ruangan sangat bersih.",
            "Silakan semuanya berbaris rapi untuk naik.",
            "Kamu menghitung sangat cepat!"
        )
    ),

    Exercise(
        id = "u102_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Aku duduk di baris ketiga.",
        targetHanzi = "我 坐 在 第三 排。",
        targetPinyin = "Wǒ zuò zài dìsān pái.",
        wordChips = listOf("坐:zuò", "第三:dìsān", "在:zài", "我:Wǒ", "排。:pái."),
        correctAnswer = "我,坐,在,第三,排。",
        illustrationRes = 0,
        audioToSpeak = "我坐在第三排。"
    ),

    Exercise(
        id = "u102_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Serangkaian kereta api baru saja lewat.",
        targetHanzi = "一 列 火车 过去 了。",
        targetPinyin = "Yí liè huǒchē guòqù le.",
        wordChips = listOf("一:Yí", "火车:huǒchē", "了。:le.", "列:liè", "过去:guòqù"),
        correctAnswer = "一,列,火车,过去,了。",
        audioToSpeak = "一列火车过去了。"
    )
)

val bab102Stage5Part2Exercises = listOf(
    Exercise(
        id = "u102_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "列",
        targetPinyin = "liè",
        targetTranslation = "Satuan kereta / deretan",
        correctAnswer = "Satuan kereta / deretan",
        audioToSpeak = "列",
        pictureOptions = listOf(
            PictureOption("u102_s5_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u102_s5_p2_opt1_1", "Satuan kereta / deretan", "", R.drawable.art_trans_train, true),
            PictureOption("u102_s5_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u102_s5_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u102_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "整个",
        targetPinyin = "zhěnggè",
        targetTranslation = "Keseluruhan / seluruh",
        correctAnswer = "Keseluruhan / seluruh",
        audioToSpeak = "整个",
        pictureOptions = listOf(
            PictureOption("u102_s5_p2_opt2_1", "Keseluruhan / seluruh", "", R.drawable.art_person_single, true),
            PictureOption("u102_s5_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u102_s5_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u102_s5_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u102_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "排",
        targetPinyin = "pái",
        targetTranslation = "Baris / berbaris",
        correctAnswer = "Baris / berbaris",
        audioToSpeak = "排",
        pictureOptions = listOf(
            PictureOption("u102_s5_p2_q3_pc1_opt3", "Baris / berbaris", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u102_s5_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u102_s5_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u102_s5_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u102_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u102_s5_p2_m3_1", "排", "pái", "Baris / berbaris"),
            MatchPairItem("u102_s5_p2_m3_2", "列", "liè", "Satuan kereta / deretan"),
            MatchPairItem("u102_s5_p2_m3_3", "整个", "zhěnggè", "Keseluruhan / seluruh")
        )
    ),

    Exercise(
        id = "u102_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Satuan kereta / deretan",
        sentenceWithBlank = "列 (________)",
        targetHanzi = "列",
        targetPinyin = "liè",
        correctAnswer = "lie",
        keyboardKeys = listOf("l", "i", "e", "a", "o", "u", "n", "g", "h", "s", "t", "m"),
        audioToSpeak = "列"
    ),

    Exercise(
        id = "u102_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Keseluruhan / seluruh",
        sentenceWithBlank = "整个 (________)",
        targetHanzi = "整个",
        targetPinyin = "zhěnggè",
        correctAnswer = "zhengge",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "a", "i", "o", "u", "s", "t", "l"),
        audioToSpeak = "整个"
    ),

    Exercise(
        id = "u102_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "整个 房间 都 非常 干净。",
        targetPinyin = "Zhěnggè fángjiān dōu fēicháng gānjìng.",
        targetTranslation = "Seluruh ruangan sangat bersih.",
        correctAnswer = "Seluruh ruangan sangat bersih.",
        audioToSpeak = "整个房间都非常干净。",
        options = listOf(
            "Seluruh ruangan sangat bersih.",
            "Tolong pesan dua porsi mi.",
            "Aku makan dua iris roti.",
            "Di depan ada sebuah gunung yang tinggi."
        )
    ),

    Exercise(
        id = "u102_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 大家 排 好 队 上车。",
        targetPinyin = "Qǐng dàjiā pái hǎo duì shàngchē.",
        targetTranslation = "Silakan semuanya berbaris rapi untuk naik.",
        correctAnswer = "Silakan semuanya berbaris rapi untuk naik.",
        illustrationRes = 0,
        audioToSpeak = "请大家排好队上车。",
        options = listOf(
            "Silakan semuanya berbaris rapi untuk naik.",
            "Seluruh ruangan sangat bersih.",
            "Kamu menghitung sangat cepat!",
            "Aku sudah janji makan dengan teman."
        )
    ),

    Exercise(
        id = "u102_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Seluruh ruangan sangat bersih.",
        targetHanzi = "整个 房间 都 非常 干净。",
        targetPinyin = "Zhěnggè fángjiān dōu fēicháng gānjìng.",
        wordChips = listOf("房间:fángjiān", "整个:Zhěnggè", "都:dōu", "干净。:gānjìng.", "非常:fēicháng"),
        correctAnswer = "整个,房间,都,非常,干净。",
        illustrationRes = 0,
        audioToSpeak = "整个房间都非常干净。"
    ),

    Exercise(
        id = "u102_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan semuanya berbaris rapi untuk naik.",
        targetHanzi = "请 大家 排 好 队 上车。",
        targetPinyin = "Qǐng dàjiā pái hǎo duì shàngchē.",
        wordChips = listOf("好:hǎo", "请:Qǐng", "排:pái", "上车。:shàngchē.", "队:duì", "大家:dàjiā"),
        correctAnswer = "请,大家,排,好,队,上车。",
        audioToSpeak = "请大家排好队上车。"
    )
)
