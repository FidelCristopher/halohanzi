package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab99Stage2Part1Exercises = listOf(
    Exercise(
        id = "u99_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "前面出现了问题。",
        targetPinyin = "Qiánmiàn chūxiàn le wèntí.",
        targetTranslation = "Di depan muncul sebuah masalah.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("前面:Qiánmiàn", "问题。:wèntí.", "了:le", "出现:chūxiàn"),
        correctAnswer = "前面,出现,了,问题。",
        audioToSpeak = "前面出现了问题。"
    ),
    Exercise(
        id = "u99_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请继续说吧。",
        targetPinyin = "Qǐng jìxù shuō ba.",
        targetTranslation = "Silakan lanjutkan bicaranya.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("吧。:ba.", "说:shuō", "继续:jìxù", "请:Qǐng"),
        correctAnswer = "请,继续,说,吧。",
        audioToSpeak = "请继续说吧。"
    ),
    Exercise(
        id = "u99_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "前面出现了问题。",
        targetPinyin = "Qiánmiàn chūxiàn le wèntí.",
        targetTranslation = "Di depan muncul sebuah masalah.",
        sentenceWithBlank = "____ 出现 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("前面:Qiánmiàn", "问题。:wèntí.", "了:le", "出现:chūxiàn"),
        correctAnswer = "前面,问题。",
        audioToSpeak = "前面出现了问题。"
    ),
    Exercise(
        id = "u99_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请继续说吧。",
        targetPinyin = "Qǐng jìxù shuō ba.",
        targetTranslation = "Silakan lanjutkan bicaranya.",
        sentenceWithBlank = "____ 继续 说 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "吧。:ba.", "说:shuō", "继续:jìxù"),
        correctAnswer = "请,吧。",
        audioToSpeak = "请继续说吧。"
    ),
    Exercise(
        id = "u99_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出现",
        targetPinyin = "chūxiàn",
        targetTranslation = "Muncul",
        correctAnswer = "Muncul",
        audioToSpeak = "出现",
        pictureOptions = listOf(
            PictureOption("u99_s2_p1_opt1_1", "Muncul", "", R.drawable.art_pos_out, true),
            PictureOption("u99_s2_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u99_s2_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u99_s2_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u99_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "继续",
        targetPinyin = "jìxù",
        targetTranslation = "Melanjutkan",
        correctAnswer = "Melanjutkan",
        audioToSpeak = "继续",
        pictureOptions = listOf(
            PictureOption("u99_s2_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u99_s2_p1_opt2_1", "Melanjutkan", "", R.drawable.art_trans_go, true),
            PictureOption("u99_s2_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u99_s2_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u99_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "再次",
        targetPinyin = "zàicì",
        targetTranslation = "Sekali lagi",
        correctAnswer = "Sekali lagi",
        audioToSpeak = "再次",
        pictureOptions = listOf(
            PictureOption("u99_s2_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u99_s2_p1_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u99_s2_p1_q3_pc1_opt4", "Sekali lagi", "", R.drawable.art_rel_couple, true),
            PictureOption("u99_s2_p1_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u99_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u99_s2_p1_m3_1", "出现", "chūxiàn", "Muncul"),
            MatchPairItem("u99_s2_p1_m3_2", "继续", "jìxù", "Melanjutkan"),
            MatchPairItem("u99_s2_p1_m3_3", "再次", "zàicì", "Sekali lagi")
        )
    ),

    Exercise(
        id = "u99_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Muncul",
        sentenceWithBlank = "出现 (________)",
        targetHanzi = "出现",
        targetPinyin = "chūxiàn",
        correctAnswer = "chuxian",
        keyboardKeys = listOf("c", "h", "u", "x", "i", "a", "n", "e", "o", "g", "s", "t"),
        audioToSpeak = "出现"
    ),

    Exercise(
        id = "u99_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Melanjutkan",
        sentenceWithBlank = "继续 (________)",
        targetHanzi = "继续",
        targetPinyin = "jìxù",
        correctAnswer = "jixu",
        keyboardKeys = listOf("j", "i", "x", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "继续"
    ),

    Exercise(
        id = "u99_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "前面 出现 了 问题。",
        targetPinyin = "Qiánmiàn chūxiàn le wèntí.",
        targetTranslation = "Di depan muncul sebuah masalah.",
        correctAnswer = "Di depan muncul sebuah masalah.",
        audioToSpeak = "前面出现了问题。",
        options = listOf(
            "Di depan muncul sebuah masalah.",
            "Terima kasih semuanya telah datang lagi ke acara ini.",
            "Istirahat lima menit, lalu kita lanjut belajar.",
            "Dia ingin menjadi guru."
        )
    ),

    Exercise(
        id = "u99_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 继续 说 吧。",
        targetPinyin = "Qǐng jìxù shuō ba.",
        targetTranslation = "Silakan lanjutkan bicaranya.",
        correctAnswer = "Silakan lanjutkan bicaranya.",
        illustrationRes = 0,
        audioToSpeak = "请继续说吧。",
        options = listOf(
            "Silakan lanjutkan bicaranya.",
            "Pada saat itu aku tidak di rumah.",
            "Setelah pulang kelas aku pergi membeli buah.",
            "Saat itu cuaca sangat dingin, kami semua pulang."
        )
    ),

    Exercise(
        id = "u99_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di depan muncul sebuah masalah.",
        targetHanzi = "前面 出现 了 问题。",
        targetPinyin = "Qiánmiàn chūxiàn le wèntí.",
        wordChips = listOf("前面:Qiánmiàn", "问题。:wèntí.", "了:le", "出现:chūxiàn"),
        correctAnswer = "前面,出现,了,问题。",
        illustrationRes = 0,
        audioToSpeak = "前面出现了问题。"
    ),

    Exercise(
        id = "u99_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan lanjutkan bicaranya.",
        targetHanzi = "请 继续 说 吧。",
        targetPinyin = "Qǐng jìxù shuō ba.",
        wordChips = listOf("吧。:ba.", "说:shuō", "继续:jìxù", "请:Qǐng"),
        correctAnswer = "请,继续,说,吧。",
        audioToSpeak = "请继续说吧。"
    )
)

val bab99Stage2Part2Exercises = listOf(
    Exercise(
        id = "u99_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "继续",
        targetPinyin = "jìxù",
        targetTranslation = "Melanjutkan",
        correctAnswer = "Melanjutkan",
        audioToSpeak = "继续",
        pictureOptions = listOf(
            PictureOption("u99_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u99_s2_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u99_s2_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u99_s2_p2_opt1_1", "Melanjutkan", "", R.drawable.art_trans_go, true)
        )
    ),

    Exercise(
        id = "u99_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "再次",
        targetPinyin = "zàicì",
        targetTranslation = "Sekali lagi",
        correctAnswer = "Sekali lagi",
        audioToSpeak = "再次",
        pictureOptions = listOf(
            PictureOption("u99_s2_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u99_s2_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u99_s2_p2_opt2_1", "Sekali lagi", "", R.drawable.art_rel_couple, true),
            PictureOption("u99_s2_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u99_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出现",
        targetPinyin = "chūxiàn",
        targetTranslation = "Muncul",
        correctAnswer = "Muncul",
        audioToSpeak = "出现",
        pictureOptions = listOf(
            PictureOption("u99_s2_p2_q3_pc1_opt3", "Muncul", "", R.drawable.art_pos_out, true),
            PictureOption("u99_s2_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u99_s2_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u99_s2_p2_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u99_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u99_s2_p2_m3_1", "出现", "chūxiàn", "Muncul"),
            MatchPairItem("u99_s2_p2_m3_2", "继续", "jìxù", "Melanjutkan"),
            MatchPairItem("u99_s2_p2_m3_3", "再次", "zàicì", "Sekali lagi")
        )
    ),

    Exercise(
        id = "u99_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Melanjutkan",
        sentenceWithBlank = "继续 (________)",
        targetHanzi = "继续",
        targetPinyin = "jìxù",
        correctAnswer = "jixu",
        keyboardKeys = listOf("j", "i", "x", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "继续"
    ),

    Exercise(
        id = "u99_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sekali lagi",
        sentenceWithBlank = "再次 (________)",
        targetHanzi = "再次",
        targetPinyin = "zàicì",
        correctAnswer = "zaici",
        keyboardKeys = listOf("z", "a", "i", "c", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "再次"
    ),

    Exercise(
        id = "u99_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "谢谢 大家 再次 来 参加 活动。",
        targetPinyin = "Xièxie dàjiā zàicì lái cānjiā huódòng.",
        targetTranslation = "Terima kasih semuanya telah datang lagi ke acara ini.",
        correctAnswer = "Terima kasih semuanya telah datang lagi ke acara ini.",
        audioToSpeak = "谢谢大家再次来参加活动。",
        options = listOf(
            "Terima kasih semuanya telah datang lagi ke acara ini.",
            "Istirahat lima menit, lalu kita lanjut belajar.",
            "Dia ingin menjadi guru.",
            "Pada saat itu aku tidak di rumah."
        )
    ),

    Exercise(
        id = "u99_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "休息 五分钟， 我们 继续 学习。",
        targetPinyin = "Xiūxi wǔfēnzhōng, wǒmen jìxù xuéxí.",
        targetTranslation = "Istirahat lima menit, lalu kita lanjut belajar.",
        correctAnswer = "Istirahat lima menit, lalu kita lanjut belajar.",
        illustrationRes = 0,
        audioToSpeak = "休息五分钟，我们继续学习。",
        options = listOf(
            "Istirahat lima menit, lalu kita lanjut belajar.",
            "Setelah pulang kelas aku pergi membeli buah.",
            "Saat itu cuaca sangat dingin, kami semua pulang.",
            "Dia sejak dulu tidak pernah terlambat."
        )
    ),

    Exercise(
        id = "u99_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Terima kasih semuanya telah datang lagi ke acara ini.",
        targetHanzi = "谢谢 大家 再次 来 参加 活动。",
        targetPinyin = "Xièxie dàjiā zàicì lái cānjiā huódòng.",
        wordChips = listOf("参加:cānjiā", "活动。:huódòng.", "谢谢:Xièxie", "再次:zàicì", "大家:dàjiā", "来:lái"),
        correctAnswer = "谢谢,大家,再次,来,参加,活动。",
        illustrationRes = 0,
        audioToSpeak = "谢谢大家再次来参加活动。"
    ),

    Exercise(
        id = "u99_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Istirahat lima menit, lalu kita lanjut belajar.",
        targetHanzi = "休息 五分钟， 我们 继续 学习。",
        targetPinyin = "Xiūxi wǔfēnzhōng, wǒmen jìxù xuéxí.",
        wordChips = listOf("五分钟，:wǔfēnzhōng,", "我们:wǒmen", "休息:Xiūxi", "学习。:xuéxí.", "继续:jìxù"),
        correctAnswer = "休息,五分钟，,我们,继续,学习。",
        audioToSpeak = "休息五分钟，我们继续学习。"
    )
)
