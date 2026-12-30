package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab206Stage1Part1Exercises = listOf(
    Exercise(
        id = "u206_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "人体是由无数细小的细胞组成的",
        targetPinyin = "Réntǐ shì yóu wúshù xìxiǎo de xìbāo zǔchéng de",
        targetTranslation = "Tubuh manusia tersusun dari sel-sel kecil yang tak terhitung.",
        dialogueSpeakerText = "科学证明身高很大程度受基因影响",
        dialogueSpeakerPinyin = "Kēxué zhèngmíng shēngāo hěn dà chéngdù shòu jīyīn yǐngxiǎng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("是:shì", "细小:xìxiǎo", "无数:wúshù", "人体:Réntǐ", "由:yóu", "组成:zǔchéng", "的:de", "细胞:xìbāo", "的:de"),
        correctAnswer = "人体,是,由,无数,细小,的,细胞,组成,的",
        audioToSpeak = "人体是由无数细小的细胞组成的"
    ),
    Exercise(
        id = "u206_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "科学证明身高很大程度受基因影响",
        targetPinyin = "Kēxué zhèngmíng shēngāo hěn dà chéngdù shòu jīyīn yǐngxiǎng",
        targetTranslation = "Sains membuktikan tinggi badan sangat dipengaruhi gen.",
        dialogueSpeakerText = "人体是由无数细小的细胞组成的",
        dialogueSpeakerPinyin = "Réntǐ shì yóu wúshù xìxiǎo de xìbāo zǔchéng de",
        dialogueBlankIsFirst = false,
        wordChips = listOf("大:dà", "身高:shēngāo", "科学:Kēxué", "程度:chéngdù", "证明:zhèngmíng", "受:shòu", "基因:jīyīn", "很:hěn", "影响:yǐngxiǎng"),
        correctAnswer = "科学,证明,身高,很,大,程度,受,基因,影响",
        audioToSpeak = "科学证明身高很大程度受基因影响"
    ),
    Exercise(
        id = "u206_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "人体是由无数细小的细胞组成的",
        targetPinyin = "Réntǐ shì yóu wúshù xìxiǎo de xìbāo zǔchéng de",
        targetTranslation = "Tubuh manusia tersusun dari sel-sel kecil yang tak terhitung.",
        sentenceWithBlank = "____ 是 由 无数 细小 的 细胞 组成 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("人体:Réntǐ", "的:de", "是:shì", "细小:xìxiǎo"),
        correctAnswer = "人体,的",
        audioToSpeak = "人体是由无数细小的细胞组成的"
    ),
    Exercise(
        id = "u206_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "科学证明身高很大程度受基因影响",
        targetPinyin = "Kēxué zhèngmíng shēngāo hěn dà chéngdù shòu jīyīn yǐngxiǎng",
        targetTranslation = "Sains membuktikan tinggi badan sangat dipengaruhi gen.",
        sentenceWithBlank = "____ 证明 身高 很 大 程度 受 基因 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("科学:Kēxué", "影响:yǐngxiǎng", "大:dà", "身高:shēngāo"),
        correctAnswer = "科学,影响",
        audioToSpeak = "科学证明身高很大程度受基因影响"
    ),
    Exercise(
        id = "u206_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "细胞",
        targetPinyin = "xìbāo",
        targetTranslation = "sel (biologi)",
        correctAnswer = "sel (biologi)",
        audioToSpeak = "细胞",
        pictureOptions = listOf(
            PictureOption("u206_s1_p1_opt1_1", "sel (biologi)", "", R.drawable.art_med_healthy, true),
            PictureOption("u206_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u206_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u206_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u206_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "基因",
        targetPinyin = "jīyīn",
        targetTranslation = "gen",
        correctAnswer = "gen",
        audioToSpeak = "基因",
        pictureOptions = listOf(
            PictureOption("u206_s1_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u206_s1_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u206_s1_p1_opt2_1", "gen", "", R.drawable.art_med_healthy, true),
            PictureOption("u206_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u206_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "神经",
        targetPinyin = "shénjīng",
        targetTranslation = "saraf",
        correctAnswer = "saraf",
        audioToSpeak = "神经",
        pictureOptions = listOf(
            PictureOption("u206_s1_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u206_s1_p1_q3_pc1_opt2", "saraf", "", R.drawable.art_med_healthy, true),
            PictureOption("u206_s1_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u206_s1_p1_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u206_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u206_s1_p1_m3_1", "细胞", "xìbāo", "sel (biologi)"),
            MatchPairItem("u206_s1_p1_m3_2", "基因", "jīyīn", "gen"),
            MatchPairItem("u206_s1_p1_m3_3", "神经", "shénjīng", "saraf")
        )
    ),

    Exercise(
        id = "u206_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sel (biologi)",
        sentenceWithBlank = "细胞 (________)",
        targetHanzi = "细胞",
        targetPinyin = "xìbāo",
        correctAnswer = "xibao",
        keyboardKeys = listOf("x", "i", "b", "a", "o", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "细胞"
    ),

    Exercise(
        id = "u206_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gen",
        sentenceWithBlank = "基因 (________)",
        targetHanzi = "基因",
        targetPinyin = "jīyīn",
        correctAnswer = "jiyin",
        keyboardKeys = listOf("j", "i", "y", "n", "a", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "基因"
    ),

    Exercise(
        id = "u206_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "人体 是 由 无数 细小 的 细胞 组成 的",
        targetPinyin = "Réntǐ shì yóu wúshù xìxiǎo de xìbāo zǔchéng de",
        targetTranslation = "Tubuh manusia tersusun dari sel-sel kecil yang tak terhitung.",
        correctAnswer = "Tubuh manusia tersusun dari sel-sel kecil yang tak terhitung.",
        audioToSpeak = "人体是由无数细小的细胞组成的",
        options = listOf(
            "Tubuh manusia tersusun dari sel-sel kecil yang tak terhitung.",
            "Banyak minum susu dan berjemur membuat tulang lebih kuat.",
            "Melindungi anak adalah naluri alami orang tua.",
            "Kemajuan kedokteran modern memperpanjang usia hidup manusia."
        )
    ),

    Exercise(
        id = "u206_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "科学 证明 身高 很 大 程度 受 基因 影响",
        targetPinyin = "Kēxué zhèngmíng shēngāo hěn dà chéngdù shòu jīyīn yǐngxiǎng",
        targetTranslation = "Sains membuktikan tinggi badan sangat dipengaruhi gen.",
        correctAnswer = "Sains membuktikan tinggi badan sangat dipengaruhi gen.",
        illustrationRes = 0,
        audioToSpeak = "科学证明身高很大程度受基因影响",
        options = listOf(
            "Sains membuktikan tinggi badan sangat dipengaruhi gen.",
            "Kemajuan kedokteran modern memperpanjang usia hidup manusia.",
            "Mengisi daya dengan benar bisa memperpanjang umur baterai ponsel.",
            "Ibu suka membeli sayuran organik segar di supermarket."
        )
    ),

    Exercise(
        id = "u206_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tubuh manusia tersusun dari sel-sel kecil yang tak terhitung.",
        targetHanzi = "人体 是 由 无数 细小 的 细胞 组成 的",
        targetPinyin = "Réntǐ shì yóu wúshù xìxiǎo de xìbāo zǔchéng de",
        wordChips = listOf("是:shì", "细小:xìxiǎo", "无数:wúshù", "人体:Réntǐ", "由:yóu", "组成:zǔchéng", "的:de", "细胞:xìbāo", "的:de"),
        correctAnswer = "人体,是,由,无数,细小,的,细胞,组成,的",
        illustrationRes = 0,
        audioToSpeak = "人体是由无数细小的细胞组成的"
    ),

    Exercise(
        id = "u206_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sains membuktikan tinggi badan sangat dipengaruhi gen.",
        targetHanzi = "科学 证明 身高 很 大 程度 受 基因 影响",
        targetPinyin = "Kēxué zhèngmíng shēngāo hěn dà chéngdù shòu jīyīn yǐngxiǎng",
        wordChips = listOf("大:dà", "身高:shēngāo", "科学:Kēxué", "程度:chéngdù", "证明:zhèngmíng", "受:shòu", "基因:jīyīn", "很:hěn", "影响:yǐngxiǎng"),
        correctAnswer = "科学,证明,身高,很,大,程度,受,基因,影响",
        audioToSpeak = "科学证明身高很大程度受基因影响"
    )
)

val bab206Stage1Part2Exercises = listOf(
    Exercise(
        id = "u206_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "基因",
        targetPinyin = "jīyīn",
        targetTranslation = "gen",
        correctAnswer = "gen",
        audioToSpeak = "基因",
        pictureOptions = listOf(
            PictureOption("u206_s1_p2_opt1_1", "gen", "", R.drawable.art_med_healthy, true),
            PictureOption("u206_s1_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u206_s1_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u206_s1_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u206_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "神经",
        targetPinyin = "shénjīng",
        targetTranslation = "saraf",
        correctAnswer = "saraf",
        audioToSpeak = "神经",
        pictureOptions = listOf(
            PictureOption("u206_s1_p2_opt2_1", "saraf", "", R.drawable.art_med_healthy, true),
            PictureOption("u206_s1_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u206_s1_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u206_s1_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u206_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "细胞",
        targetPinyin = "xìbāo",
        targetTranslation = "sel (biologi)",
        correctAnswer = "sel (biologi)",
        audioToSpeak = "细胞",
        pictureOptions = listOf(
            PictureOption("u206_s1_p2_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u206_s1_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u206_s1_p2_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u206_s1_p2_q3_pc1_opt1", "sel (biologi)", "", R.drawable.art_med_healthy, true)
        )
    ),
    Exercise(
        id = "u206_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u206_s1_p2_m3_1", "细胞", "xìbāo", "sel (biologi)"),
            MatchPairItem("u206_s1_p2_m3_2", "基因", "jīyīn", "gen"),
            MatchPairItem("u206_s1_p2_m3_3", "神经", "shénjīng", "saraf")
        )
    ),

    Exercise(
        id = "u206_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gen",
        sentenceWithBlank = "基因 (________)",
        targetHanzi = "基因",
        targetPinyin = "jīyīn",
        correctAnswer = "jiyin",
        keyboardKeys = listOf("j", "i", "y", "n", "a", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "基因"
    ),

    Exercise(
        id = "u206_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "saraf",
        sentenceWithBlank = "神经 (________)",
        targetHanzi = "神经",
        targetPinyin = "shénjīng",
        correctAnswer = "shenjing",
        keyboardKeys = listOf("s", "h", "e", "n", "j", "i", "g", "a", "o", "u", "t", "l"),
        audioToSpeak = "神经"
    ),

    Exercise(
        id = "u206_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "晚上 放松 一下 可以 缓解 紧张 的 神经",
        targetPinyin = "Wǎnshang fàngsōng yíxià kěyǐ huǎnjiě jǐnzhāng de shénjīng",
        targetTranslation = "Bersantai di malam hari bisa meredakan saraf yang tegang.",
        correctAnswer = "Bersantai di malam hari bisa meredakan saraf yang tegang.",
        audioToSpeak = "晚上放松一下可以缓解紧张的神经",
        options = listOf(
            "Bersantai di malam hari bisa meredakan saraf yang tegang.",
            "Melindungi anak adalah naluri alami orang tua.",
            "Kemajuan kedokteran modern memperpanjang usia hidup manusia.",
            "Mengisi daya dengan benar bisa memperpanjang umur baterai ponsel."
        )
    ),

    Exercise(
        id = "u206_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "充足 的 睡眠 有助于 身体 细胞 修复",
        targetPinyin = "Chōngzú de shuìmián yǒuzhùyú shēntǐ xìbāo xiūfù",
        targetTranslation = "Tidur cukup membantu pemulihan sel tubuh.",
        correctAnswer = "Tidur cukup membantu pemulihan sel tubuh.",
        illustrationRes = 0,
        audioToSpeak = "充足的睡眠有助于身体细胞修复",
        options = listOf(
            "Tidur cukup membantu pemulihan sel tubuh.",
            "Mengisi daya dengan benar bisa memperpanjang umur baterai ponsel.",
            "Ibu suka membeli sayuran organik segar di supermarket.",
            "Sepiring kacang tanah goreng ini harum dan renyah."
        )
    ),

    Exercise(
        id = "u206_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bersantai di malam hari bisa meredakan saraf yang tegang.",
        targetHanzi = "晚上 放松 一下 可以 缓解 紧张 的 神经",
        targetPinyin = "Wǎnshang fàngsōng yíxià kěyǐ huǎnjiě jǐnzhāng de shénjīng",
        wordChips = listOf("放松:fàngsōng", "的:de", "紧张:jǐnzhāng", "一下:yíxià", "可以:kěyǐ", "缓解:huǎnjiě", "晚上:Wǎnshang", "神经:shénjīng"),
        correctAnswer = "晚上,放松,一下,可以,缓解,紧张,的,神经",
        illustrationRes = 0,
        audioToSpeak = "晚上放松一下可以缓解紧张的神经"
    ),

    Exercise(
        id = "u206_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tidur cukup membantu pemulihan sel tubuh.",
        targetHanzi = "充足 的 睡眠 有助于 身体 细胞 修复",
        targetPinyin = "Chōngzú de shuìmián yǒuzhùyú shēntǐ xìbāo xiūfù",
        wordChips = listOf("细胞:xìbāo", "的:de", "睡眠:shuìmián", "修复:xiūfù", "充足:Chōngzú", "有助于:yǒuzhùyú", "身体:shēntǐ"),
        correctAnswer = "充足,的,睡眠,有助于,身体,细胞,修复",
        audioToSpeak = "充足的睡眠有助于身体细胞修复"
    )
)
