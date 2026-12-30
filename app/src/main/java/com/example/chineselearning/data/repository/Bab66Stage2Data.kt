package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab66Stage2Part1Exercises = listOf(
    Exercise(
        id = "u66_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "明天我去面试。",
        targetPinyin = "Míngtiān wǒ qù miànshì.",
        targetTranslation = "Besok saya pergi wawancara.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("明天:Míngtiān", "我:wǒ", "面试。:miànshì.", "去:qù"),
        correctAnswer = "明天,我,去,面试。",
        audioToSpeak = "明天我去面试。"
    ),
    Exercise(
        id = "u66_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他的条件合格。",
        targetPinyin = "Tāde tiáojiàn hégé.",
        targetTranslation = "Syaratnya memenuhi kriteria.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("他的:Tāde", "合格。:hégé.", "条件:tiáojiàn"),
        correctAnswer = "他的,条件,合格。",
        audioToSpeak = "他的条件合格。"
    ),
    Exercise(
        id = "u66_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "明天我去面试。",
        targetPinyin = "Míngtiān wǒ qù miànshì.",
        targetTranslation = "Besok saya pergi wawancara.",
        sentenceWithBlank = "____ 我 去 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("明天:Míngtiān", "面试。:miànshì.", "我:wǒ", "去:qù"),
        correctAnswer = "明天,面试。",
        audioToSpeak = "明天我去面试。"
    ),
    Exercise(
        id = "u66_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他的条件合格。",
        targetPinyin = "Tāde tiáojiàn hégé.",
        targetTranslation = "Syaratnya memenuhi kriteria.",
        sentenceWithBlank = "____ 条件 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他的:Tāde", "合格。:hégé.", "条件:tiáojiàn", "明天:Míngtiān"),
        correctAnswer = "他的,合格。",
        audioToSpeak = "他的条件合格。"
    ),
    Exercise(
        id = "u66_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "面试",
        targetPinyin = "miànshì",
        targetTranslation = "Wawancara",
        correctAnswer = "Wawancara",
        audioToSpeak = "面试",
        pictureOptions = listOf(
            PictureOption("u66_s2_p1_opt1_1", "Wawancara", "", R.drawable.art_food_noodles, true),
            PictureOption("u66_s2_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u66_s2_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u66_s2_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u66_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "条件",
        targetPinyin = "tiáojiàn",
        targetTranslation = "Syarat / kondisi",
        correctAnswer = "Syarat / kondisi",
        audioToSpeak = "条件",
        pictureOptions = listOf(
            PictureOption("u66_s2_p1_opt2_1", "Syarat / kondisi", "", R.drawable.art_pos_in, true),
            PictureOption("u66_s2_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u66_s2_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u66_s2_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u66_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "合格",
        targetPinyin = "hégé",
        targetTranslation = "Memenuhi syarat",
        correctAnswer = "Memenuhi syarat",
        audioToSpeak = "合格",
        pictureOptions = listOf(
            PictureOption("u66_s2_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u66_s2_p1_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u66_s2_p1_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u66_s2_p1_q3_pc1_opt3", "Memenuhi syarat", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u66_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u66_s2_p1_m3_1", "面试", "miànshì", "Wawancara"),
            MatchPairItem("u66_s2_p1_m3_2", "条件", "tiáojiàn", "Syarat / kondisi"),
            MatchPairItem("u66_s2_p1_m3_3", "合格", "hégé", "Memenuhi syarat")
        )
    ),

    Exercise(
        id = "u66_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Wawancara",
        sentenceWithBlank = "面试 (________)",
        targetHanzi = "面试",
        targetPinyin = "miànshì",
        correctAnswer = "mianshi",
        keyboardKeys = listOf("m", "i", "a", "n", "s", "h", "e", "o", "u", "g", "t", "l"),
        audioToSpeak = "面试"
    ),

    Exercise(
        id = "u66_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Syarat / kondisi",
        sentenceWithBlank = "条件 (________)",
        targetHanzi = "条件",
        targetPinyin = "tiáojiàn",
        correctAnswer = "tiaojian",
        keyboardKeys = listOf("t", "i", "a", "o", "j", "n", "e", "u", "g", "h", "s", "l"),
        audioToSpeak = "条件"
    ),

    Exercise(
        id = "u66_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明天 我 去 面试。",
        targetPinyin = "Míngtiān wǒ qù miànshì.",
        targetTranslation = "Besok saya pergi wawancara.",
        correctAnswer = "Besok saya pergi wawancara.",
        audioToSpeak = "明天我去面试。",
        options = listOf(
            "Besok saya pergi wawancara.",
            "Apakah wawancaramu sudah siap?",
            "Dia sepenuhnya memenuhi syarat rekrutmen.",
            "Gajinya sangat tinggi."
        )
    ),

    Exercise(
        id = "u66_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他的 条件 合格。",
        targetPinyin = "Tāde tiáojiàn hégé.",
        targetTranslation = "Syaratnya memenuhi kriteria.",
        correctAnswer = "Syaratnya memenuhi kriteria.",
        illustrationRes = 0,
        audioToSpeak = "他的条件合格。",
        options = listOf(
            "Syaratnya memenuhi kriteria.",
            "Silakan bayar biayanya.",
            "Olahraga punya banyak manfaat bagi tubuh.",
            "Perusahaan membayar gaji tepat waktu setiap bulan."
        )
    ),

    Exercise(
        id = "u66_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Besok saya pergi wawancara.",
        targetHanzi = "明天 我 去 面试。",
        targetPinyin = "Míngtiān wǒ qù miànshì.",
        wordChips = listOf("明天:Míngtiān", "我:wǒ", "面试。:miànshì.", "去:qù"),
        correctAnswer = "明天,我,去,面试。",
        illustrationRes = 0,
        audioToSpeak = "明天我去面试。"
    ),

    Exercise(
        id = "u66_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Syaratnya memenuhi kriteria.",
        targetHanzi = "他的 条件 合格。",
        targetPinyin = "Tāde tiáojiàn hégé.",
        wordChips = listOf("他的:Tāde", "合格。:hégé.", "条件:tiáojiàn"),
        correctAnswer = "他的,条件,合格。",
        audioToSpeak = "他的条件合格。"
    )
)

val bab66Stage2Part2Exercises = listOf(
    Exercise(
        id = "u66_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "条件",
        targetPinyin = "tiáojiàn",
        targetTranslation = "Syarat / kondisi",
        correctAnswer = "Syarat / kondisi",
        audioToSpeak = "条件",
        pictureOptions = listOf(
            PictureOption("u66_s2_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u66_s2_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u66_s2_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u66_s2_p2_opt1_1", "Syarat / kondisi", "", R.drawable.art_pos_in, true)
        )
    ),

    Exercise(
        id = "u66_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "合格",
        targetPinyin = "hégé",
        targetTranslation = "Memenuhi syarat",
        correctAnswer = "Memenuhi syarat",
        audioToSpeak = "合格",
        pictureOptions = listOf(
            PictureOption("u66_s2_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u66_s2_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u66_s2_p2_opt2_1", "Memenuhi syarat", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u66_s2_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u66_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "面试",
        targetPinyin = "miànshì",
        targetTranslation = "Wawancara",
        correctAnswer = "Wawancara",
        audioToSpeak = "面试",
        pictureOptions = listOf(
            PictureOption("u66_s2_p2_q3_pc1_opt4", "Wawancara", "", R.drawable.art_food_noodles, true),
            PictureOption("u66_s2_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u66_s2_p2_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u66_s2_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u66_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u66_s2_p2_m3_1", "面试", "miànshì", "Wawancara"),
            MatchPairItem("u66_s2_p2_m3_2", "条件", "tiáojiàn", "Syarat / kondisi"),
            MatchPairItem("u66_s2_p2_m3_3", "合格", "hégé", "Memenuhi syarat")
        )
    ),

    Exercise(
        id = "u66_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Syarat / kondisi",
        sentenceWithBlank = "条件 (________)",
        targetHanzi = "条件",
        targetPinyin = "tiáojiàn",
        correctAnswer = "tiaojian",
        keyboardKeys = listOf("t", "i", "a", "o", "j", "n", "e", "u", "g", "h", "s", "l"),
        audioToSpeak = "条件"
    ),

    Exercise(
        id = "u66_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memenuhi syarat",
        sentenceWithBlank = "合格 (________)",
        targetHanzi = "合格",
        targetPinyin = "hégé",
        correctAnswer = "hege",
        keyboardKeys = listOf("h", "e", "g", "a", "i", "o", "u", "n", "s", "t", "l", "m"),
        audioToSpeak = "合格"
    ),

    Exercise(
        id = "u66_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你的 面试 准备好 了 吗？",
        targetPinyin = "Nǐde miànshì zhǔnbèihǎo le ma?",
        targetTranslation = "Apakah wawancaramu sudah siap?",
        correctAnswer = "Apakah wawancaramu sudah siap?",
        audioToSpeak = "你的面试准备好了吗？",
        options = listOf(
            "Apakah wawancaramu sudah siap?",
            "Dia sepenuhnya memenuhi syarat rekrutmen.",
            "Gajinya sangat tinggi.",
            "Silakan bayar biayanya."
        )
    ),

    Exercise(
        id = "u66_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 完全 符合 招聘 条件。",
        targetPinyin = "Tā wánquán fúhé zhāopìn tiáojiàn.",
        targetTranslation = "Dia sepenuhnya memenuhi syarat rekrutmen.",
        correctAnswer = "Dia sepenuhnya memenuhi syarat rekrutmen.",
        illustrationRes = 0,
        audioToSpeak = "他完全符合招聘条件。",
        options = listOf(
            "Dia sepenuhnya memenuhi syarat rekrutmen.",
            "Olahraga punya banyak manfaat bagi tubuh.",
            "Perusahaan membayar gaji tepat waktu setiap bulan.",
            "Saya bisa menggunakan komputer."
        )
    ),

    Exercise(
        id = "u66_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Apakah wawancaramu sudah siap?",
        targetHanzi = "你的 面试 准备好 了 吗？",
        targetPinyin = "Nǐde miànshì zhǔnbèihǎo le ma?",
        wordChips = listOf("面试:miànshì", "了:le", "吗？:ma?", "你的:Nǐde", "准备好:zhǔnbèihǎo"),
        correctAnswer = "你的,面试,准备好,了,吗？",
        illustrationRes = 0,
        audioToSpeak = "你的面试准备好了吗？"
    ),

    Exercise(
        id = "u66_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sepenuhnya memenuhi syarat rekrutmen.",
        targetHanzi = "他 完全 符合 招聘 条件。",
        targetPinyin = "Tā wánquán fúhé zhāopìn tiáojiàn.",
        wordChips = listOf("条件。:tiáojiàn.", "他:Tā", "完全:wánquán", "招聘:zhāopìn", "符合:fúhé"),
        correctAnswer = "他,完全,符合,招聘,条件。",
        audioToSpeak = "他完全符合招聘条件。"
    )
)
