package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab96Stage3Part1Exercises = listOf(
    Exercise(
        id = "u96_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你说得正确。",
        targetPinyin = "Nǐ shuō de zhèngquè.",
        targetTranslation = "Yang kamu katakan benar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("你:Nǐ", "正确。:zhèngquè.", "说:shuō", "得:de"),
        correctAnswer = "你,说,得,正确。",
        audioToSpeak = "你说得正确。"
    ),
    Exercise(
        id = "u96_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "一切都很正常。",
        targetPinyin = "Yíqiè dōu hěn zhèngcháng.",
        targetTranslation = "Semuanya sangat normal.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("一切:Yíqiè", "都:dōu", "正常。:zhèngcháng.", "很:hěn"),
        correctAnswer = "一切,都,很,正常。",
        audioToSpeak = "一切都很正常。"
    ),
    Exercise(
        id = "u96_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你说得正确。",
        targetPinyin = "Nǐ shuō de zhèngquè.",
        targetTranslation = "Yang kamu katakan benar.",
        sentenceWithBlank = "____ 说 得 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "正确。:zhèngquè.", "说:shuō", "得:de"),
        correctAnswer = "你,正确。",
        audioToSpeak = "你说得正确。"
    ),
    Exercise(
        id = "u96_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "一切都很正常。",
        targetPinyin = "Yíqiè dōu hěn zhèngcháng.",
        targetTranslation = "Semuanya sangat normal.",
        sentenceWithBlank = "____ 都 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("一切:Yíqiè", "正常。:zhèngcháng.", "都:dōu", "很:hěn"),
        correctAnswer = "一切,正常。",
        audioToSpeak = "一切都很正常。"
    ),
    Exercise(
        id = "u96_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "正确",
        targetPinyin = "zhèngquè",
        targetTranslation = "Benar / tepat",
        correctAnswer = "Benar / tepat",
        audioToSpeak = "正确",
        pictureOptions = listOf(
            PictureOption("u96_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u96_s3_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u96_s3_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u96_s3_p1_opt1_1", "Benar / tepat", "", R.drawable.art_work_clipboard, true)
        )
    ),

    Exercise(
        id = "u96_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "正常",
        targetPinyin = "zhèngcháng",
        targetTranslation = "Normal / teratur",
        correctAnswer = "Normal / teratur",
        audioToSpeak = "正常",
        pictureOptions = listOf(
            PictureOption("u96_s3_p1_opt2_1", "Normal / teratur", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u96_s3_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u96_s3_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u96_s3_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u96_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "顺序",
        targetPinyin = "shùnxù",
        targetTranslation = "Urutan / antrean",
        correctAnswer = "Urutan / antrean",
        audioToSpeak = "顺序",
        pictureOptions = listOf(
            PictureOption("u96_s3_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u96_s3_p1_q3_pc1_opt1", "Urutan / antrean", "", R.drawable.art_trans_train_station, true),
            PictureOption("u96_s3_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u96_s3_p1_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u96_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u96_s3_p1_m3_1", "正确", "zhèngquè", "Benar / tepat"),
            MatchPairItem("u96_s3_p1_m3_2", "正常", "zhèngcháng", "Normal / teratur"),
            MatchPairItem("u96_s3_p1_m3_3", "顺序", "shùnxù", "Urutan / antrean")
        )
    ),

    Exercise(
        id = "u96_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Benar / tepat",
        sentenceWithBlank = "正确 (________)",
        targetHanzi = "正确",
        targetPinyin = "zhèngquè",
        correctAnswer = "zhengque",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "q", "u", "a", "i", "o", "s", "t"),
        audioToSpeak = "正确"
    ),

    Exercise(
        id = "u96_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Normal / teratur",
        sentenceWithBlank = "正常 (________)",
        targetHanzi = "正常",
        targetPinyin = "zhèngcháng",
        correctAnswer = "zhengchang",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "c", "a", "i", "o", "u", "s", "t"),
        audioToSpeak = "正常"
    ),

    Exercise(
        id = "u96_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 说 得 正确。",
        targetPinyin = "Nǐ shuō de zhèngquè.",
        targetTranslation = "Yang kamu katakan benar.",
        correctAnswer = "Yang kamu katakan benar.",
        audioToSpeak = "你说得正确。",
        options = listOf(
            "Yang kamu katakan benar.",
            "Polisi lalu lintas setiap hari membantu orang menyeberang jalan.",
            "Semuanya sangat normal.",
            "Silakan semuanya duduk sesuai urutan."
        )
    ),

    Exercise(
        id = "u96_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "一切 都 很 正常。",
        targetPinyin = "Yíqiè dōu hěn zhèngcháng.",
        targetTranslation = "Semuanya sangat normal.",
        correctAnswer = "Semuanya sangat normal.",
        illustrationRes = 0,
        audioToSpeak = "一切都很正常。",
        options = listOf(
            "Semuanya sangat normal.",
            "Kamu datang tepat sekali!",
            "Sampai jumpa sekitar pukul delapan.",
            "Sekarang sudah abad ke-21."
        )
    ),

    Exercise(
        id = "u96_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Yang kamu katakan benar.",
        targetHanzi = "你 说 得 正确。",
        targetPinyin = "Nǐ shuō de zhèngquè.",
        wordChips = listOf("你:Nǐ", "正确。:zhèngquè.", "说:shuō", "得:de"),
        correctAnswer = "你,说,得,正确。",
        illustrationRes = 0,
        audioToSpeak = "你说得正确。"
    ),

    Exercise(
        id = "u96_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semuanya sangat normal.",
        targetHanzi = "一切 都 很 正常。",
        targetPinyin = "Yíqiè dōu hěn zhèngcháng.",
        wordChips = listOf("一切:Yíqiè", "都:dōu", "正常。:zhèngcháng.", "很:hěn"),
        correctAnswer = "一切,都,很,正常。",
        audioToSpeak = "一切都很正常。"
    )
)

val bab96Stage3Part2Exercises = listOf(
    Exercise(
        id = "u96_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "正常",
        targetPinyin = "zhèngcháng",
        targetTranslation = "Normal / teratur",
        correctAnswer = "Normal / teratur",
        audioToSpeak = "正常",
        pictureOptions = listOf(
            PictureOption("u96_s3_p2_opt1_1", "Normal / teratur", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u96_s3_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u96_s3_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u96_s3_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u96_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "顺序",
        targetPinyin = "shùnxù",
        targetTranslation = "Urutan / antrean",
        correctAnswer = "Urutan / antrean",
        audioToSpeak = "顺序",
        pictureOptions = listOf(
            PictureOption("u96_s3_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u96_s3_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u96_s3_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u96_s3_p2_opt2_1", "Urutan / antrean", "", R.drawable.art_trans_train_station, true)
        )
    ),

    Exercise(
        id = "u96_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "正确",
        targetPinyin = "zhèngquè",
        targetTranslation = "Benar / tepat",
        correctAnswer = "Benar / tepat",
        audioToSpeak = "正确",
        pictureOptions = listOf(
            PictureOption("u96_s3_p2_q3_pc1_opt1", "Benar / tepat", "", R.drawable.art_work_clipboard, true),
            PictureOption("u96_s3_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u96_s3_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u96_s3_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u96_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u96_s3_p2_m3_1", "正确", "zhèngquè", "Benar / tepat"),
            MatchPairItem("u96_s3_p2_m3_2", "正常", "zhèngcháng", "Normal / teratur"),
            MatchPairItem("u96_s3_p2_m3_3", "顺序", "shùnxù", "Urutan / antrean")
        )
    ),

    Exercise(
        id = "u96_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Normal / teratur",
        sentenceWithBlank = "正常 (________)",
        targetHanzi = "正常",
        targetPinyin = "zhèngcháng",
        correctAnswer = "zhengchang",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "c", "a", "i", "o", "u", "s", "t"),
        audioToSpeak = "正常"
    ),

    Exercise(
        id = "u96_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Urutan / antrean",
        sentenceWithBlank = "顺序 (________)",
        targetHanzi = "顺序",
        targetPinyin = "shùnxù",
        correctAnswer = "shunxu",
        keyboardKeys = listOf("s", "h", "u", "n", "x", "a", "e", "i", "o", "g", "t", "l"),
        audioToSpeak = "顺序"
    ),

    Exercise(
        id = "u96_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 大家 看 顺序 坐下。",
        targetPinyin = "Qǐng dàjiā kàn shùnxù zuòxià.",
        targetTranslation = "Silakan semuanya duduk sesuai urutan.",
        correctAnswer = "Silakan semuanya duduk sesuai urutan.",
        audioToSpeak = "请大家看顺序坐下。",
        options = listOf(
            "Silakan semuanya duduk sesuai urutan.",
            "Yang kamu katakan benar.",
            "Semuanya sangat normal.",
            "Jawaban ini sangat tepat, tidak ada masalah."
        )
    ),

    Exercise(
        id = "u96_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 答案 很 正确， 没问题。",
        targetPinyin = "Zhège dá'àn hěn zhèngquè, méiwèntí.",
        targetTranslation = "Jawaban ini sangat tepat, tidak ada masalah.",
        correctAnswer = "Jawaban ini sangat tepat, tidak ada masalah.",
        illustrationRes = 0,
        audioToSpeak = "这个答案很正确，没问题。",
        options = listOf(
            "Jawaban ini sangat tepat, tidak ada masalah.",
            "Sampai jumpa sekitar pukul delapan.",
            "Sekarang sudah abad ke-21.",
            "Kebetulan aku juga ingin pergi membeli buku."
        )
    ),

    Exercise(
        id = "u96_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan semuanya duduk sesuai urutan.",
        targetHanzi = "请 大家 看 顺序 坐下。",
        targetPinyin = "Qǐng dàjiā kàn shùnxù zuòxià.",
        wordChips = listOf("顺序:shùnxù", "看:kàn", "请:Qǐng", "大家:dàjiā", "坐下。:zuòxià."),
        correctAnswer = "请,大家,看,顺序,坐下。",
        illustrationRes = 0,
        audioToSpeak = "请大家看顺序坐下。"
    ),

    Exercise(
        id = "u96_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jawaban ini sangat tepat, tidak ada masalah.",
        targetHanzi = "这个 答案 很 正确， 没问题。",
        targetPinyin = "Zhège dá'àn hěn zhèngquè, méiwèntí.",
        wordChips = listOf("正确，:zhèngquè,", "这个:Zhège", "没问题。:méiwèntí.", "很:hěn", "答案:dá'àn"),
        correctAnswer = "这个,答案,很,正确，,没问题。",
        audioToSpeak = "这个答案很正确，没问题。"
    )
)
