package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab77Stage3Part1Exercises = listOf(
    Exercise(
        id = "u77_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "比赛暂停了。",
        targetPinyin = "Bǐsài zàntíng le.",
        targetTranslation = "Pertandingan dijeda sementara.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("暂停:zàntíng", "比赛:Bǐsài", "了。:le."),
        correctAnswer = "比赛,暂停,了。",
        audioToSpeak = "比赛暂停了。"
    ),
    Exercise(
        id = "u77_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他的动作很快。",
        targetPinyin = "Tā de dòngzuò hěn kuài.",
        targetTranslation = "Gerakannya sangat cepat.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("他:Tā", "快。:kuài.", "动作:dòngzuò", "很:hěn", "的:de"),
        correctAnswer = "他,的,动作,很,快。",
        audioToSpeak = "他的动作很快。"
    ),
    Exercise(
        id = "u77_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "比赛暂停了。",
        targetPinyin = "Bǐsài zàntíng le.",
        targetTranslation = "Pertandingan dijeda sementara.",
        sentenceWithBlank = "____ 暂停 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("比赛:Bǐsài", "了。:le.", "暂停:zàntíng", "他:Tā"),
        correctAnswer = "比赛,了。",
        audioToSpeak = "比赛暂停了。"
    ),
    Exercise(
        id = "u77_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他的动作很快。",
        targetPinyin = "Tā de dòngzuò hěn kuài.",
        targetTranslation = "Gerakannya sangat cepat.",
        sentenceWithBlank = "____ 的 动作 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "快。:kuài.", "动作:dòngzuò", "很:hěn"),
        correctAnswer = "他,快。",
        audioToSpeak = "他的动作很快。"
    ),
    Exercise(
        id = "u77_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "暂停",
        targetPinyin = "zàntíng",
        targetTranslation = "Menjeda / berhenti sementara",
        correctAnswer = "Menjeda / berhenti sementara",
        audioToSpeak = "暂停",
        pictureOptions = listOf(
            PictureOption("u77_s3_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u77_s3_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u77_s3_p1_opt1_1", "Menjeda / berhenti sementara", "", R.drawable.art_time_clock, true),
            PictureOption("u77_s3_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u77_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "重新",
        targetPinyin = "chóngxīn",
        targetTranslation = "Mengulang dari awal",
        correctAnswer = "Mengulang dari awal",
        audioToSpeak = "重新",
        pictureOptions = listOf(
            PictureOption("u77_s3_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u77_s3_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u77_s3_p1_opt2_1", "Mengulang dari awal", "", R.drawable.art_body_height, true),
            PictureOption("u77_s3_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u77_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动作",
        targetPinyin = "dòngzuò",
        targetTranslation = "Gerakan / aksi",
        correctAnswer = "Gerakan / aksi",
        audioToSpeak = "动作",
        pictureOptions = listOf(
            PictureOption("u77_s3_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u77_s3_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u77_s3_p1_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u77_s3_p1_q3_pc1_opt3", "Gerakan / aksi", "", R.drawable.art_nature_bird, true)
        )
    ),
    Exercise(
        id = "u77_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u77_s3_p1_m3_1", "暂停", "zàntíng", "Menjeda / berhenti sementara"),
            MatchPairItem("u77_s3_p1_m3_2", "重新", "chóngxīn", "Mengulang dari awal"),
            MatchPairItem("u77_s3_p1_m3_3", "动作", "dòngzuò", "Gerakan / aksi")
        )
    ),

    Exercise(
        id = "u77_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menjeda / berhenti sementara",
        sentenceWithBlank = "暂停 (________)",
        targetHanzi = "暂停",
        targetPinyin = "zàntíng",
        correctAnswer = "zanting",
        keyboardKeys = listOf("z", "a", "n", "t", "i", "g", "e", "o", "u", "h", "s", "l"),
        audioToSpeak = "暂停"
    ),

    Exercise(
        id = "u77_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengulang dari awal",
        sentenceWithBlank = "重新 (________)",
        targetHanzi = "重新",
        targetPinyin = "chóngxīn",
        correctAnswer = "chongxin",
        keyboardKeys = listOf("c", "h", "o", "n", "g", "x", "i", "a", "e", "u", "s", "t"),
        audioToSpeak = "重新"
    ),

    Exercise(
        id = "u77_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "比赛 暂停 了。",
        targetPinyin = "Bǐsài zàntíng le.",
        targetTranslation = "Pertandingan dijeda sementara.",
        correctAnswer = "Pertandingan dijeda sementara.",
        audioToSpeak = "比赛暂停了。",
        options = listOf(
            "Pertandingan dijeda sementara.",
            "Tas ini bisa memuat banyak barang.",
            "Gerakannya sangat cepat.",
            "Kita perlu membuat ulang rencana ini dari awal."
        )
    ),

    Exercise(
        id = "u77_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 的 动作 很 快。",
        targetPinyin = "Tā de dòngzuò hěn kuài.",
        targetTranslation = "Gerakannya sangat cepat.",
        correctAnswer = "Gerakannya sangat cepat.",
        illustrationRes = 0,
        audioToSpeak = "他的动作很快。",
        options = listOf(
            "Gerakannya sangat cepat.",
            "Di sini semuanya baik-baik saja.",
            "Contoh ini sangat jelas.",
            "Saya suka buah, misalnya apel."
        )
    ),

    Exercise(
        id = "u77_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pertandingan dijeda sementara.",
        targetHanzi = "比赛 暂停 了。",
        targetPinyin = "Bǐsài zàntíng le.",
        wordChips = listOf("暂停:zàntíng", "比赛:Bǐsài", "了。:le."),
        correctAnswer = "比赛,暂停,了。",
        illustrationRes = 0,
        audioToSpeak = "比赛暂停了。"
    ),

    Exercise(
        id = "u77_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Gerakannya sangat cepat.",
        targetHanzi = "他 的 动作 很 快。",
        targetPinyin = "Tā de dòngzuò hěn kuài.",
        wordChips = listOf("他:Tā", "快。:kuài.", "动作:dòngzuò", "很:hěn", "的:de"),
        correctAnswer = "他,的,动作,很,快。",
        audioToSpeak = "他的动作很快。"
    )
)

val bab77Stage3Part2Exercises = listOf(
    Exercise(
        id = "u77_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "重新",
        targetPinyin = "chóngxīn",
        targetTranslation = "Mengulang dari awal",
        correctAnswer = "Mengulang dari awal",
        audioToSpeak = "重新",
        pictureOptions = listOf(
            PictureOption("u77_s3_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u77_s3_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u77_s3_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u77_s3_p2_opt1_1", "Mengulang dari awal", "", R.drawable.art_body_height, true)
        )
    ),

    Exercise(
        id = "u77_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动作",
        targetPinyin = "dòngzuò",
        targetTranslation = "Gerakan / aksi",
        correctAnswer = "Gerakan / aksi",
        audioToSpeak = "动作",
        pictureOptions = listOf(
            PictureOption("u77_s3_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u77_s3_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u77_s3_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u77_s3_p2_opt2_1", "Gerakan / aksi", "", R.drawable.art_nature_bird, true)
        )
    ),

    Exercise(
        id = "u77_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "暂停",
        targetPinyin = "zàntíng",
        targetTranslation = "Menjeda / berhenti sementara",
        correctAnswer = "Menjeda / berhenti sementara",
        audioToSpeak = "暂停",
        pictureOptions = listOf(
            PictureOption("u77_s3_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u77_s3_p2_q3_pc1_opt3", "Menjeda / berhenti sementara", "", R.drawable.art_time_clock, true),
            PictureOption("u77_s3_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u77_s3_p2_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u77_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u77_s3_p2_m3_1", "暂停", "zàntíng", "Menjeda / berhenti sementara"),
            MatchPairItem("u77_s3_p2_m3_2", "重新", "chóngxīn", "Mengulang dari awal"),
            MatchPairItem("u77_s3_p2_m3_3", "动作", "dòngzuò", "Gerakan / aksi")
        )
    ),

    Exercise(
        id = "u77_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengulang dari awal",
        sentenceWithBlank = "重新 (________)",
        targetHanzi = "重新",
        targetPinyin = "chóngxīn",
        correctAnswer = "chongxin",
        keyboardKeys = listOf("c", "h", "o", "n", "g", "x", "i", "a", "e", "u", "s", "t"),
        audioToSpeak = "重新"
    ),

    Exercise(
        id = "u77_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Gerakan / aksi",
        sentenceWithBlank = "动作 (________)",
        targetHanzi = "动作",
        targetPinyin = "dòngzuò",
        correctAnswer = "dongzuo",
        keyboardKeys = listOf("d", "o", "n", "g", "z", "u", "a", "e", "i", "h", "s", "t"),
        audioToSpeak = "动作"
    ),

    Exercise(
        id = "u77_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 需要 重新 做 这个 计划。",
        targetPinyin = "Wǒmen xūyào chóngxīn zuò zhège jìhuà.",
        targetTranslation = "Kita perlu membuat ulang rencana ini dari awal.",
        correctAnswer = "Kita perlu membuat ulang rencana ini dari awal.",
        audioToSpeak = "我们需要重新做这个计划。",
        options = listOf(
            "Kita perlu membuat ulang rencana ini dari awal.",
            "Pertandingan dijeda sementara.",
            "Gerakannya sangat cepat.",
            "Tolong jeda sebentar, saya mau istirahat."
        )
    ),

    Exercise(
        id = "u77_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 暂停 一下， 我 要 休息。",
        targetPinyin = "Qǐng zàntíng yíxià, wǒ yào xiūxi.",
        targetTranslation = "Tolong jeda sebentar, saya mau istirahat.",
        correctAnswer = "Tolong jeda sebentar, saya mau istirahat.",
        illustrationRes = 0,
        audioToSpeak = "请暂停一下，我要休息。",
        options = listOf(
            "Tolong jeda sebentar, saya mau istirahat.",
            "Contoh ini sangat jelas.",
            "Saya suka buah, misalnya apel.",
            "Guru menceritakan sebuah contoh kepada kami."
        )
    ),

    Exercise(
        id = "u77_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita perlu membuat ulang rencana ini dari awal.",
        targetHanzi = "我们 需要 重新 做 这个 计划。",
        targetPinyin = "Wǒmen xūyào chóngxīn zuò zhège jìhuà.",
        wordChips = listOf("这个:zhège", "做:zuò", "我们:Wǒmen", "计划。:jìhuà.", "需要:xūyào", "重新:chóngxīn"),
        correctAnswer = "我们,需要,重新,做,这个,计划。",
        illustrationRes = 0,
        audioToSpeak = "我们需要重新做这个计划。"
    ),

    Exercise(
        id = "u77_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong jeda sebentar, saya mau istirahat.",
        targetHanzi = "请 暂停 一下， 我 要 休息。",
        targetPinyin = "Qǐng zàntíng yíxià, wǒ yào xiūxi.",
        wordChips = listOf("请:Qǐng", "一下，:yíxià,", "休息。:xiūxi.", "要:yào", "我:wǒ", "暂停:zàntíng"),
        correctAnswer = "请,暂停,一下，,我,要,休息。",
        audioToSpeak = "请暂停一下，我要休息。"
    )
)
