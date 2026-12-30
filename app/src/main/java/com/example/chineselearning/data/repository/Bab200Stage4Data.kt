package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab200Stage4Part1Exercises = listOf(
    Exercise(
        id = "u200_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她性格开朗总是很会活跃气氛",
        targetPinyin = "Tā xìnggé kāilǎng zǒngshì hěn huì huóyuè qìfēn",
        targetTranslation = "Sifatnya ceria dan selalu pandai menghidupkan suasana.",
        dialogueSpeakerText = "导航软件可以实时显示路况",
        dialogueSpeakerPinyin = "Dǎoháng ruǎnjiàn kěyǐ shíshí xiǎnshì lùkuàng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("活跃:huóyuè", "总是:zǒngshì", "气氛:qìfēn", "会:huì", "开朗:kāilǎng", "性格:xìnggé", "很:hěn", "她:Tā"),
        correctAnswer = "她,性格,开朗,总是,很,会,活跃,气氛",
        audioToSpeak = "她性格开朗总是很会活跃气氛"
    ),
    Exercise(
        id = "u200_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "导航软件可以实时显示路况",
        targetPinyin = "Dǎoháng ruǎnjiàn kěyǐ shíshí xiǎnshì lùkuàng",
        targetTranslation = "Aplikasi navigasi bisa menampilkan kondisi jalan secara real-time.",
        dialogueSpeakerText = "她性格开朗总是很会活跃气氛",
        dialogueSpeakerPinyin = "Tā xìnggé kāilǎng zǒngshì hěn huì huóyuè qìfēn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("实时:shíshí", "软件:ruǎnjiàn", "显示:xiǎnshì", "路况:lùkuàng", "导航:Dǎoháng", "可以:kěyǐ"),
        correctAnswer = "导航,软件,可以,实时,显示,路况",
        audioToSpeak = "导航软件可以实时显示路况"
    ),
    Exercise(
        id = "u200_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她性格开朗总是很会活跃气氛",
        targetPinyin = "Tā xìnggé kāilǎng zǒngshì hěn huì huóyuè qìfēn",
        targetTranslation = "Sifatnya ceria dan selalu pandai menghidupkan suasana.",
        sentenceWithBlank = "____ 性格 开朗 总是 很 会 活跃 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "气氛:qìfēn", "活跃:huóyuè", "总是:zǒngshì"),
        correctAnswer = "她,气氛",
        audioToSpeak = "她性格开朗总是很会活跃气氛"
    ),
    Exercise(
        id = "u200_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "导航软件可以实时显示路况",
        targetPinyin = "Dǎoháng ruǎnjiàn kěyǐ shíshí xiǎnshì lùkuàng",
        targetTranslation = "Aplikasi navigasi bisa menampilkan kondisi jalan secara real-time.",
        sentenceWithBlank = "____ 软件 可以 实时 显示 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("导航:Dǎoháng", "路况:lùkuàng", "实时:shíshí", "软件:ruǎnjiàn"),
        correctAnswer = "导航,路况",
        audioToSpeak = "导航软件可以实时显示路况"
    ),
    Exercise(
        id = "u200_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "活跃",
        targetPinyin = "huóyuè",
        targetTranslation = "aktif / hidup / semarak",
        correctAnswer = "aktif / hidup / semarak",
        audioToSpeak = "活跃",
        pictureOptions = listOf(
            PictureOption("u200_s4_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u200_s4_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u200_s4_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u200_s4_p1_opt1_1", "aktif / hidup / semarak", "", R.drawable.art_gram_speedometer, true)
        )
    ),

    Exercise(
        id = "u200_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "实时",
        targetPinyin = "shíshí",
        targetTranslation = "waktu nyata (real-time)",
        correctAnswer = "waktu nyata (real-time)",
        audioToSpeak = "实时",
        pictureOptions = listOf(
            PictureOption("u200_s4_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u200_s4_p1_opt2_1", "waktu nyata (real-time)", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u200_s4_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u200_s4_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u200_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "时速",
        targetPinyin = "shísù",
        targetTranslation = "kecepatan per jam",
        correctAnswer = "kecepatan per jam",
        audioToSpeak = "时速",
        pictureOptions = listOf(
            PictureOption("u200_s4_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u200_s4_p1_q3_pc1_opt1", "kecepatan per jam", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u200_s4_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u200_s4_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u200_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u200_s4_p1_m3_1", "活跃", "huóyuè", "aktif / hidup / semarak"),
            MatchPairItem("u200_s4_p1_m3_2", "实时", "shíshí", "waktu nyata (real-time)"),
            MatchPairItem("u200_s4_p1_m3_3", "时速", "shísù", "kecepatan per jam")
        )
    ),

    Exercise(
        id = "u200_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "aktif / hidup / semarak",
        sentenceWithBlank = "活跃 (________)",
        targetHanzi = "活跃",
        targetPinyin = "huóyuè",
        correctAnswer = "huoyue",
        keyboardKeys = listOf("h", "u", "o", "y", "e", "a", "i", "n", "g", "s", "t", "l"),
        audioToSpeak = "活跃"
    ),

    Exercise(
        id = "u200_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "waktu nyata (real-time)",
        sentenceWithBlank = "实时 (________)",
        targetHanzi = "实时",
        targetPinyin = "shíshí",
        correctAnswer = "shishi",
        keyboardKeys = listOf("s", "h", "i", "a", "e", "o", "u", "n", "g", "t", "l", "m"),
        audioToSpeak = "实时"
    ),

    Exercise(
        id = "u200_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 性格 开朗 总是 很 会 活跃 气氛",
        targetPinyin = "Tā xìnggé kāilǎng zǒngshì hěn huì huóyuè qìfēn",
        targetTranslation = "Sifatnya ceria dan selalu pandai menghidupkan suasana.",
        correctAnswer = "Sifatnya ceria dan selalu pandai menghidupkan suasana.",
        audioToSpeak = "她性格开朗总是很会活跃气氛",
        options = listOf(
            "Sifatnya ceria dan selalu pandai menghidupkan suasana.",
            "Taman di musim semi menampilkan suasana penuh kehidupan.",
            "Konsep filsafat ini terdengar cukup abstrak.",
            "Kita harus menghormati perbedaan antarbudaya."
        )
    ),

    Exercise(
        id = "u200_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "导航 软件 可以 实时 显示 路况",
        targetPinyin = "Dǎoháng ruǎnjiàn kěyǐ shíshí xiǎnshì lùkuàng",
        targetTranslation = "Aplikasi navigasi bisa menampilkan kondisi jalan secara real-time.",
        correctAnswer = "Aplikasi navigasi bisa menampilkan kondisi jalan secara real-time.",
        illustrationRes = 0,
        audioToSpeak = "导航软件可以实时显示路况",
        options = listOf(
            "Aplikasi navigasi bisa menampilkan kondisi jalan secara real-time.",
            "Dia sangat aktif berbicara di kelas.",
            "Dia membaca buku sambil sesekali mengangguk tanda setuju.",
            "Jangan membuat keputusan yang disesali karena emosi sesaat."
        )
    ),

    Exercise(
        id = "u200_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sifatnya ceria dan selalu pandai menghidupkan suasana.",
        targetHanzi = "她 性格 开朗 总是 很 会 活跃 气氛",
        targetPinyin = "Tā xìnggé kāilǎng zǒngshì hěn huì huóyuè qìfēn",
        wordChips = listOf("活跃:huóyuè", "总是:zǒngshì", "气氛:qìfēn", "会:huì", "开朗:kāilǎng", "性格:xìnggé", "很:hěn", "她:Tā"),
        correctAnswer = "她,性格,开朗,总是,很,会,活跃,气氛",
        illustrationRes = 0,
        audioToSpeak = "她性格开朗总是很会活跃气氛"
    ),

    Exercise(
        id = "u200_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Aplikasi navigasi bisa menampilkan kondisi jalan secara real-time.",
        targetHanzi = "导航 软件 可以 实时 显示 路况",
        targetPinyin = "Dǎoháng ruǎnjiàn kěyǐ shíshí xiǎnshì lùkuàng",
        wordChips = listOf("实时:shíshí", "软件:ruǎnjiàn", "显示:xiǎnshì", "路况:lùkuàng", "导航:Dǎoháng", "可以:kěyǐ"),
        correctAnswer = "导航,软件,可以,实时,显示,路况",
        audioToSpeak = "导航软件可以实时显示路况"
    )
)

val bab200Stage4Part2Exercises = listOf(
    Exercise(
        id = "u200_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "实时",
        targetPinyin = "shíshí",
        targetTranslation = "waktu nyata (real-time)",
        correctAnswer = "waktu nyata (real-time)",
        audioToSpeak = "实时",
        pictureOptions = listOf(
            PictureOption("u200_s4_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u200_s4_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u200_s4_p2_opt1_1", "waktu nyata (real-time)", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u200_s4_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u200_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "时速",
        targetPinyin = "shísù",
        targetTranslation = "kecepatan per jam",
        correctAnswer = "kecepatan per jam",
        audioToSpeak = "时速",
        pictureOptions = listOf(
            PictureOption("u200_s4_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u200_s4_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u200_s4_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u200_s4_p2_opt2_1", "kecepatan per jam", "", R.drawable.art_gram_speedometer, true)
        )
    ),

    Exercise(
        id = "u200_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "活跃",
        targetPinyin = "huóyuè",
        targetTranslation = "aktif / hidup / semarak",
        correctAnswer = "aktif / hidup / semarak",
        audioToSpeak = "活跃",
        pictureOptions = listOf(
            PictureOption("u200_s4_p2_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u200_s4_p2_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u200_s4_p2_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u200_s4_p2_q3_pc1_opt1", "aktif / hidup / semarak", "", R.drawable.art_gram_speedometer, true)
        )
    ),
    Exercise(
        id = "u200_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u200_s4_p2_m3_1", "活跃", "huóyuè", "aktif / hidup / semarak"),
            MatchPairItem("u200_s4_p2_m3_2", "实时", "shíshí", "waktu nyata (real-time)"),
            MatchPairItem("u200_s4_p2_m3_3", "时速", "shísù", "kecepatan per jam")
        )
    ),

    Exercise(
        id = "u200_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "waktu nyata (real-time)",
        sentenceWithBlank = "实时 (________)",
        targetHanzi = "实时",
        targetPinyin = "shíshí",
        correctAnswer = "shishi",
        keyboardKeys = listOf("s", "h", "i", "a", "e", "o", "u", "n", "g", "t", "l", "m"),
        audioToSpeak = "实时"
    ),

    Exercise(
        id = "u200_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kecepatan per jam",
        sentenceWithBlank = "时速 (________)",
        targetHanzi = "时速",
        targetPinyin = "shísù",
        correctAnswer = "shisu",
        keyboardKeys = listOf("s", "h", "i", "u", "a", "e", "o", "n", "g", "t", "l", "m"),
        audioToSpeak = "时速"
    ),

    Exercise(
        id = "u200_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "高铁 的 最高 时速 可以 超过 三百 公里",
        targetPinyin = "Gāotiě de zuìgāo shísù kěyǐ chāoguò sānbǎi gōnglǐ",
        targetTranslation = "Kecepatan maksimum kereta cepat bisa melampaui 300 km per jam.",
        correctAnswer = "Kecepatan maksimum kereta cepat bisa melampaui 300 km per jam.",
        audioToSpeak = "高铁的最高时速可以超过三百公里",
        options = listOf(
            "Kecepatan maksimum kereta cepat bisa melampaui 300 km per jam.",
            "Konsep filsafat ini terdengar cukup abstrak.",
            "Kita harus menghormati perbedaan antarbudaya.",
            "Sifatnya ceria dan selalu pandai menghidupkan suasana."
        )
    ),

    Exercise(
        id = "u200_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 在 课堂 上 发言 非常 活跃",
        targetPinyin = "Tā zài kètáng shàng fāyán fēicháng huóyuè",
        targetTranslation = "Dia sangat aktif berbicara di kelas.",
        correctAnswer = "Dia sangat aktif berbicara di kelas.",
        illustrationRes = 0,
        audioToSpeak = "他在课堂上发言非常活跃",
        options = listOf(
            "Dia sangat aktif berbicara di kelas.",
            "Dia membaca buku sambil sesekali mengangguk tanda setuju.",
            "Jangan membuat keputusan yang disesali karena emosi sesaat.",
            "Kakak setelah lulus bekerja di kantor surat kabar sebagai jurnalis."
        )
    ),

    Exercise(
        id = "u200_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kecepatan maksimum kereta cepat bisa melampaui 300 km per jam.",
        targetHanzi = "高铁 的 最高 时速 可以 超过 三百 公里",
        targetPinyin = "Gāotiě de zuìgāo shísù kěyǐ chāoguò sānbǎi gōnglǐ",
        wordChips = listOf("可以:kěyǐ", "最高:zuìgāo", "公里:gōnglǐ", "的:de", "超过:chāoguò", "三百:sānbǎi", "时速:shísù", "高铁:Gāotiě"),
        correctAnswer = "高铁,的,最高,时速,可以,超过,三百,公里",
        illustrationRes = 0,
        audioToSpeak = "高铁的最高时速可以超过三百公里"
    ),

    Exercise(
        id = "u200_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sangat aktif berbicara di kelas.",
        targetHanzi = "他 在 课堂 上 发言 非常 活跃",
        targetPinyin = "Tā zài kètáng shàng fāyán fēicháng huóyuè",
        wordChips = listOf("活跃:huóyuè", "课堂:kètáng", "在:zài", "发言:fāyán", "上:shàng", "非常:fēicháng", "他:Tā"),
        correctAnswer = "他,在,课堂,上,发言,非常,活跃",
        audioToSpeak = "他在课堂上发言非常活跃"
    )
)
