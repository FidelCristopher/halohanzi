package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab106Stage7Part1Exercises = listOf(
    Exercise(
        id = "u106_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们一起登山。",
        targetPinyin = "Wǒmen yīqǐ dēng shān.",
        targetTranslation = "Kami mendaki gunung bersama.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我们:Wǒmen", "山。:shān.", "一起:yīqǐ", "登:dēng"),
        correctAnswer = "我们,一起,登,山。",
        audioToSpeak = "我们一起登山。"
    ),
    Exercise(
        id = "u106_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "车开得很缓慢。",
        targetPinyin = "Chē kāi de hěn huǎnmàn.",
        targetTranslation = "Mobil melaju dengan sangat lambat.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("得:de", "车:Chē", "很:hěn", "开:kāi", "缓慢。:huǎnmàn."),
        correctAnswer = "车,开,得,很,缓慢。",
        audioToSpeak = "车开得很缓慢。"
    ),
    Exercise(
        id = "u106_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们一起登山。",
        targetPinyin = "Wǒmen yīqǐ dēng shān.",
        targetTranslation = "Kami mendaki gunung bersama.",
        sentenceWithBlank = "____ 一起 登 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "山。:shān.", "一起:yīqǐ", "登:dēng"),
        correctAnswer = "我们,山。",
        audioToSpeak = "我们一起登山。"
    ),
    Exercise(
        id = "u106_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "车开得很缓慢。",
        targetPinyin = "Chē kāi de hěn huǎnmàn.",
        targetTranslation = "Mobil melaju dengan sangat lambat.",
        sentenceWithBlank = "____ 开 得 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("车:Chē", "缓慢。:huǎnmàn.", "得:de", "很:hěn"),
        correctAnswer = "车,缓慢。",
        audioToSpeak = "车开得很缓慢。"
    ),
    Exercise(
        id = "u106_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "登",
        targetPinyin = "dēng",
        targetTranslation = "Mendaki / menaiki",
        correctAnswer = "Mendaki / menaiki",
        audioToSpeak = "登",
        pictureOptions = listOf(
            PictureOption("u106_s7_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u106_s7_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u106_s7_p1_opt1_1", "Mendaki / menaiki", "", R.drawable.art_digi_internet, true),
            PictureOption("u106_s7_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u106_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "绕",
        targetPinyin = "rào",
        targetTranslation = "Memutar / mengelilingi",
        correctAnswer = "Memutar / mengelilingi",
        audioToSpeak = "绕",
        pictureOptions = listOf(
            PictureOption("u106_s7_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u106_s7_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u106_s7_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u106_s7_p1_opt2_1", "Memutar / mengelilingi", "", R.drawable.art_etq_bow, true)
        )
    ),

    Exercise(
        id = "u106_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "缓慢",
        targetPinyin = "huǎnmàn",
        targetTranslation = "Lambat / perlahan",
        correctAnswer = "Lambat / perlahan",
        audioToSpeak = "缓慢",
        pictureOptions = listOf(
            PictureOption("u106_s7_p1_q3_pc1_opt2", "Lambat / perlahan", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u106_s7_p1_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u106_s7_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u106_s7_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u106_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u106_s7_p1_m3_1", "登", "dēng", "Mendaki / menaiki"),
            MatchPairItem("u106_s7_p1_m3_2", "绕", "rào", "Memutar / mengelilingi"),
            MatchPairItem("u106_s7_p1_m3_3", "缓慢", "huǎnmàn", "Lambat / perlahan")
        )
    ),

    Exercise(
        id = "u106_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mendaki / menaiki",
        sentenceWithBlank = "登 (________)",
        targetHanzi = "登",
        targetPinyin = "dēng",
        correctAnswer = "deng",
        keyboardKeys = listOf("d", "e", "n", "g", "a", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "登"
    ),

    Exercise(
        id = "u106_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memutar / mengelilingi",
        sentenceWithBlank = "绕 (________)",
        targetHanzi = "绕",
        targetPinyin = "rào",
        correctAnswer = "rao",
        keyboardKeys = listOf("r", "a", "o", "e", "i", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "绕"
    ),

    Exercise(
        id = "u106_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 一起 登 山。",
        targetPinyin = "Wǒmen yīqǐ dēng shān.",
        targetTranslation = "Kami mendaki gunung bersama.",
        correctAnswer = "Kami mendaki gunung bersama.",
        audioToSpeak = "我们一起登山。",
        options = listOf(
            "Kami mendaki gunung bersama.",
            "Tolong lihat sebentar kalender di dinding.",
            "Hari ini adalah hari peringatan.",
            "Bar itu sangat besar."
        )
    ),

    Exercise(
        id = "u106_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "车 开 得 很 缓慢。",
        targetPinyin = "Chē kāi de hěn huǎnmàn.",
        targetTranslation = "Mobil melaju dengan sangat lambat.",
        correctAnswer = "Mobil melaju dengan sangat lambat.",
        illustrationRes = 0,
        audioToSpeak = "车开得很缓慢。",
        options = listOf(
            "Mobil melaju dengan sangat lambat.",
            "Pertanyaan ini sungguh sulit dijawab.",
            "Kami mendaki gunung bersama.",
            "Semua orang berjalan pelan mengelilingi taman."
        )
    ),

    Exercise(
        id = "u106_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami mendaki gunung bersama.",
        targetHanzi = "我们 一起 登 山。",
        targetPinyin = "Wǒmen yīqǐ dēng shān.",
        wordChips = listOf("我们:Wǒmen", "山。:shān.", "一起:yīqǐ", "登:dēng"),
        correctAnswer = "我们,一起,登,山。",
        illustrationRes = 0,
        audioToSpeak = "我们一起登山。"
    ),

    Exercise(
        id = "u106_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mobil melaju dengan sangat lambat.",
        targetHanzi = "车 开 得 很 缓慢。",
        targetPinyin = "Chē kāi de hěn huǎnmàn.",
        wordChips = listOf("得:de", "车:Chē", "很:hěn", "开:kāi", "缓慢。:huǎnmàn."),
        correctAnswer = "车,开,得,很,缓慢。",
        audioToSpeak = "车开得很缓慢。"
    )
)

val bab106Stage7Part2Exercises = listOf(
    Exercise(
        id = "u106_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "绕",
        targetPinyin = "rào",
        targetTranslation = "Memutar / mengelilingi",
        correctAnswer = "Memutar / mengelilingi",
        audioToSpeak = "绕",
        pictureOptions = listOf(
            PictureOption("u106_s7_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u106_s7_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u106_s7_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u106_s7_p2_opt1_1", "Memutar / mengelilingi", "", R.drawable.art_gram_compare_scale, true)
        )
    ),

    Exercise(
        id = "u106_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "缓慢",
        targetPinyin = "huǎnmàn",
        targetTranslation = "Lambat / perlahan",
        correctAnswer = "Lambat / perlahan",
        audioToSpeak = "缓慢",
        pictureOptions = listOf(
            PictureOption("u106_s7_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u106_s7_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u106_s7_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u106_s7_p2_opt2_1", "Lambat / perlahan", "", R.drawable.art_expr_oh_my, true)
        )
    ),

    Exercise(
        id = "u106_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "登",
        targetPinyin = "dēng",
        targetTranslation = "Mendaki / menaiki",
        correctAnswer = "Mendaki / menaiki",
        audioToSpeak = "登",
        pictureOptions = listOf(
            PictureOption("u106_s7_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u106_s7_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u106_s7_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u106_s7_p2_q3_pc1_opt2", "Mendaki / menaiki", "", R.drawable.art_digi_internet, true)
        )
    ),
    Exercise(
        id = "u106_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u106_s7_p2_m3_1", "登", "dēng", "Mendaki / menaiki"),
            MatchPairItem("u106_s7_p2_m3_2", "绕", "rào", "Memutar / mengelilingi"),
            MatchPairItem("u106_s7_p2_m3_3", "缓慢", "huǎnmàn", "Lambat / perlahan")
        )
    ),

    Exercise(
        id = "u106_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memutar / mengelilingi",
        sentenceWithBlank = "绕 (________)",
        targetHanzi = "绕",
        targetPinyin = "rào",
        correctAnswer = "rao",
        keyboardKeys = listOf("r", "a", "o", "e", "i", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "绕"
    ),

    Exercise(
        id = "u106_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Lambat / perlahan",
        sentenceWithBlank = "缓慢 (________)",
        targetHanzi = "缓慢",
        targetPinyin = "huǎnmàn",
        correctAnswer = "huanman",
        keyboardKeys = listOf("h", "u", "a", "n", "m", "e", "i", "o", "g", "s", "t", "l"),
        audioToSpeak = "缓慢"
    ),

    Exercise(
        id = "u106_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 绕 着 公园 慢慢 走。",
        targetPinyin = "Dàjiā rào zhe gōngyuán mànmàn zǒu.",
        targetTranslation = "Semua orang berjalan pelan mengelilingi taman.",
        correctAnswer = "Semua orang berjalan pelan mengelilingi taman.",
        audioToSpeak = "大家绕着公园慢慢走。",
        options = listOf(
            "Semua orang berjalan pelan mengelilingi taman.",
            "Hari ini adalah hari peringatan.",
            "Bar itu sangat besar.",
            "Besok adalah hari peringatan ayah dan ibu."
        )
    ),

    Exercise(
        id = "u106_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "老人 缓慢 地 登 上 楼。",
        targetPinyin = "Lǎorén huǎnmàn de dēng shàng lóu.",
        targetTranslation = "Orang tua itu perlahan menaiki tangga.",
        correctAnswer = "Orang tua itu perlahan menaiki tangga.",
        illustrationRes = 0,
        audioToSpeak = "老人缓慢地登上楼。",
        options = listOf(
            "Orang tua itu perlahan menaiki tangga.",
            "Kami mendaki gunung bersama.",
            "Mobil melaju dengan sangat lambat.",
            "Semua orang berjalan pelan mengelilingi taman."
        )
    ),

    Exercise(
        id = "u106_s7_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua orang berjalan pelan mengelilingi taman.",
        targetHanzi = "大家 绕 着 公园 慢慢 走。",
        targetPinyin = "Dàjiā rào zhe gōngyuán mànmàn zǒu.",
        wordChips = listOf("公园:gōngyuán", "大家:Dàjiā", "慢慢:mànmàn", "着:zhe", "走。:zǒu.", "绕:rào"),
        correctAnswer = "大家,绕,着,公园,慢慢,走。",
        illustrationRes = 0,
        audioToSpeak = "大家绕着公园慢慢走。"
    ),

    Exercise(
        id = "u106_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Orang tua itu perlahan menaiki tangga.",
        targetHanzi = "老人 缓慢 地 登 上 楼。",
        targetPinyin = "Lǎorén huǎnmàn de dēng shàng lóu.",
        wordChips = listOf("上:shàng", "老人:Lǎorén", "缓慢:huǎnmàn", "地:de", "楼。:lóu.", "登:dēng"),
        correctAnswer = "老人,缓慢,地,登,上,楼。",
        audioToSpeak = "老人缓慢地登上楼。"
    )
)
