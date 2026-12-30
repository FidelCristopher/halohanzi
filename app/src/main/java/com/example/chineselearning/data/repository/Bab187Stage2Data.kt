package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab187Stage2Part1Exercises = listOf(
    Exercise(
        id = "u187_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "运动员展现了顽强的拼搏精神",
        targetPinyin = "Yùndòngyuán zhǎnxiàn le wánqiáng de pīnbó jīngshén",
        targetTranslation = "Atlet itu menunjukkan semangat juang yang gigih.",
        dialogueSpeakerText = "坚持锻炼让他身体很强壮",
        dialogueSpeakerPinyin = "Jiānchí duànliàn ràng tā shēntǐ hěn qiángzhuàng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("展现:zhǎnxiàn", "精神:jīngshén", "顽强:wánqiáng", "了:le", "拼搏:pīnbó", "运动员:Yùndòngyuán", "的:de"),
        correctAnswer = "运动员,展现,了,顽强,的,拼搏,精神",
        audioToSpeak = "运动员展现了顽强的拼搏精神"
    ),
    Exercise(
        id = "u187_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "坚持锻炼让他身体很强壮",
        targetPinyin = "Jiānchí duànliàn ràng tā shēntǐ hěn qiángzhuàng",
        targetTranslation = "Rutin berolahraga membuat tubuhnya sangat kuat.",
        dialogueSpeakerText = "运动员展现了顽强的拼搏精神",
        dialogueSpeakerPinyin = "Yùndòngyuán zhǎnxiàn le wánqiáng de pīnbó jīngshén",
        dialogueBlankIsFirst = false,
        wordChips = listOf("身体:shēntǐ", "锻炼:duànliàn", "让:ràng", "强壮:qiángzhuàng", "坚持:Jiānchí", "他:tā", "很:hěn"),
        correctAnswer = "坚持,锻炼,让,他,身体,很,强壮",
        audioToSpeak = "坚持锻炼让他身体很强壮"
    ),
    Exercise(
        id = "u187_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "运动员展现了顽强的拼搏精神",
        targetPinyin = "Yùndòngyuán zhǎnxiàn le wánqiáng de pīnbó jīngshén",
        targetTranslation = "Atlet itu menunjukkan semangat juang yang gigih.",
        sentenceWithBlank = "____ 展现 了 顽强 的 拼搏 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("运动员:Yùndòngyuán", "精神:jīngshén", "展现:zhǎnxiàn", "顽强:wánqiáng"),
        correctAnswer = "运动员,精神",
        audioToSpeak = "运动员展现了顽强的拼搏精神"
    ),
    Exercise(
        id = "u187_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "坚持锻炼让他身体很强壮",
        targetPinyin = "Jiānchí duànliàn ràng tā shēntǐ hěn qiángzhuàng",
        targetTranslation = "Rutin berolahraga membuat tubuhnya sangat kuat.",
        sentenceWithBlank = "____ 锻炼 让 他 身体 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("坚持:Jiānchí", "强壮:qiángzhuàng", "身体:shēntǐ", "锻炼:duànliàn"),
        correctAnswer = "坚持,强壮",
        audioToSpeak = "坚持锻炼让他身体很强壮"
    ),
    Exercise(
        id = "u187_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "顽强",
        targetPinyin = "wánqiáng",
        targetTranslation = "gigih / pantang menyerah",
        correctAnswer = "gigih / pantang menyerah",
        audioToSpeak = "顽强",
        pictureOptions = listOf(
            PictureOption("u187_s2_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u187_s2_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u187_s2_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u187_s2_p1_opt1_1", "gigih / pantang menyerah", "", R.drawable.art_sport_fitness, true)
        )
    ),

    Exercise(
        id = "u187_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "强壮",
        targetPinyin = "qiángzhuàng",
        targetTranslation = "kuat / kekar",
        correctAnswer = "kuat / kekar",
        audioToSpeak = "强壮",
        pictureOptions = listOf(
            PictureOption("u187_s2_p1_opt2_1", "kuat / kekar", "", R.drawable.art_sport_fitness, true),
            PictureOption("u187_s2_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u187_s2_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u187_s2_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u187_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "实质",
        targetPinyin = "shízhì",
        targetTranslation = "hakikat / substansi",
        correctAnswer = "hakikat / substansi",
        audioToSpeak = "实质",
        pictureOptions = listOf(
            PictureOption("u187_s2_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u187_s2_p1_q3_pc1_opt2", "hakikat / substansi", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u187_s2_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u187_s2_p1_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u187_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u187_s2_p1_m3_1", "顽强", "wánqiáng", "gigih / pantang menyerah"),
            MatchPairItem("u187_s2_p1_m3_2", "强壮", "qiángzhuàng", "kuat / kekar"),
            MatchPairItem("u187_s2_p1_m3_3", "实质", "shízhì", "hakikat / substansi")
        )
    ),

    Exercise(
        id = "u187_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gigih / pantang menyerah",
        sentenceWithBlank = "顽强 (________)",
        targetHanzi = "顽强",
        targetPinyin = "wánqiáng",
        correctAnswer = "wanqiang",
        keyboardKeys = listOf("w", "a", "n", "q", "i", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "顽强"
    ),

    Exercise(
        id = "u187_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kuat / kekar",
        sentenceWithBlank = "强壮 (________)",
        targetHanzi = "强壮",
        targetPinyin = "qiángzhuàng",
        correctAnswer = "qiangzhuang",
        keyboardKeys = listOf("q", "i", "a", "n", "g", "z", "h", "u", "e", "o", "s", "t"),
        audioToSpeak = "强壮"
    ),

    Exercise(
        id = "u187_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "运动员 展现 了 顽强 的 拼搏 精神",
        targetPinyin = "Yùndòngyuán zhǎnxiàn le wánqiáng de pīnbó jīngshén",
        targetTranslation = "Atlet itu menunjukkan semangat juang yang gigih.",
        correctAnswer = "Atlet itu menunjukkan semangat juang yang gigih.",
        audioToSpeak = "运动员展现了顽强的拼搏精神",
        options = listOf(
            "Atlet itu menunjukkan semangat juang yang gigih.",
            "Kita harus melihat hakikat masalah dengan jelas.",
            "Daya hidup rumput kecil sangat gigih.",
            "Jangan paksa anak belajar pelajaran yang tidak disukai."
        )
    ),

    Exercise(
        id = "u187_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "坚持 锻炼 让 他 身体 很 强壮",
        targetPinyin = "Jiānchí duànliàn ràng tā shēntǐ hěn qiángzhuàng",
        targetTranslation = "Rutin berolahraga membuat tubuhnya sangat kuat.",
        correctAnswer = "Rutin berolahraga membuat tubuhnya sangat kuat.",
        illustrationRes = 0,
        audioToSpeak = "坚持锻炼让他身体很强壮",
        options = listOf(
            "Rutin berolahraga membuat tubuhnya sangat kuat.",
            "Kalau terlalu lelah jangan memaksakan diri.",
            "Kalau merasa terzalimi kamu boleh cerita padaku.",
            "Uang segini pas-pasan cukup untuk membeli tiket pesawat."
        )
    ),

    Exercise(
        id = "u187_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Atlet itu menunjukkan semangat juang yang gigih.",
        targetHanzi = "运动员 展现 了 顽强 的 拼搏 精神",
        targetPinyin = "Yùndòngyuán zhǎnxiàn le wánqiáng de pīnbó jīngshén",
        wordChips = listOf("展现:zhǎnxiàn", "精神:jīngshén", "顽强:wánqiáng", "了:le", "拼搏:pīnbó", "运动员:Yùndòngyuán", "的:de"),
        correctAnswer = "运动员,展现,了,顽强,的,拼搏,精神",
        illustrationRes = 0,
        audioToSpeak = "运动员展现了顽强的拼搏精神"
    ),

    Exercise(
        id = "u187_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rutin berolahraga membuat tubuhnya sangat kuat.",
        targetHanzi = "坚持 锻炼 让 他 身体 很 强壮",
        targetPinyin = "Jiānchí duànliàn ràng tā shēntǐ hěn qiángzhuàng",
        wordChips = listOf("身体:shēntǐ", "锻炼:duànliàn", "让:ràng", "强壮:qiángzhuàng", "坚持:Jiānchí", "他:tā", "很:hěn"),
        correctAnswer = "坚持,锻炼,让,他,身体,很,强壮",
        audioToSpeak = "坚持锻炼让他身体很强壮"
    )
)

val bab187Stage2Part2Exercises = listOf(
    Exercise(
        id = "u187_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "强壮",
        targetPinyin = "qiángzhuàng",
        targetTranslation = "kuat / kekar",
        correctAnswer = "kuat / kekar",
        audioToSpeak = "强壮",
        pictureOptions = listOf(
            PictureOption("u187_s2_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u187_s2_p2_opt1_1", "kuat / kekar", "", R.drawable.art_sport_fitness, true),
            PictureOption("u187_s2_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u187_s2_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u187_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "实质",
        targetPinyin = "shízhì",
        targetTranslation = "hakikat / substansi",
        correctAnswer = "hakikat / substansi",
        audioToSpeak = "实质",
        pictureOptions = listOf(
            PictureOption("u187_s2_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u187_s2_p2_opt2_1", "hakikat / substansi", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u187_s2_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u187_s2_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u187_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "顽强",
        targetPinyin = "wánqiáng",
        targetTranslation = "gigih / pantang menyerah",
        correctAnswer = "gigih / pantang menyerah",
        audioToSpeak = "顽强",
        pictureOptions = listOf(
            PictureOption("u187_s2_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u187_s2_p2_q3_pc1_opt3", "gigih / pantang menyerah", "", R.drawable.art_sport_fitness, true),
            PictureOption("u187_s2_p2_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u187_s2_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u187_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u187_s2_p2_m3_1", "顽强", "wánqiáng", "gigih / pantang menyerah"),
            MatchPairItem("u187_s2_p2_m3_2", "强壮", "qiángzhuàng", "kuat / kekar"),
            MatchPairItem("u187_s2_p2_m3_3", "实质", "shízhì", "hakikat / substansi")
        )
    ),

    Exercise(
        id = "u187_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kuat / kekar",
        sentenceWithBlank = "强壮 (________)",
        targetHanzi = "强壮",
        targetPinyin = "qiángzhuàng",
        correctAnswer = "qiangzhuang",
        keyboardKeys = listOf("q", "i", "a", "n", "g", "z", "h", "u", "e", "o", "s", "t"),
        audioToSpeak = "强壮"
    ),

    Exercise(
        id = "u187_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hakikat / substansi",
        sentenceWithBlank = "实质 (________)",
        targetHanzi = "实质",
        targetPinyin = "shízhì",
        correctAnswer = "shizhi",
        keyboardKeys = listOf("s", "h", "i", "z", "a", "e", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "实质"
    ),

    Exercise(
        id = "u187_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 要 看清 问题 的 实质",
        targetPinyin = "Wǒmen yào kànqīng wèntí de shízhì",
        targetTranslation = "Kita harus melihat hakikat masalah dengan jelas.",
        correctAnswer = "Kita harus melihat hakikat masalah dengan jelas.",
        audioToSpeak = "我们要看清问题的实质",
        options = listOf(
            "Kita harus melihat hakikat masalah dengan jelas.",
            "Daya hidup rumput kecil sangat gigih.",
            "Jangan paksa anak belajar pelajaran yang tidak disukai.",
            "Kalau terlalu lelah jangan memaksakan diri."
        )
    ),

    Exercise(
        id = "u187_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "小草 的 生命力 十分 顽强",
        targetPinyin = "Xiǎocǎo de shēngmìnglì shífēn wánqiáng",
        targetTranslation = "Daya hidup rumput kecil sangat gigih.",
        correctAnswer = "Daya hidup rumput kecil sangat gigih.",
        illustrationRes = 0,
        audioToSpeak = "小草的生命力十分顽强",
        options = listOf(
            "Daya hidup rumput kecil sangat gigih.",
            "Kalau merasa terzalimi kamu boleh cerita padaku.",
            "Uang segini pas-pasan cukup untuk membeli tiket pesawat.",
            "Tidak perlu terlalu memikirkan pandangan orang lain."
        )
    ),

    Exercise(
        id = "u187_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus melihat hakikat masalah dengan jelas.",
        targetHanzi = "我们 要 看清 问题 的 实质",
        targetPinyin = "Wǒmen yào kànqīng wèntí de shízhì",
        wordChips = listOf("要:yào", "的:de", "实质:shízhì", "我们:Wǒmen", "问题:wèntí", "看清:kànqīng"),
        correctAnswer = "我们,要,看清,问题,的,实质",
        illustrationRes = 0,
        audioToSpeak = "我们要看清问题的实质"
    ),

    Exercise(
        id = "u187_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Daya hidup rumput kecil sangat gigih.",
        targetHanzi = "小草 的 生命力 十分 顽强",
        targetPinyin = "Xiǎocǎo de shēngmìnglì shífēn wánqiáng",
        wordChips = listOf("顽强:wánqiáng", "小草:Xiǎocǎo", "的:de", "生命力:shēngmìnglì", "十分:shífēn"),
        correctAnswer = "小草,的,生命力,十分,顽强",
        audioToSpeak = "小草的生命力十分顽强"
    )
)
