package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab175Stage2Part1Exercises = listOf(
    Exercise(
        id = "u175_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我喜欢户外运动。",
        targetPinyin = "Wǒ xǐhuan hùwài yùndòng.",
        targetTranslation = "Saya suka olahraga luar ruangan.",
        dialogueSpeakerText = "我也很喜欢！",
        dialogueSpeakerPinyin = "Wǒ yě hěn xǐhuan!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("户外:hùwài", "我:Wǒ", "喜欢:xǐhuan", "运动。:yùndòng."),
        correctAnswer = "我,喜欢,户外,运动。",
        audioToSpeak = "我喜欢户外运动。"
    ),
    Exercise(
        id = "u175_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这家饭店很高档。",
        targetPinyin = "Zhèjiā fàndiàn hěn gāodàng.",
        targetTranslation = "Restoran ini sangat mewah.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这家:Zhèjiā", "高档。:gāodàng.", "很:hěn", "饭店:fàndiàn"),
        correctAnswer = "这家,饭店,很,高档。",
        audioToSpeak = "这家饭店很高档。"
    ),
    Exercise(
        id = "u175_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我喜欢户外运动。",
        targetPinyin = "Wǒ xǐhuan hùwài yùndòng.",
        targetTranslation = "Saya suka olahraga luar ruangan.",
        sentenceWithBlank = "____ 喜欢 户外 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "运动。:yùndòng.", "户外:hùwài", "喜欢:xǐhuan"),
        correctAnswer = "我,运动。",
        audioToSpeak = "我喜欢户外运动。"
    ),
    Exercise(
        id = "u175_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这家饭店很高档。",
        targetPinyin = "Zhèjiā fàndiàn hěn gāodàng.",
        targetTranslation = "Restoran ini sangat mewah.",
        sentenceWithBlank = "____ 饭店 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这家:Zhèjiā", "高档。:gāodàng.", "很:hěn", "饭店:fàndiàn"),
        correctAnswer = "这家,高档。",
        audioToSpeak = "这家饭店很高档。"
    ),
    Exercise(
        id = "u175_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "游览",
        targetPinyin = "yóulǎn",
        targetTranslation = "Berwisata / berkunjung",
        correctAnswer = "Berwisata / berkunjung",
        audioToSpeak = "游览",
        pictureOptions = listOf(
            PictureOption("u175_s2_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u175_s2_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u175_s2_p1_opt1_1", "Berwisata / berkunjung", "", R.drawable.art_tour_travel, true),
            PictureOption("u175_s2_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u175_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "户外",
        targetPinyin = "hùwài",
        targetTranslation = "Luar ruangan",
        correctAnswer = "Luar ruangan",
        audioToSpeak = "户外",
        pictureOptions = listOf(
            PictureOption("u175_s2_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u175_s2_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u175_s2_p1_opt2_1", "Luar ruangan", "", R.drawable.art_pos_out, true),
            PictureOption("u175_s2_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u175_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高档",
        targetPinyin = "gāodàng",
        targetTranslation = "Kelas atas / mewah",
        correctAnswer = "Kelas atas / mewah",
        audioToSpeak = "高档",
        pictureOptions = listOf(
            PictureOption("u175_s2_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u175_s2_p1_q3_pc1_opt2", "Kelas atas / mewah", "", R.drawable.art_pos_up, true),
            PictureOption("u175_s2_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u175_s2_p1_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u175_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u175_s2_p1_m3_1", "游览", "yóulǎn", "Berwisata / berkunjung"),
            MatchPairItem("u175_s2_p1_m3_2", "户外", "hùwài", "Luar ruangan"),
            MatchPairItem("u175_s2_p1_m3_3", "高档", "gāodàng", "Kelas atas / mewah")
        )
    ),

    Exercise(
        id = "u175_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berwisata / berkunjung",
        sentenceWithBlank = "游览 (________)",
        targetHanzi = "游览",
        targetPinyin = "yóulǎn",
        correctAnswer = "youlan",
        keyboardKeys = listOf("y", "o", "u", "l", "a", "n", "e", "i", "g", "h", "s", "t"),
        audioToSpeak = "游览"
    ),

    Exercise(
        id = "u175_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Luar ruangan",
        sentenceWithBlank = "户外 (________)",
        targetHanzi = "户外",
        targetPinyin = "hùwài",
        correctAnswer = "huwai",
        keyboardKeys = listOf("h", "u", "w", "a", "i", "e", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "户外"
    ),

    Exercise(
        id = "u175_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 喜欢 户外 运动。",
        targetPinyin = "Wǒ xǐhuan hùwài yùndòng.",
        targetTranslation = "Saya suka olahraga luar ruangan.",
        correctAnswer = "Saya suka olahraga luar ruangan.",
        audioToSpeak = "我喜欢户外运动。",
        options = listOf(
            "Saya suka olahraga luar ruangan.",
            "Kemarin kami berwisata ke Tembok Besar Beijing.",
            "Akhir pekan semua orang suka bermain di luar ruangan.",
            "Ini adalah kartu nama saya."
        )
    ),

    Exercise(
        id = "u175_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这家 饭店 很 高档。",
        targetPinyin = "Zhèjiā fàndiàn hěn gāodàng.",
        targetTranslation = "Restoran ini sangat mewah.",
        correctAnswer = "Restoran ini sangat mewah.",
        illustrationRes = 0,
        audioToSpeak = "这家饭店很高档。",
        options = listOf(
            "Restoran ini sangat mewah.",
            "Kami saling bertukar hadiah.",
            "Saya sangat suka bergaul dengan orang yang ramah.",
            "Setelah bertemu mereka saling bertukar kartu nama."
        )
    ),

    Exercise(
        id = "u175_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya suka olahraga luar ruangan.",
        targetHanzi = "我 喜欢 户外 运动。",
        targetPinyin = "Wǒ xǐhuan hùwài yùndòng.",
        wordChips = listOf("户外:hùwài", "我:Wǒ", "喜欢:xǐhuan", "运动。:yùndòng."),
        correctAnswer = "我,喜欢,户外,运动。",
        illustrationRes = 0,
        audioToSpeak = "我喜欢户外运动。"
    ),

    Exercise(
        id = "u175_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Restoran ini sangat mewah.",
        targetHanzi = "这家 饭店 很 高档。",
        targetPinyin = "Zhèjiā fàndiàn hěn gāodàng.",
        wordChips = listOf("这家:Zhèjiā", "高档。:gāodàng.", "很:hěn", "饭店:fàndiàn"),
        correctAnswer = "这家,饭店,很,高档。",
        audioToSpeak = "这家饭店很高档。"
    )
)

val bab175Stage2Part2Exercises = listOf(
    Exercise(
        id = "u175_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "户外",
        targetPinyin = "hùwài",
        targetTranslation = "Luar ruangan",
        correctAnswer = "Luar ruangan",
        audioToSpeak = "户外",
        pictureOptions = listOf(
            PictureOption("u175_s2_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u175_s2_p2_opt1_1", "Luar ruangan", "", R.drawable.art_pos_out, true),
            PictureOption("u175_s2_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u175_s2_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u175_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高档",
        targetPinyin = "gāodàng",
        targetTranslation = "Kelas atas / mewah",
        correctAnswer = "Kelas atas / mewah",
        audioToSpeak = "高档",
        pictureOptions = listOf(
            PictureOption("u175_s2_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u175_s2_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u175_s2_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u175_s2_p2_opt2_1", "Kelas atas / mewah", "", R.drawable.art_pos_up, true)
        )
    ),

    Exercise(
        id = "u175_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "游览",
        targetPinyin = "yóulǎn",
        targetTranslation = "Berwisata / berkunjung",
        correctAnswer = "Berwisata / berkunjung",
        audioToSpeak = "游览",
        pictureOptions = listOf(
            PictureOption("u175_s2_p2_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u175_s2_p2_q3_pc1_opt4", "Berwisata / berkunjung", "", R.drawable.art_tour_travel, true),
            PictureOption("u175_s2_p2_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u175_s2_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u175_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u175_s2_p2_m3_1", "游览", "yóulǎn", "Berwisata / berkunjung"),
            MatchPairItem("u175_s2_p2_m3_2", "户外", "hùwài", "Luar ruangan"),
            MatchPairItem("u175_s2_p2_m3_3", "高档", "gāodàng", "Kelas atas / mewah")
        )
    ),

    Exercise(
        id = "u175_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Luar ruangan",
        sentenceWithBlank = "户外 (________)",
        targetHanzi = "户外",
        targetPinyin = "hùwài",
        correctAnswer = "huwai",
        keyboardKeys = listOf("h", "u", "w", "a", "i", "e", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "户外"
    ),

    Exercise(
        id = "u175_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kelas atas / mewah",
        sentenceWithBlank = "高档 (________)",
        targetHanzi = "高档",
        targetPinyin = "gāodàng",
        correctAnswer = "gaodang",
        keyboardKeys = listOf("g", "a", "o", "d", "n", "e", "i", "u", "h", "s", "t", "l"),
        audioToSpeak = "高档"
    ),

    Exercise(
        id = "u175_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 昨天 游览 了 北京 长城。",
        targetPinyin = "Wǒmen zuótiān yóulǎn le Běijīng Chángchéng.",
        targetTranslation = "Kemarin kami berwisata ke Tembok Besar Beijing.",
        correctAnswer = "Kemarin kami berwisata ke Tembok Besar Beijing.",
        audioToSpeak = "我们昨天游览了北京长城。",
        options = listOf(
            "Kemarin kami berwisata ke Tembok Besar Beijing.",
            "Akhir pekan semua orang suka bermain di luar ruangan.",
            "Ini adalah kartu nama saya.",
            "Kami saling bertukar hadiah."
        )
    ),

    Exercise(
        id = "u175_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "周末 大家 喜欢 去 户外 玩。",
        targetPinyin = "Zhōumò dàjiā xǐhuan qù hùwài wán.",
        targetTranslation = "Akhir pekan semua orang suka bermain di luar ruangan.",
        correctAnswer = "Akhir pekan semua orang suka bermain di luar ruangan.",
        illustrationRes = 0,
        audioToSpeak = "周末大家喜欢去户外玩。",
        options = listOf(
            "Akhir pekan semua orang suka bermain di luar ruangan.",
            "Saya sangat suka bergaul dengan orang yang ramah.",
            "Setelah bertemu mereka saling bertukar kartu nama.",
            "Tampilan luar ponsel ini sangat cantik."
        )
    ),

    Exercise(
        id = "u175_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kemarin kami berwisata ke Tembok Besar Beijing.",
        targetHanzi = "我们 昨天 游览 了 北京 长城。",
        targetPinyin = "Wǒmen zuótiān yóulǎn le Běijīng Chángchéng.",
        wordChips = listOf("北京:Běijīng", "我们:Wǒmen", "长城。:Chángchéng.", "了:le", "昨天:zuótiān", "游览:yóulǎn"),
        correctAnswer = "我们,昨天,游览,了,北京,长城。",
        illustrationRes = 0,
        audioToSpeak = "我们昨天游览了北京长城。"
    ),

    Exercise(
        id = "u175_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan semua orang suka bermain di luar ruangan.",
        targetHanzi = "周末 大家 喜欢 去 户外 玩。",
        targetPinyin = "Zhōumò dàjiā xǐhuan qù hùwài wán.",
        wordChips = listOf("大家:dàjiā", "喜欢:xǐhuan", "户外:hùwài", "玩。:wán.", "去:qù", "周末:Zhōumò"),
        correctAnswer = "周末,大家,喜欢,去,户外,玩。",
        audioToSpeak = "周末大家喜欢去户外玩。"
    )
)
