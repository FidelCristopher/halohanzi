package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab197Stage4Part1Exercises = listOf(
    Exercise(
        id = "u197_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "日前这项新政策已经正式实施",
        targetPinyin = "Rìqián zhè xiàng xīn zhèngcè yǐjīng zhèngshì shīshī",
        targetTranslation = "Beberapa hari lalu kebijakan baru ini resmi berlaku.",
        dialogueSpeakerText = "工程人员日夜赶工终于修好了桥梁",
        dialogueSpeakerPinyin = "Gōngchéng rényuán rìyè gǎngōng zhōngyú xiūhǎo le qiáoliáng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("新:xīn", "这:zhè", "项:xiàng", "政策:zhèngcè", "正式:zhèngshì", "日前:Rìqián", "实施:shīshī", "已经:yǐjīng"),
        correctAnswer = "日前,这,项,新,政策,已经,正式,实施",
        audioToSpeak = "日前这项新政策已经正式实施"
    ),
    Exercise(
        id = "u197_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "工程人员日夜赶工终于修好了桥梁",
        targetPinyin = "Gōngchéng rényuán rìyè gǎngōng zhōngyú xiūhǎo le qiáoliáng",
        targetTranslation = "Teknisi bekerja siang malam akhirnya memperbaiki jembatan.",
        dialogueSpeakerText = "日前这项新政策已经正式实施",
        dialogueSpeakerPinyin = "Rìqián zhè xiàng xīn zhèngcè yǐjīng zhèngshì shīshī",
        dialogueBlankIsFirst = false,
        wordChips = listOf("修好:xiūhǎo", "桥梁:qiáoliáng", "终于:zhōngyú", "日夜:rìyè", "了:le", "赶工:gǎngōng", "人员:rényuán", "工程:Gōngchéng"),
        correctAnswer = "工程,人员,日夜,赶工,终于,修好,了,桥梁",
        audioToSpeak = "工程人员日夜赶工终于修好了桥梁"
    ),
    Exercise(
        id = "u197_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "日前这项新政策已经正式实施",
        targetPinyin = "Rìqián zhè xiàng xīn zhèngcè yǐjīng zhèngshì shīshī",
        targetTranslation = "Beberapa hari lalu kebijakan baru ini resmi berlaku.",
        sentenceWithBlank = "____ 这 项 新 政策 已经 正式 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("日前:Rìqián", "实施:shīshī", "新:xīn", "这:zhè"),
        correctAnswer = "日前,实施",
        audioToSpeak = "日前这项新政策已经正式实施"
    ),
    Exercise(
        id = "u197_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "工程人员日夜赶工终于修好了桥梁",
        targetPinyin = "Gōngchéng rényuán rìyè gǎngōng zhōngyú xiūhǎo le qiáoliáng",
        targetTranslation = "Teknisi bekerja siang malam akhirnya memperbaiki jembatan.",
        sentenceWithBlank = "____ 人员 日夜 赶工 终于 修好 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("工程:Gōngchéng", "桥梁:qiáoliáng", "修好:xiūhǎo", "终于:zhōngyú"),
        correctAnswer = "工程,桥梁",
        audioToSpeak = "工程人员日夜赶工终于修好了桥梁"
    ),
    Exercise(
        id = "u197_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "日前",
        targetPinyin = "rìqián",
        targetTranslation = "beberapa hari lalu",
        correctAnswer = "beberapa hari lalu",
        audioToSpeak = "日前",
        pictureOptions = listOf(
            PictureOption("u197_s4_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u197_s4_p1_opt1_1", "beberapa hari lalu", "", R.drawable.art_cal_today, true),
            PictureOption("u197_s4_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u197_s4_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u197_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "日夜",
        targetPinyin = "rìyè",
        targetTranslation = "siang dan malam",
        correctAnswer = "siang dan malam",
        audioToSpeak = "日夜",
        pictureOptions = listOf(
            PictureOption("u197_s4_p1_opt2_1", "siang dan malam", "", R.drawable.art_time_clock, true),
            PictureOption("u197_s4_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u197_s4_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u197_s4_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u197_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "日益",
        targetPinyin = "rìyì",
        targetTranslation = "hari demi hari semakin",
        correctAnswer = "hari demi hari semakin",
        audioToSpeak = "日益",
        pictureOptions = listOf(
            PictureOption("u197_s4_p1_q3_pc1_opt4", "hari demi hari semakin", "", R.drawable.art_cal_today, true),
            PictureOption("u197_s4_p1_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u197_s4_p1_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u197_s4_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u197_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u197_s4_p1_m3_1", "日前", "rìqián", "beberapa hari lalu"),
            MatchPairItem("u197_s4_p1_m3_2", "日夜", "rìyè", "siang dan malam"),
            MatchPairItem("u197_s4_p1_m3_3", "日益", "rìyì", "hari demi hari semakin")
        )
    ),

    Exercise(
        id = "u197_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "beberapa hari lalu",
        sentenceWithBlank = "日前 (________)",
        targetHanzi = "日前",
        targetPinyin = "rìqián",
        correctAnswer = "riqian",
        keyboardKeys = listOf("r", "i", "q", "a", "n", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "日前"
    ),

    Exercise(
        id = "u197_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "siang dan malam",
        sentenceWithBlank = "日夜 (________)",
        targetHanzi = "日夜",
        targetPinyin = "rìyè",
        correctAnswer = "riye",
        keyboardKeys = listOf("r", "i", "y", "e", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "日夜"
    ),

    Exercise(
        id = "u197_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "日前 这 项 新 政策 已经 正式 实施",
        targetPinyin = "Rìqián zhè xiàng xīn zhèngcè yǐjīng zhèngshì shīshī",
        targetTranslation = "Beberapa hari lalu kebijakan baru ini resmi berlaku.",
        correctAnswer = "Beberapa hari lalu kebijakan baru ini resmi berlaku.",
        audioToSpeak = "日前这项新政策已经正式实施",
        options = listOf(
            "Beberapa hari lalu kebijakan baru ini resmi berlaku.",
            "Di halaman kampung masih ada sebuah sumur tua.",
            "Matahari sudah keluar, cepat jemur pakaian di luar.",
            "Teh panas biarkan hangat dulu baru diminum agar tidak melepuh."
        )
    ),

    Exercise(
        id = "u197_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "工程 人员 日夜 赶工 终于 修好 了 桥梁",
        targetPinyin = "Gōngchéng rényuán rìyè gǎngōng zhōngyú xiūhǎo le qiáoliáng",
        targetTranslation = "Teknisi bekerja siang malam akhirnya memperbaiki jembatan.",
        correctAnswer = "Teknisi bekerja siang malam akhirnya memperbaiki jembatan.",
        illustrationRes = 0,
        audioToSpeak = "工程人员日夜赶工终于修好了桥梁",
        options = listOf(
            "Teknisi bekerja siang malam akhirnya memperbaiki jembatan.",
            "Kesadaran lingkungan masyarakat hari demi hari makin kuat.",
            "Adik semester ini belajar sangat giat.",
            "Selamat kamu resmi diterima di perusahaan impian."
        )
    ),

    Exercise(
        id = "u197_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Beberapa hari lalu kebijakan baru ini resmi berlaku.",
        targetHanzi = "日前 这 项 新 政策 已经 正式 实施",
        targetPinyin = "Rìqián zhè xiàng xīn zhèngcè yǐjīng zhèngshì shīshī",
        wordChips = listOf("新:xīn", "这:zhè", "项:xiàng", "政策:zhèngcè", "正式:zhèngshì", "日前:Rìqián", "实施:shīshī", "已经:yǐjīng"),
        correctAnswer = "日前,这,项,新,政策,已经,正式,实施",
        illustrationRes = 0,
        audioToSpeak = "日前这项新政策已经正式实施"
    ),

    Exercise(
        id = "u197_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Teknisi bekerja siang malam akhirnya memperbaiki jembatan.",
        targetHanzi = "工程 人员 日夜 赶工 终于 修好 了 桥梁",
        targetPinyin = "Gōngchéng rényuán rìyè gǎngōng zhōngyú xiūhǎo le qiáoliáng",
        wordChips = listOf("修好:xiūhǎo", "桥梁:qiáoliáng", "终于:zhōngyú", "日夜:rìyè", "了:le", "赶工:gǎngōng", "人员:rényuán", "工程:Gōngchéng"),
        correctAnswer = "工程,人员,日夜,赶工,终于,修好,了,桥梁",
        audioToSpeak = "工程人员日夜赶工终于修好了桥梁"
    )
)

val bab197Stage4Part2Exercises = listOf(
    Exercise(
        id = "u197_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "日夜",
        targetPinyin = "rìyè",
        targetTranslation = "siang dan malam",
        correctAnswer = "siang dan malam",
        audioToSpeak = "日夜",
        pictureOptions = listOf(
            PictureOption("u197_s4_p2_opt1_1", "siang dan malam", "", R.drawable.art_time_clock, true),
            PictureOption("u197_s4_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u197_s4_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u197_s4_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u197_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "日益",
        targetPinyin = "rìyì",
        targetTranslation = "hari demi hari semakin",
        correctAnswer = "hari demi hari semakin",
        audioToSpeak = "日益",
        pictureOptions = listOf(
            PictureOption("u197_s4_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u197_s4_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u197_s4_p2_opt2_1", "hari demi hari semakin", "", R.drawable.art_cal_today, true),
            PictureOption("u197_s4_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u197_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "日前",
        targetPinyin = "rìqián",
        targetTranslation = "beberapa hari lalu",
        correctAnswer = "beberapa hari lalu",
        audioToSpeak = "日前",
        pictureOptions = listOf(
            PictureOption("u197_s4_p2_q3_pc1_opt1", "beberapa hari lalu", "", R.drawable.art_cal_today, true),
            PictureOption("u197_s4_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u197_s4_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u197_s4_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u197_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u197_s4_p2_m3_1", "日前", "rìqián", "beberapa hari lalu"),
            MatchPairItem("u197_s4_p2_m3_2", "日夜", "rìyè", "siang dan malam"),
            MatchPairItem("u197_s4_p2_m3_3", "日益", "rìyì", "hari demi hari semakin")
        )
    ),

    Exercise(
        id = "u197_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "siang dan malam",
        sentenceWithBlank = "日夜 (________)",
        targetHanzi = "日夜",
        targetPinyin = "rìyè",
        correctAnswer = "riye",
        keyboardKeys = listOf("r", "i", "y", "e", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "日夜"
    ),

    Exercise(
        id = "u197_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hari demi hari semakin",
        sentenceWithBlank = "日益 (________)",
        targetHanzi = "日益",
        targetPinyin = "rìyì",
        correctAnswer = "riyi",
        keyboardKeys = listOf("r", "i", "y", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "日益"
    ),

    Exercise(
        id = "u197_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "随着 科技 进步 生活 变得 日益 便利",
        targetPinyin = "Suízhe kējì jìnbù shēnghuó biànde rìyì biànlì",
        targetTranslation = "Seiring kemajuan teknologi hidup kian hari makin praktis.",
        correctAnswer = "Seiring kemajuan teknologi hidup kian hari makin praktis.",
        audioToSpeak = "随着科技进步生活变得日益便利",
        options = listOf(
            "Seiring kemajuan teknologi hidup kian hari makin praktis.",
            "Matahari sudah keluar, cepat jemur pakaian di luar.",
            "Teh panas biarkan hangat dulu baru diminum agar tidak melepuh.",
            "Beberapa hari lalu kebijakan baru ini resmi berlaku."
        )
    ),

    Exercise(
        id = "u197_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "人们 的 环保 意识 正在 日益 增强",
        targetPinyin = "Rénmen de huánbǎo yìshí zhèngzài rìyì zēngqiáng",
        targetTranslation = "Kesadaran lingkungan masyarakat hari demi hari makin kuat.",
        correctAnswer = "Kesadaran lingkungan masyarakat hari demi hari makin kuat.",
        illustrationRes = 0,
        audioToSpeak = "人们的环保意识正在日益增强",
        options = listOf(
            "Kesadaran lingkungan masyarakat hari demi hari makin kuat.",
            "Adik semester ini belajar sangat giat.",
            "Selamat kamu resmi diterima di perusahaan impian.",
            "Jalur ini khusus untuk bus umum."
        )
    ),

    Exercise(
        id = "u197_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Seiring kemajuan teknologi hidup kian hari makin praktis.",
        targetHanzi = "随着 科技 进步 生活 变得 日益 便利",
        targetPinyin = "Suízhe kējì jìnbù shēnghuó biànde rìyì biànlì",
        wordChips = listOf("变得:biànde", "便利:biànlì", "进步:jìnbù", "科技:kējì", "随着:Suízhe", "生活:shēnghuó", "日益:rìyì"),
        correctAnswer = "随着,科技,进步,生活,变得,日益,便利",
        illustrationRes = 0,
        audioToSpeak = "随着科技进步生活变得日益便利"
    ),

    Exercise(
        id = "u197_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kesadaran lingkungan masyarakat hari demi hari makin kuat.",
        targetHanzi = "人们 的 环保 意识 正在 日益 增强",
        targetPinyin = "Rénmen de huánbǎo yìshí zhèngzài rìyì zēngqiáng",
        wordChips = listOf("正在:zhèngzài", "环保:huánbǎo", "的:de", "人们:Rénmen", "增强:zēngqiáng", "意识:yìshí", "日益:rìyì"),
        correctAnswer = "人们,的,环保,意识,正在,日益,增强",
        audioToSpeak = "人们的环保意识正在日益增强"
    )
)
