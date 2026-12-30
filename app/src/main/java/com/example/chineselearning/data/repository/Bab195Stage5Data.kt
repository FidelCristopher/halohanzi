package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab195Stage5Part1Exercises = listOf(
    Exercise(
        id = "u195_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我好容易才抢到演唱会门票",
        targetPinyin = "Wǒ hǎoróngyì cái qiǎng dào yǎnchànghuì ménpiào",
        targetTranslation = "Dengan susah payah akhirnya saya dapat tiket konser.",
        dialogueSpeakerText = "这篇报告涉及多个领域的内容",
        dialogueSpeakerPinyin = "Zhè piān bàogào shèjí duōgè lǐngyù de nèiróng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("演唱会:yǎnchànghuì", "门票:ménpiào", "好容易:hǎoróngyì", "抢:qiǎng", "才:cái", "我:Wǒ", "到:dào"),
        correctAnswer = "我,好容易,才,抢,到,演唱会,门票",
        audioToSpeak = "我好容易才抢到演唱会门票"
    ),
    Exercise(
        id = "u195_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这篇报告涉及多个领域的内容",
        targetPinyin = "Zhè piān bàogào shèjí duōgè lǐngyù de nèiróng",
        targetTranslation = "Laporan ini menyangkut isi dari berbagai bidang.",
        dialogueSpeakerText = "我好容易才抢到演唱会门票",
        dialogueSpeakerPinyin = "Wǒ hǎoróngyì cái qiǎng dào yǎnchànghuì ménpiào",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这:Zhè", "涉及:shèjí", "的:de", "内容:nèiróng", "报告:bàogào", "领域:lǐngyù", "多个:duōgè", "篇:piān"),
        correctAnswer = "这,篇,报告,涉及,多个,领域,的,内容",
        audioToSpeak = "这篇报告涉及多个领域的内容"
    ),
    Exercise(
        id = "u195_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我好容易才抢到演唱会门票",
        targetPinyin = "Wǒ hǎoróngyì cái qiǎng dào yǎnchànghuì ménpiào",
        targetTranslation = "Dengan susah payah akhirnya saya dapat tiket konser.",
        sentenceWithBlank = "____ 好容易 才 抢 到 演唱会 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "门票:ménpiào", "演唱会:yǎnchànghuì", "好容易:hǎoróngyì"),
        correctAnswer = "我,门票",
        audioToSpeak = "我好容易才抢到演唱会门票"
    ),
    Exercise(
        id = "u195_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这篇报告涉及多个领域的内容",
        targetPinyin = "Zhè piān bàogào shèjí duōgè lǐngyù de nèiróng",
        targetTranslation = "Laporan ini menyangkut isi dari berbagai bidang.",
        sentenceWithBlank = "____ 篇 报告 涉及 多个 领域 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "内容:nèiróng", "涉及:shèjí", "的:de"),
        correctAnswer = "这,内容",
        audioToSpeak = "这篇报告涉及多个领域的内容"
    ),
    Exercise(
        id = "u195_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好容易",
        targetPinyin = "hǎoróngyì",
        targetTranslation = "dengan susah payah akhirnya",
        correctAnswer = "dengan susah payah akhirnya",
        audioToSpeak = "好容易",
        pictureOptions = listOf(
            PictureOption("u195_s5_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u195_s5_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u195_s5_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u195_s5_p1_opt1_1", "dengan susah payah akhirnya", "", R.drawable.art_target_goal, true)
        )
    ),

    Exercise(
        id = "u195_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "涉及",
        targetPinyin = "shèjí",
        targetTranslation = "menyangkut / melibatkan",
        correctAnswer = "menyangkut / melibatkan",
        audioToSpeak = "涉及",
        pictureOptions = listOf(
            PictureOption("u195_s5_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u195_s5_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u195_s5_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u195_s5_p1_opt2_1", "menyangkut / melibatkan", "", R.drawable.art_rel_care, true)
        )
    ),

    Exercise(
        id = "u195_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "伤亡",
        targetPinyin = "shāngwáng",
        targetTranslation = "korban luka dan jiwa",
        correctAnswer = "korban luka dan jiwa",
        audioToSpeak = "伤亡",
        pictureOptions = listOf(
            PictureOption("u195_s5_p1_q3_pc1_opt3", "korban luka dan jiwa", "", R.drawable.art_med_headache, true),
            PictureOption("u195_s5_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u195_s5_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u195_s5_p1_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u195_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u195_s5_p1_m3_1", "好容易", "hǎoróngyì", "dengan susah payah akhirnya"),
            MatchPairItem("u195_s5_p1_m3_2", "涉及", "shèjí", "menyangkut / melibatkan"),
            MatchPairItem("u195_s5_p1_m3_3", "伤亡", "shāngwáng", "korban luka dan jiwa")
        )
    ),

    Exercise(
        id = "u195_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dengan susah payah akhirnya",
        sentenceWithBlank = "好容易 (________)",
        targetHanzi = "好容易",
        targetPinyin = "hǎoróngyì",
        correctAnswer = "haorongyi",
        keyboardKeys = listOf("h", "a", "o", "r", "n", "g", "y", "i", "e", "u", "s", "t"),
        audioToSpeak = "好容易"
    ),

    Exercise(
        id = "u195_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyangkut / melibatkan",
        sentenceWithBlank = "涉及 (________)",
        targetHanzi = "涉及",
        targetPinyin = "shèjí",
        correctAnswer = "sheji",
        keyboardKeys = listOf("s", "h", "e", "j", "i", "a", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "涉及"
    ),

    Exercise(
        id = "u195_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 好容易 才 抢 到 演唱会 门票",
        targetPinyin = "Wǒ hǎoróngyì cái qiǎng dào yǎnchànghuì ménpiào",
        targetTranslation = "Dengan susah payah akhirnya saya dapat tiket konser.",
        correctAnswer = "Dengan susah payah akhirnya saya dapat tiket konser.",
        audioToSpeak = "我好容易才抢到演唱会门票",
        options = listOf(
            "Dengan susah payah akhirnya saya dapat tiket konser.",
            "Minum sup kacang hijau sangat meredakan panas.",
            "Besok ayo kita bersama-sama menjemputnya di bandara.",
            "Itu adalah kota kecil yang jauh namun indah."
        )
    ),

    Exercise(
        id = "u195_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 篇 报告 涉及 多个 领域 的 内容",
        targetPinyin = "Zhè piān bàogào shèjí duōgè lǐngyù de nèiróng",
        targetTranslation = "Laporan ini menyangkut isi dari berbagai bidang.",
        correctAnswer = "Laporan ini menyangkut isi dari berbagai bidang.",
        illustrationRes = 0,
        audioToSpeak = "这篇报告涉及多个领域的内容",
        options = listOf(
            "Laporan ini menyangkut isi dari berbagai bidang.",
            "Untungnya gempa kali ini tidak menimbulkan korban jiwa.",
            "Dengan susah payah dia akhirnya meyakinkan keluarga untuk setuju.",
            "Anak kucing tidur nyaman di pelukanku."
        )
    ),

    Exercise(
        id = "u195_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dengan susah payah akhirnya saya dapat tiket konser.",
        targetHanzi = "我 好容易 才 抢 到 演唱会 门票",
        targetPinyin = "Wǒ hǎoróngyì cái qiǎng dào yǎnchànghuì ménpiào",
        wordChips = listOf("演唱会:yǎnchànghuì", "门票:ménpiào", "好容易:hǎoróngyì", "抢:qiǎng", "才:cái", "我:Wǒ", "到:dào"),
        correctAnswer = "我,好容易,才,抢,到,演唱会,门票",
        illustrationRes = 0,
        audioToSpeak = "我好容易才抢到演唱会门票"
    ),

    Exercise(
        id = "u195_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Laporan ini menyangkut isi dari berbagai bidang.",
        targetHanzi = "这 篇 报告 涉及 多个 领域 的 内容",
        targetPinyin = "Zhè piān bàogào shèjí duōgè lǐngyù de nèiróng",
        wordChips = listOf("这:Zhè", "涉及:shèjí", "的:de", "内容:nèiróng", "报告:bàogào", "领域:lǐngyù", "多个:duōgè", "篇:piān"),
        correctAnswer = "这,篇,报告,涉及,多个,领域,的,内容",
        audioToSpeak = "这篇报告涉及多个领域的内容"
    )
)

val bab195Stage5Part2Exercises = listOf(
    Exercise(
        id = "u195_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "涉及",
        targetPinyin = "shèjí",
        targetTranslation = "menyangkut / melibatkan",
        correctAnswer = "menyangkut / melibatkan",
        audioToSpeak = "涉及",
        pictureOptions = listOf(
            PictureOption("u195_s5_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u195_s5_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u195_s5_p2_opt1_1", "menyangkut / melibatkan", "", R.drawable.art_rel_care, true),
            PictureOption("u195_s5_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u195_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "伤亡",
        targetPinyin = "shāngwáng",
        targetTranslation = "korban luka dan jiwa",
        correctAnswer = "korban luka dan jiwa",
        audioToSpeak = "伤亡",
        pictureOptions = listOf(
            PictureOption("u195_s5_p2_opt2_1", "korban luka dan jiwa", "", R.drawable.art_med_headache, true),
            PictureOption("u195_s5_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u195_s5_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u195_s5_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u195_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好容易",
        targetPinyin = "hǎoróngyì",
        targetTranslation = "dengan susah payah akhirnya",
        correctAnswer = "dengan susah payah akhirnya",
        audioToSpeak = "好容易",
        pictureOptions = listOf(
            PictureOption("u195_s5_p2_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u195_s5_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u195_s5_p2_q3_pc1_opt4", "dengan susah payah akhirnya", "", R.drawable.art_target_goal, true),
            PictureOption("u195_s5_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u195_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u195_s5_p2_m3_1", "好容易", "hǎoróngyì", "dengan susah payah akhirnya"),
            MatchPairItem("u195_s5_p2_m3_2", "涉及", "shèjí", "menyangkut / melibatkan"),
            MatchPairItem("u195_s5_p2_m3_3", "伤亡", "shāngwáng", "korban luka dan jiwa")
        )
    ),

    Exercise(
        id = "u195_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyangkut / melibatkan",
        sentenceWithBlank = "涉及 (________)",
        targetHanzi = "涉及",
        targetPinyin = "shèjí",
        correctAnswer = "sheji",
        keyboardKeys = listOf("s", "h", "e", "j", "i", "a", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "涉及"
    ),

    Exercise(
        id = "u195_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "korban luka dan jiwa",
        sentenceWithBlank = "伤亡 (________)",
        targetHanzi = "伤亡",
        targetPinyin = "shāngwáng",
        correctAnswer = "shangwang",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "w", "e", "i", "o", "u", "t", "l"),
        audioToSpeak = "伤亡"
    ),

    Exercise(
        id = "u195_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "幸好 这 次 地震 没有 造成 人员 伤亡",
        targetPinyin = "Xìnghǎo zhè cì dìzhèn méiyǒu zàochéng rényuán shāngwáng",
        targetTranslation = "Untungnya gempa kali ini tidak menimbulkan korban jiwa.",
        correctAnswer = "Untungnya gempa kali ini tidak menimbulkan korban jiwa.",
        audioToSpeak = "幸好这次地震没有造成人员伤亡",
        options = listOf(
            "Untungnya gempa kali ini tidak menimbulkan korban jiwa.",
            "Besok ayo kita bersama-sama menjemputnya di bandara.",
            "Itu adalah kota kecil yang jauh namun indah.",
            "Beberapa tahun terakhir teknologi berkembang sangat pesat."
        )
    ),

    Exercise(
        id = "u195_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 好容易 才 说服 了 家人 同意",
        targetPinyin = "Tā hǎoróngyì cái shuōfú le jiārén tóngyì",
        targetTranslation = "Dengan susah payah dia akhirnya meyakinkan keluarga untuk setuju.",
        correctAnswer = "Dengan susah payah dia akhirnya meyakinkan keluarga untuk setuju.",
        illustrationRes = 0,
        audioToSpeak = "他好容易才说服了家人同意",
        options = listOf(
            "Dengan susah payah dia akhirnya meyakinkan keluarga untuk setuju.",
            "Untungnya gempa kali ini tidak menimbulkan korban jiwa.",
            "Anak kucing tidur nyaman di pelukanku.",
            "Kakak perempuan hamil, seluruh keluarga sangat senang."
        )
    ),

    Exercise(
        id = "u195_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Untungnya gempa kali ini tidak menimbulkan korban jiwa.",
        targetHanzi = "幸好 这 次 地震 没有 造成 人员 伤亡",
        targetPinyin = "Xìnghǎo zhè cì dìzhèn méiyǒu zàochéng rényuán shāngwáng",
        wordChips = listOf("造成:zàochéng", "没有:méiyǒu", "次:cì", "这:zhè", "地震:dìzhèn", "人员:rényuán", "伤亡:shāngwáng", "幸好:Xìnghǎo"),
        correctAnswer = "幸好,这,次,地震,没有,造成,人员,伤亡",
        illustrationRes = 0,
        audioToSpeak = "幸好这次地震没有造成人员伤亡"
    ),

    Exercise(
        id = "u195_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dengan susah payah dia akhirnya meyakinkan keluarga untuk setuju.",
        targetHanzi = "他 好容易 才 说服 了 家人 同意",
        targetPinyin = "Tā hǎoróngyì cái shuōfú le jiārén tóngyì",
        wordChips = listOf("同意:tóngyì", "说服:shuōfú", "家人:jiārén", "了:le", "才:cái", "好容易:hǎoróngyì", "他:Tā"),
        correctAnswer = "他,好容易,才,说服,了,家人,同意",
        audioToSpeak = "他好容易才说服了家人同意"
    )
)
