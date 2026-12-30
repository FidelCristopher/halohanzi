package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab79Stage2Part1Exercises = listOf(
    Exercise(
        id = "u79_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "汉语基础很重要。",
        targetPinyin = "Hànyǔ jīchǔ hěn zhòngyào.",
        targetTranslation = "Dasar bahasa Mandarin sangat penting.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("重要。:zhòngyào.", "汉语:Hànyǔ", "基础:jīchǔ", "很:hěn"),
        correctAnswer = "汉语,基础,很,重要。",
        audioToSpeak = "汉语基础很重要。"
    ),
    Exercise(
        id = "u79_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "工作基本上完成了。",
        targetPinyin = "Gōngzuò jīběnshàng wánchéng le.",
        targetTranslation = "Pekerjaan pada dasarnya sudah selesai.",
        dialogueSpeakerText = "请问，可以介绍一下你自己吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ jièshào yíxià nǐ zìjǐ ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("完成:wánchéng", "了。:le.", "工作:Gōngzuò", "基本上:jīběnshàng"),
        correctAnswer = "工作,基本上,完成,了。",
        audioToSpeak = "工作基本上完成了。"
    ),
    Exercise(
        id = "u79_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "汉语基础很重要。",
        targetPinyin = "Hànyǔ jīchǔ hěn zhòngyào.",
        targetTranslation = "Dasar bahasa Mandarin sangat penting.",
        sentenceWithBlank = "____ 基础 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("汉语:Hànyǔ", "重要。:zhòngyào.", "基础:jīchǔ", "很:hěn"),
        correctAnswer = "汉语,重要。",
        audioToSpeak = "汉语基础很重要。"
    ),
    Exercise(
        id = "u79_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "工作基本上完成了。",
        targetPinyin = "Gōngzuò jīběnshàng wánchéng le.",
        targetTranslation = "Pekerjaan pada dasarnya sudah selesai.",
        sentenceWithBlank = "____ 基本上 完成 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("工作:Gōngzuò", "了。:le.", "完成:wánchéng", "基本上:jīběnshàng"),
        correctAnswer = "工作,了。",
        audioToSpeak = "工作基本上完成了。"
    ),
    Exercise(
        id = "u79_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "基础",
        targetPinyin = "jīchǔ",
        targetTranslation = "Dasar / fondasi",
        correctAnswer = "Dasar / fondasi",
        audioToSpeak = "基础",
        pictureOptions = listOf(
            PictureOption("u79_s2_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u79_s2_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u79_s2_p1_opt1_1", "Dasar / fondasi", "", R.drawable.art_rel_couple, true),
            PictureOption("u79_s2_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u79_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "基本上",
        targetPinyin = "jīběnshàng",
        targetTranslation = "Pada dasarnya",
        correctAnswer = "Pada dasarnya",
        audioToSpeak = "基本上",
        pictureOptions = listOf(
            PictureOption("u79_s2_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u79_s2_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u79_s2_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u79_s2_p1_opt2_1", "Pada dasarnya", "", R.drawable.art_pos_up, true)
        )
    ),

    Exercise(
        id = "u79_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "推出",
        targetPinyin = "tuīchū",
        targetTranslation = "Meluncurkan",
        correctAnswer = "Meluncurkan",
        audioToSpeak = "推出",
        pictureOptions = listOf(
            PictureOption("u79_s2_p1_q3_pc1_opt1", "Meluncurkan", "", R.drawable.art_trans_go, true),
            PictureOption("u79_s2_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u79_s2_p1_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u79_s2_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u79_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u79_s2_p1_m3_1", "基础", "jīchǔ", "Dasar / fondasi"),
            MatchPairItem("u79_s2_p1_m3_2", "基本上", "jīběnshàng", "Pada dasarnya"),
            MatchPairItem("u79_s2_p1_m3_3", "推出", "tuīchū", "Meluncurkan")
        )
    ),

    Exercise(
        id = "u79_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Dasar / fondasi",
        sentenceWithBlank = "基础 (________)",
        targetHanzi = "基础",
        targetPinyin = "jīchǔ",
        correctAnswer = "jichu",
        keyboardKeys = listOf("j", "i", "c", "h", "u", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "基础"
    ),

    Exercise(
        id = "u79_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pada dasarnya",
        sentenceWithBlank = "基本上 (________)",
        targetHanzi = "基本上",
        targetPinyin = "jīběnshàng",
        correctAnswer = "jibenshang",
        keyboardKeys = listOf("j", "i", "b", "e", "n", "s", "h", "a", "g", "o", "u", "t"),
        audioToSpeak = "基本上"
    ),

    Exercise(
        id = "u79_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "汉语 基础 很 重要。",
        targetPinyin = "Hànyǔ jīchǔ hěn zhòngyào.",
        targetTranslation = "Dasar bahasa Mandarin sangat penting.",
        correctAnswer = "Dasar bahasa Mandarin sangat penting.",
        audioToSpeak = "汉语基础很重要。",
        options = listOf(
            "Dasar bahasa Mandarin sangat penting.",
            "Perusahaan tahun depan akan meluncurkan ponsel baru.",
            "Dia pada dasarnya pergi lari setiap hari.",
            "Tolong kembali dalam tiga hari."
        )
    ),

    Exercise(
        id = "u79_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "工作 基本上 完成 了。",
        targetPinyin = "Gōngzuò jīběnshàng wánchéng le.",
        targetTranslation = "Pekerjaan pada dasarnya sudah selesai.",
        correctAnswer = "Pekerjaan pada dasarnya sudah selesai.",
        illustrationRes = 0,
        audioToSpeak = "工作基本上完成了。",
        options = listOf(
            "Pekerjaan pada dasarnya sudah selesai.",
            "Jumlah buku-buku ini sangat banyak.",
            "Kita pakai dulu komputer yang ada saat ini ya.",
            "Dalam sepuluh menit saya sudah sampai di rumah."
        )
    ),

    Exercise(
        id = "u79_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dasar bahasa Mandarin sangat penting.",
        targetHanzi = "汉语 基础 很 重要。",
        targetPinyin = "Hànyǔ jīchǔ hěn zhòngyào.",
        wordChips = listOf("重要。:zhòngyào.", "汉语:Hànyǔ", "基础:jīchǔ", "很:hěn"),
        correctAnswer = "汉语,基础,很,重要。",
        illustrationRes = 0,
        audioToSpeak = "汉语基础很重要。"
    ),

    Exercise(
        id = "u79_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pekerjaan pada dasarnya sudah selesai.",
        targetHanzi = "工作 基本上 完成 了。",
        targetPinyin = "Gōngzuò jīběnshàng wánchéng le.",
        wordChips = listOf("完成:wánchéng", "了。:le.", "工作:Gōngzuò", "基本上:jīběnshàng"),
        correctAnswer = "工作,基本上,完成,了。",
        audioToSpeak = "工作基本上完成了。"
    )
)

val bab79Stage2Part2Exercises = listOf(
    Exercise(
        id = "u79_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "基本上",
        targetPinyin = "jīběnshàng",
        targetTranslation = "Pada dasarnya",
        correctAnswer = "Pada dasarnya",
        audioToSpeak = "基本上",
        pictureOptions = listOf(
            PictureOption("u79_s2_p2_opt1_1", "Pada dasarnya", "", R.drawable.art_pos_up, true),
            PictureOption("u79_s2_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u79_s2_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u79_s2_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u79_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "推出",
        targetPinyin = "tuīchū",
        targetTranslation = "Meluncurkan",
        correctAnswer = "Meluncurkan",
        audioToSpeak = "推出",
        pictureOptions = listOf(
            PictureOption("u79_s2_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u79_s2_p2_opt2_1", "Meluncurkan", "", R.drawable.art_trans_go, true),
            PictureOption("u79_s2_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u79_s2_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u79_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "基础",
        targetPinyin = "jīchǔ",
        targetTranslation = "Dasar / fondasi",
        correctAnswer = "Dasar / fondasi",
        audioToSpeak = "基础",
        pictureOptions = listOf(
            PictureOption("u79_s2_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u79_s2_p2_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u79_s2_p2_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u79_s2_p2_q3_pc1_opt1", "Dasar / fondasi", "", R.drawable.art_rel_couple, true)
        )
    ),
    Exercise(
        id = "u79_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u79_s2_p2_m3_1", "基础", "jīchǔ", "Dasar / fondasi"),
            MatchPairItem("u79_s2_p2_m3_2", "基本上", "jīběnshàng", "Pada dasarnya"),
            MatchPairItem("u79_s2_p2_m3_3", "推出", "tuīchū", "Meluncurkan")
        )
    ),

    Exercise(
        id = "u79_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pada dasarnya",
        sentenceWithBlank = "基本上 (________)",
        targetHanzi = "基本上",
        targetPinyin = "jīběnshàng",
        correctAnswer = "jibenshang",
        keyboardKeys = listOf("j", "i", "b", "e", "n", "s", "h", "a", "g", "o", "u", "t"),
        audioToSpeak = "基本上"
    ),

    Exercise(
        id = "u79_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Meluncurkan",
        sentenceWithBlank = "推出 (________)",
        targetHanzi = "推出",
        targetPinyin = "tuīchū",
        correctAnswer = "tuichu",
        keyboardKeys = listOf("t", "u", "i", "c", "h", "a", "e", "o", "n", "g", "s", "l"),
        audioToSpeak = "推出"
    ),

    Exercise(
        id = "u79_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公司 明年 会 推出 新 手机。",
        targetPinyin = "Gōngsī míngnián huì tuīchū xīn shǒujī.",
        targetTranslation = "Perusahaan tahun depan akan meluncurkan ponsel baru.",
        correctAnswer = "Perusahaan tahun depan akan meluncurkan ponsel baru.",
        audioToSpeak = "公司明年会推出新手机。",
        options = listOf(
            "Perusahaan tahun depan akan meluncurkan ponsel baru.",
            "Dia pada dasarnya pergi lari setiap hari.",
            "Tolong kembali dalam tiga hari.",
            "Jumlah buku-buku ini sangat banyak."
        )
    ),

    Exercise(
        id = "u79_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 基本上 每天 都 去 跑步。",
        targetPinyin = "Tā jīběnshàng měitiān dōu qù pǎobù.",
        targetTranslation = "Dia pada dasarnya pergi lari setiap hari.",
        correctAnswer = "Dia pada dasarnya pergi lari setiap hari.",
        illustrationRes = 0,
        audioToSpeak = "他基本上每天都去跑步。",
        options = listOf(
            "Dia pada dasarnya pergi lari setiap hari.",
            "Kita pakai dulu komputer yang ada saat ini ya.",
            "Dalam sepuluh menit saya sudah sampai di rumah.",
            "Dia menulis dengan sangat rinci."
        )
    ),

    Exercise(
        id = "u79_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perusahaan tahun depan akan meluncurkan ponsel baru.",
        targetHanzi = "公司 明年 会 推出 新 手机。",
        targetPinyin = "Gōngsī míngnián huì tuīchū xīn shǒujī.",
        wordChips = listOf("明年:míngnián", "新:xīn", "推出:tuīchū", "手机。:shǒujī.", "公司:Gōngsī", "会:huì"),
        correctAnswer = "公司,明年,会,推出,新,手机。",
        illustrationRes = 0,
        audioToSpeak = "公司明年会推出新手机。"
    ),

    Exercise(
        id = "u79_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia pada dasarnya pergi lari setiap hari.",
        targetHanzi = "他 基本上 每天 都 去 跑步。",
        targetPinyin = "Tā jīběnshàng měitiān dōu qù pǎobù.",
        wordChips = listOf("他:Tā", "每天:měitiān", "基本上:jīběnshàng", "去:qù", "都:dōu", "跑步。:pǎobù."),
        correctAnswer = "他,基本上,每天,都,去,跑步。",
        audioToSpeak = "他基本上每天都去跑步。"
    )
)
