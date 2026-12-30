package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab183Stage5Part1Exercises = listOf(
    Exercise(
        id = "u183_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请系好安全带。",
        targetPinyin = "Qǐng jì hǎo ānquándài.",
        targetTranslation = "Silakan pasang sabuk pengaman dengan baik.",
        dialogueSpeakerText = "时间需要调整一下。",
        dialogueSpeakerPinyin = "Shíjiān xūyào tiáozhěng yíxià.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("系:jì", "好:hǎo", "请:Qǐng", "安全带。:ānquándài."),
        correctAnswer = "请,系,好,安全带。",
        audioToSpeak = "请系好安全带。"
    ),
    Exercise(
        id = "u183_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "时间需要调整一下。",
        targetPinyin = "Shíjiān xūyào tiáozhěng yíxià.",
        targetTranslation = "Waktunya perlu disesuaikan sebentar.",
        dialogueSpeakerText = "请系好安全带。",
        dialogueSpeakerPinyin = "Qǐng jì hǎo ānquándài.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("时间:Shíjiān", "一下。:yíxià.", "需要:xūyào", "调整:tiáozhěng"),
        correctAnswer = "时间,需要,调整,一下。",
        audioToSpeak = "时间需要调整一下。"
    ),
    Exercise(
        id = "u183_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请系好安全带。",
        targetPinyin = "Qǐng jì hǎo ānquándài.",
        targetTranslation = "Silakan pasang sabuk pengaman dengan baik.",
        sentenceWithBlank = "____ 系 好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "安全带。:ānquándài.", "系:jì", "好:hǎo"),
        correctAnswer = "请,安全带。",
        audioToSpeak = "请系好安全带。"
    ),
    Exercise(
        id = "u183_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "时间需要调整一下。",
        targetPinyin = "Shíjiān xūyào tiáozhěng yíxià.",
        targetTranslation = "Waktunya perlu disesuaikan sebentar.",
        sentenceWithBlank = "____ 需要 调整 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("时间:Shíjiān", "一下。:yíxià.", "需要:xūyào", "调整:tiáozhěng"),
        correctAnswer = "时间,一下。",
        audioToSpeak = "时间需要调整一下。"
    ),
    Exercise(
        id = "u183_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "调",
        targetPinyin = "tiáo",
        targetTranslation = "menyesuaikan, menyetel",
        correctAnswer = "menyesuaikan, menyetel",
        audioToSpeak = "调",
        pictureOptions = listOf(
            PictureOption("u183_s5_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u183_s5_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u183_s5_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u183_s5_p1_opt1_1", "menyesuaikan, menyetel", "", R.drawable.art_gram_compare_scale, true)
        )
    ),

    Exercise(
        id = "u183_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "调整",
        targetPinyin = "tiáozhěng",
        targetTranslation = "menyesuaikan, mengatur ulang",
        correctAnswer = "menyesuaikan, mengatur ulang",
        audioToSpeak = "调整",
        pictureOptions = listOf(
            PictureOption("u183_s5_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u183_s5_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u183_s5_p1_opt2_1", "menyesuaikan, mengatur ulang", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u183_s5_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u183_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "系",
        targetPinyin = "jì",
        targetTranslation = "mengikat, memasang",
        correctAnswer = "mengikat, memasang",
        audioToSpeak = "系",
        pictureOptions = listOf(
            PictureOption("u183_s5_p1_q3_pc1_opt1", "mengikat, memasang", "", R.drawable.art_edu_school, true),
            PictureOption("u183_s5_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u183_s5_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u183_s5_p1_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u183_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u183_s5_p1_m3_1", "调", "tiáo", "menyesuaikan, menyetel"),
            MatchPairItem("u183_s5_p1_m3_2", "调整", "tiáozhěng", "menyesuaikan, mengatur ulang"),
            MatchPairItem("u183_s5_p1_m3_3", "系", "jì", "mengikat, memasang")
        )
    ),

    Exercise(
        id = "u183_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyesuaikan, menyetel",
        sentenceWithBlank = "调 (________)",
        targetHanzi = "调",
        targetPinyin = "tiáo",
        correctAnswer = "tiao",
        keyboardKeys = listOf("t", "i", "a", "o", "e", "u", "n", "g", "h", "s", "l", "m"),
        audioToSpeak = "调"
    ),

    Exercise(
        id = "u183_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyesuaikan, mengatur ulang",
        sentenceWithBlank = "调整 (________)",
        targetHanzi = "调整",
        targetPinyin = "tiáozhěng",
        correctAnswer = "tiaozheng",
        keyboardKeys = listOf("t", "i", "a", "o", "z", "h", "e", "n", "g", "u", "s", "l"),
        audioToSpeak = "调整"
    ),

    Exercise(
        id = "u183_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 系 好 安全带。",
        targetPinyin = "Qǐng jì hǎo ānquándài.",
        targetTranslation = "Silakan pasang sabuk pengaman dengan baik.",
        correctAnswer = "Silakan pasang sabuk pengaman dengan baik.",
        audioToSpeak = "请系好安全带。",
        options = listOf(
            "Silakan pasang sabuk pengaman dengan baik.",
            "Beberapa hari ini hujan berturut-turut sangat dingin.",
            "Guru membagi tugas.",
            "Rencana sedang berjalan maju dengan lancar."
        )
    ),

    Exercise(
        id = "u183_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "时间 需要 调整 一下。",
        targetPinyin = "Shíjiān xūyào tiáozhěng yíxià.",
        targetTranslation = "Waktunya perlu disesuaikan sebentar.",
        correctAnswer = "Waktunya perlu disesuaikan sebentar.",
        illustrationRes = 0,
        audioToSpeak = "时间需要调整一下。",
        options = listOf(
            "Waktunya perlu disesuaikan sebentar.",
            "Tolong kecilkan suaranya sedikit.",
            "Adik laki-laki sudah bisa mengikat tali sepatu sendiri.",
            "Kami bergaul dengan sangat baik."
        )
    ),

    Exercise(
        id = "u183_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan pasang sabuk pengaman dengan baik.",
        targetHanzi = "请 系 好 安全带。",
        targetPinyin = "Qǐng jì hǎo ānquándài.",
        wordChips = listOf("系:jì", "好:hǎo", "请:Qǐng", "安全带。:ānquándài."),
        correctAnswer = "请,系,好,安全带。",
        illustrationRes = 0,
        audioToSpeak = "请系好安全带。"
    ),

    Exercise(
        id = "u183_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Waktunya perlu disesuaikan sebentar.",
        targetHanzi = "时间 需要 调整 一下。",
        targetPinyin = "Shíjiān xūyào tiáozhěng yíxià.",
        wordChips = listOf("时间:Shíjiān", "一下。:yíxià.", "需要:xūyào", "调整:tiáozhěng"),
        correctAnswer = "时间,需要,调整,一下。",
        audioToSpeak = "时间需要调整一下。"
    )
)

val bab183Stage5Part2Exercises = listOf(
    Exercise(
        id = "u183_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "调整",
        targetPinyin = "tiáozhěng",
        targetTranslation = "menyesuaikan, mengatur ulang",
        correctAnswer = "menyesuaikan, mengatur ulang",
        audioToSpeak = "调整",
        pictureOptions = listOf(
            PictureOption("u183_s5_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u183_s5_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u183_s5_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u183_s5_p2_opt1_1", "menyesuaikan, mengatur ulang", "", R.drawable.art_gram_compare_scale, true)
        )
    ),

    Exercise(
        id = "u183_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "系",
        targetPinyin = "jì",
        targetTranslation = "mengikat, memasang",
        correctAnswer = "mengikat, memasang",
        audioToSpeak = "系",
        pictureOptions = listOf(
            PictureOption("u183_s5_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u183_s5_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u183_s5_p2_opt2_1", "mengikat, memasang", "", R.drawable.art_body_hair, true),
            PictureOption("u183_s5_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u183_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "调",
        targetPinyin = "tiáo",
        targetTranslation = "menyesuaikan, menyetel",
        correctAnswer = "menyesuaikan, menyetel",
        audioToSpeak = "调",
        pictureOptions = listOf(
            PictureOption("u183_s5_p2_q3_pc1_opt4", "menyesuaikan, menyetel", "", R.drawable.art_hobby_painting, true),
            PictureOption("u183_s5_p2_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u183_s5_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u183_s5_p2_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u183_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u183_s5_p2_m3_1", "调", "tiáo", "menyesuaikan, menyetel"),
            MatchPairItem("u183_s5_p2_m3_2", "调整", "tiáozhěng", "menyesuaikan, mengatur ulang"),
            MatchPairItem("u183_s5_p2_m3_3", "系", "jì", "mengikat, memasang")
        )
    ),

    Exercise(
        id = "u183_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyesuaikan, mengatur ulang",
        sentenceWithBlank = "调整 (________)",
        targetHanzi = "调整",
        targetPinyin = "tiáozhěng",
        correctAnswer = "tiaozheng",
        keyboardKeys = listOf("t", "i", "a", "o", "z", "h", "e", "n", "g", "u", "s", "l"),
        audioToSpeak = "调整"
    ),

    Exercise(
        id = "u183_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengikat, memasang",
        sentenceWithBlank = "系 (________)",
        targetHanzi = "系",
        targetPinyin = "jì",
        correctAnswer = "ji",
        keyboardKeys = listOf("j", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "系"
    ),

    Exercise(
        id = "u183_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 把 声音 调 小 一点儿。",
        targetPinyin = "Qǐng bǎ shēngyīn tiáo xiǎo yìdiǎnr.",
        targetTranslation = "Tolong kecilkan suaranya sedikit.",
        correctAnswer = "Tolong kecilkan suaranya sedikit.",
        audioToSpeak = "请把声音调小一点儿。",
        options = listOf(
            "Tolong kecilkan suaranya sedikit.",
            "Guru membagi tugas.",
            "Rencana sedang berjalan maju dengan lancar.",
            "Semua orang bersama-sama mendorong proyek ini."
        )
    ),

    Exercise(
        id = "u183_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "弟弟 已经 会 自己 系 鞋带。",
        targetPinyin = "Dìdi yǐjīng huì zìjǐ jì xiédài.",
        targetTranslation = "Adik laki-laki sudah bisa mengikat tali sepatu sendiri.",
        correctAnswer = "Adik laki-laki sudah bisa mengikat tali sepatu sendiri.",
        illustrationRes = 0,
        audioToSpeak = "弟弟已经会自己系鞋带。",
        options = listOf(
            "Adik laki-laki sudah bisa mengikat tali sepatu sendiri.",
            "Tolong kecilkan suaranya sedikit.",
            "Kami bergaul dengan sangat baik.",
            "Interaksi di kelas sangat menarik."
        )
    ),

    Exercise(
        id = "u183_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong kecilkan suaranya sedikit.",
        targetHanzi = "请 把 声音 调 小 一点儿。",
        targetPinyin = "Qǐng bǎ shēngyīn tiáo xiǎo yìdiǎnr.",
        wordChips = listOf("调:tiáo", "把:bǎ", "小:xiǎo", "请:Qǐng", "声音:shēngyīn", "一点儿。:yìdiǎnr."),
        correctAnswer = "请,把,声音,调,小,一点儿。",
        illustrationRes = 0,
        audioToSpeak = "请把声音调小一点儿。"
    ),

    Exercise(
        id = "u183_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adik laki-laki sudah bisa mengikat tali sepatu sendiri.",
        targetHanzi = "弟弟 已经 会 自己 系 鞋带。",
        targetPinyin = "Dìdi yǐjīng huì zìjǐ jì xiédài.",
        wordChips = listOf("自己:zìjǐ", "已经:yǐjīng", "鞋带。:xiédài.", "弟弟:Dìdi", "会:huì", "系:jì"),
        correctAnswer = "弟弟,已经,会,自己,系,鞋带。",
        audioToSpeak = "弟弟已经会自己系鞋带。"
    )
)
