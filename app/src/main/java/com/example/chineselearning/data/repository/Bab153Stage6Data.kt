package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab153Stage6Part1Exercises = listOf(
    Exercise(
        id = "u153_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我删除了旧照片。",
        targetPinyin = "Wǒ shānchú le jiù zhàopiàn.",
        targetTranslation = "Saya sudah menghapus foto lama.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("删除:shānchú", "我:Wǒ", "旧:jiù", "照片。:zhàopiàn.", "了:le"),
        correctAnswer = "我,删除,了,旧,照片。",
        audioToSpeak = "我删除了旧照片。"
    ),
    Exercise(
        id = "u153_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天难得放假。",
        targetPinyin = "Jīntiān nándé fàngjià.",
        targetTranslation = "Hari ini langka sekali bisa libur.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("放假。:fàngjià.", "难得:nándé", "今天:Jīntiān"),
        correctAnswer = "今天,难得,放假。",
        audioToSpeak = "今天难得放假。"
    ),
    Exercise(
        id = "u153_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我删除了旧照片。",
        targetPinyin = "Wǒ shānchú le jiù zhàopiàn.",
        targetTranslation = "Saya sudah menghapus foto lama.",
        sentenceWithBlank = "____ 删除 了 旧 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "照片。:zhàopiàn.", "删除:shānchú", "旧:jiù"),
        correctAnswer = "我,照片。",
        audioToSpeak = "我删除了旧照片。"
    ),
    Exercise(
        id = "u153_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天难得放假。",
        targetPinyin = "Jīntiān nándé fàngjià.",
        targetTranslation = "Hari ini langka sekali bisa libur.",
        sentenceWithBlank = "____ 难得 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "放假。:fàngjià.", "难得:nándé", "删除:shānchú"),
        correctAnswer = "今天,放假。",
        audioToSpeak = "今天难得放假。"
    ),
    Exercise(
        id = "u153_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "删除",
        targetPinyin = "shānchú",
        targetTranslation = "Menghapus",
        correctAnswer = "Menghapus",
        audioToSpeak = "删除",
        pictureOptions = listOf(
            PictureOption("u153_s6_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u153_s6_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u153_s6_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u153_s6_p1_opt1_1", "Menghapus", "", R.drawable.art_edu_classroom, true)
        )
    ),

    Exercise(
        id = "u153_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "伸",
        targetPinyin = "shēn",
        targetTranslation = "Mengulurkan / meregangkan",
        correctAnswer = "Mengulurkan / meregangkan",
        audioToSpeak = "伸",
        pictureOptions = listOf(
            PictureOption("u153_s6_p1_opt2_1", "Mengulurkan / meregangkan", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u153_s6_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u153_s6_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u153_s6_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u153_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难得",
        targetPinyin = "nándé",
        targetTranslation = "Langka / sulit didapat",
        correctAnswer = "Langka / sulit didapat",
        audioToSpeak = "难得",
        pictureOptions = listOf(
            PictureOption("u153_s6_p1_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u153_s6_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u153_s6_p1_q3_pc1_opt4", "Langka / sulit didapat", "", R.drawable.art_log_question, true),
            PictureOption("u153_s6_p1_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u153_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u153_s6_p1_m3_1", "删除", "shānchú", "Menghapus"),
            MatchPairItem("u153_s6_p1_m3_2", "伸", "shēn", "Mengulurkan / meregangkan"),
            MatchPairItem("u153_s6_p1_m3_3", "难得", "nándé", "Langka / sulit didapat")
        )
    ),

    Exercise(
        id = "u153_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menghapus",
        sentenceWithBlank = "删除 (________)",
        targetHanzi = "删除",
        targetPinyin = "shānchú",
        correctAnswer = "shanchu",
        keyboardKeys = listOf("s", "h", "a", "n", "c", "u", "e", "i", "o", "g", "t", "l"),
        audioToSpeak = "删除"
    ),

    Exercise(
        id = "u153_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengulurkan / meregangkan",
        sentenceWithBlank = "伸 (________)",
        targetHanzi = "伸",
        targetPinyin = "shēn",
        correctAnswer = "shen",
        keyboardKeys = listOf("s", "h", "e", "n", "a", "i", "o", "u", "g", "t", "l", "m"),
        audioToSpeak = "伸"
    ),

    Exercise(
        id = "u153_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 删除 了 旧 照片。",
        targetPinyin = "Wǒ shānchú le jiù zhàopiàn.",
        targetTranslation = "Saya sudah menghapus foto lama.",
        correctAnswer = "Saya sudah menghapus foto lama.",
        audioToSpeak = "我删除了旧照片。",
        options = listOf(
            "Saya sudah menghapus foto lama.",
            "Jalan ini sangat rata.",
            "Kedalaman kolam renang ini dua meter.",
            "Tolong gambar garis lurus pakai penggaris."
        )
    ),

    Exercise(
        id = "u153_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今天 难得 放假。",
        targetPinyin = "Jīntiān nándé fàngjià.",
        targetTranslation = "Hari ini langka sekali bisa libur.",
        correctAnswer = "Hari ini langka sekali bisa libur.",
        illustrationRes = 0,
        audioToSpeak = "今天难得放假。",
        options = listOf(
            "Hari ini langka sekali bisa libur.",
            "Saya sudah menghapus foto lama.",
            "Dia mengulurkan tangan berjabat tangan dengan saya.",
            "Kesempatan sebagus ini sangat langka."
        )
    ),

    Exercise(
        id = "u153_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sudah menghapus foto lama.",
        targetHanzi = "我 删除 了 旧 照片。",
        targetPinyin = "Wǒ shānchú le jiù zhàopiàn.",
        wordChips = listOf("删除:shānchú", "我:Wǒ", "旧:jiù", "照片。:zhàopiàn.", "了:le"),
        correctAnswer = "我,删除,了,旧,照片。",
        illustrationRes = 0,
        audioToSpeak = "我删除了旧照片。"
    ),

    Exercise(
        id = "u153_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari ini langka sekali bisa libur.",
        targetHanzi = "今天 难得 放假。",
        targetPinyin = "Jīntiān nándé fàngjià.",
        wordChips = listOf("放假。:fàngjià.", "难得:nándé", "今天:Jīntiān"),
        correctAnswer = "今天,难得,放假。",
        audioToSpeak = "今天难得放假。"
    )
)

val bab153Stage6Part2Exercises = listOf(
    Exercise(
        id = "u153_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "伸",
        targetPinyin = "shēn",
        targetTranslation = "Mengulurkan / meregangkan",
        correctAnswer = "Mengulurkan / meregangkan",
        audioToSpeak = "伸",
        pictureOptions = listOf(
            PictureOption("u153_s6_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u153_s6_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u153_s6_p2_opt1_1", "Mengulurkan / meregangkan", "", R.drawable.art_digi_internet, true),
            PictureOption("u153_s6_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u153_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难得",
        targetPinyin = "nándé",
        targetTranslation = "Langka / sulit didapat",
        correctAnswer = "Langka / sulit didapat",
        audioToSpeak = "难得",
        pictureOptions = listOf(
            PictureOption("u153_s6_p2_opt2_1", "Langka / sulit didapat", "", R.drawable.art_log_question, true),
            PictureOption("u153_s6_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u153_s6_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u153_s6_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u153_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "删除",
        targetPinyin = "shānchú",
        targetTranslation = "Menghapus",
        correctAnswer = "Menghapus",
        audioToSpeak = "删除",
        pictureOptions = listOf(
            PictureOption("u153_s6_p2_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u153_s6_p2_q3_pc1_opt3", "Menghapus", "", R.drawable.art_edu_classroom, true),
            PictureOption("u153_s6_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u153_s6_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u153_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u153_s6_p2_m3_1", "删除", "shānchú", "Menghapus"),
            MatchPairItem("u153_s6_p2_m3_2", "伸", "shēn", "Mengulurkan / meregangkan"),
            MatchPairItem("u153_s6_p2_m3_3", "难得", "nándé", "Langka / sulit didapat")
        )
    ),

    Exercise(
        id = "u153_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengulurkan / meregangkan",
        sentenceWithBlank = "伸 (________)",
        targetHanzi = "伸",
        targetPinyin = "shēn",
        correctAnswer = "shen",
        keyboardKeys = listOf("s", "h", "e", "n", "a", "i", "o", "u", "g", "t", "l", "m"),
        audioToSpeak = "伸"
    ),

    Exercise(
        id = "u153_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Langka / sulit didapat",
        sentenceWithBlank = "难得 (________)",
        targetHanzi = "难得",
        targetPinyin = "nándé",
        correctAnswer = "nande",
        keyboardKeys = listOf("n", "a", "d", "e", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "难得"
    ),

    Exercise(
        id = "u153_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 伸出 手 和 我 握手。",
        targetPinyin = "Tā shēnchū shǒu hé wǒ wòshǒu.",
        targetTranslation = "Dia mengulurkan tangan berjabat tangan dengan saya.",
        correctAnswer = "Dia mengulurkan tangan berjabat tangan dengan saya.",
        audioToSpeak = "他伸出手和我握手。",
        options = listOf(
            "Dia mengulurkan tangan berjabat tangan dengan saya.",
            "Kedalaman kolam renang ini dua meter.",
            "Tolong gambar garis lurus pakai penggaris.",
            "Mobil tiba-tiba mempercepat laju."
        )
    ),

    Exercise(
        id = "u153_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这么 好 的 机会 非常 难得。",
        targetPinyin = "Zhème hǎo de jīhuì fēicháng nándé.",
        targetTranslation = "Kesempatan sebagus ini sangat langka.",
        correctAnswer = "Kesempatan sebagus ini sangat langka.",
        illustrationRes = 0,
        audioToSpeak = "这么好的机会非常难得。",
        options = listOf(
            "Kesempatan sebagus ini sangat langka.",
            "Hari ini langka sekali bisa libur.",
            "Dia mengulurkan tangan berjabat tangan dengan saya.",
            "Dia belakangan ini sedang diet."
        )
    ),

    Exercise(
        id = "u153_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia mengulurkan tangan berjabat tangan dengan saya.",
        targetHanzi = "他 伸出 手 和 我 握手。",
        targetPinyin = "Tā shēnchū shǒu hé wǒ wòshǒu.",
        wordChips = listOf("握手。:wòshǒu.", "手:shǒu", "和:hé", "伸出:shēnchū", "他:Tā", "我:wǒ"),
        correctAnswer = "他,伸出,手,和,我,握手。",
        illustrationRes = 0,
        audioToSpeak = "他伸出手和我握手。"
    ),

    Exercise(
        id = "u153_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kesempatan sebagus ini sangat langka.",
        targetHanzi = "这么 好 的 机会 非常 难得。",
        targetPinyin = "Zhème hǎo de jīhuì fēicháng nándé.",
        wordChips = listOf("的:de", "好:hǎo", "非常:fēicháng", "机会:jīhuì", "难得。:nándé.", "这么:Zhème"),
        correctAnswer = "这么,好,的,机会,非常,难得。",
        audioToSpeak = "这么好的机会非常难得。"
    )
)
