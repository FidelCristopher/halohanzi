package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab212Stage1Part1Exercises = listOf(
    Exercise(
        id = "u212_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "工作累了去做个肩颈按摩真舒服",
        targetPinyin = "Gōngzuò lèi le qù zuò ge jiānjǐng ànmó zhēn shūfu",
        targetTranslation = "Lelah bekerja pergi pijat bahu dan leher sungguh nyaman.",
        dialogueSpeakerText = "周末去郊外散步能很好地放松身心",
        dialogueSpeakerPinyin = "Zhōumò qù jiāowài sànbù néng hěnhǎode fàngsōng shēnxīn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("肩颈:jiānjǐng", "了:le", "做:zuò", "真:zhēn", "按摩:ànmó", "舒服:shūfu", "累:lèi", "工作:Gōngzuò", "个:ge", "去:qù"),
        correctAnswer = "工作,累,了,去,做,个,肩颈,按摩,真,舒服",
        audioToSpeak = "工作累了去做个肩颈按摩真舒服"
    ),
    Exercise(
        id = "u212_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "周末去郊外散步能很好地放松身心",
        targetPinyin = "Zhōumò qù jiāowài sànbù néng hěnhǎode fàngsōng shēnxīn",
        targetTranslation = "Akhir pekan jalan-jalan ke pinggiran kota sangat merilekskan raga dan jiwa.",
        dialogueSpeakerText = "工作累了去做个肩颈按摩真舒服",
        dialogueSpeakerPinyin = "Gōngzuò lèi le qù zuò ge jiānjǐng ànmó zhēn shūfu",
        dialogueBlankIsFirst = false,
        wordChips = listOf("能:néng", "放松:fàngsōng", "散步:sànbù", "周末:Zhōumò", "去:qù", "身心:shēnxīn", "郊外:jiāowài", "很好地:hěnhǎode"),
        correctAnswer = "周末,去,郊外,散步,能,很好地,放松,身心",
        audioToSpeak = "周末去郊外散步能很好地放松身心"
    ),
    Exercise(
        id = "u212_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "工作累了去做个肩颈按摩真舒服",
        targetPinyin = "Gōngzuò lèi le qù zuò ge jiānjǐng ànmó zhēn shūfu",
        targetTranslation = "Lelah bekerja pergi pijat bahu dan leher sungguh nyaman.",
        sentenceWithBlank = "____ 累 了 去 做 个 肩颈 按摩 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("工作:Gōngzuò", "舒服:shūfu", "肩颈:jiānjǐng", "了:le"),
        correctAnswer = "工作,舒服",
        audioToSpeak = "工作累了去做个肩颈按摩真舒服"
    ),
    Exercise(
        id = "u212_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "周末去郊外散步能很好地放松身心",
        targetPinyin = "Zhōumò qù jiāowài sànbù néng hěnhǎode fàngsōng shēnxīn",
        targetTranslation = "Akhir pekan jalan-jalan ke pinggiran kota sangat merilekskan raga dan jiwa.",
        sentenceWithBlank = "____ 去 郊外 散步 能 很好地 放松 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("周末:Zhōumò", "身心:shēnxīn", "能:néng", "放松:fàngsōng"),
        correctAnswer = "周末,身心",
        audioToSpeak = "周末去郊外散步能很好地放松身心"
    ),
    Exercise(
        id = "u212_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "按摩",
        targetPinyin = "ànmó",
        targetTranslation = "pijat / memijat",
        correctAnswer = "pijat / memijat",
        audioToSpeak = "按摩",
        pictureOptions = listOf(
            PictureOption("u212_s1_p1_opt1_1", "pijat / memijat", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u212_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u212_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u212_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u212_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "身心",
        targetPinyin = "shēnxīn",
        targetTranslation = "jasmani dan rohani",
        correctAnswer = "jasmani dan rohani",
        audioToSpeak = "身心",
        pictureOptions = listOf(
            PictureOption("u212_s1_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u212_s1_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u212_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u212_s1_p1_opt2_1", "jasmani dan rohani", "", R.drawable.art_med_healthy, true)
        )
    ),

    Exercise(
        id = "u212_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "活力",
        targetPinyin = "huólì",
        targetTranslation = "energi / vitalitas",
        correctAnswer = "energi / vitalitas",
        audioToSpeak = "活力",
        pictureOptions = listOf(
            PictureOption("u212_s1_p1_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u212_s1_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u212_s1_p1_q3_pc1_opt2", "energi / vitalitas", "", R.drawable.art_med_healthy, true),
            PictureOption("u212_s1_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u212_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u212_s1_p1_m3_1", "按摩", "ànmó", "pijat / memijat"),
            MatchPairItem("u212_s1_p1_m3_2", "身心", "shēnxīn", "jasmani dan rohani"),
            MatchPairItem("u212_s1_p1_m3_3", "活力", "huólì", "energi / vitalitas")
        )
    ),

    Exercise(
        id = "u212_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pijat / memijat",
        sentenceWithBlank = "按摩 (________)",
        targetHanzi = "按摩",
        targetPinyin = "ànmó",
        correctAnswer = "anmo",
        keyboardKeys = listOf("a", "n", "m", "o", "e", "i", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "按摩"
    ),

    Exercise(
        id = "u212_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jasmani dan rohani",
        sentenceWithBlank = "身心 (________)",
        targetHanzi = "身心",
        targetPinyin = "shēnxīn",
        correctAnswer = "shenxin",
        keyboardKeys = listOf("s", "h", "e", "n", "x", "i", "a", "o", "u", "g", "t", "l"),
        audioToSpeak = "身心"
    ),

    Exercise(
        id = "u212_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "工作 累 了 去 做 个 肩颈 按摩 真 舒服",
        targetPinyin = "Gōngzuò lèi le qù zuò ge jiānjǐng ànmó zhēn shūfu",
        targetTranslation = "Lelah bekerja pergi pijat bahu dan leher sungguh nyaman.",
        correctAnswer = "Lelah bekerja pergi pijat bahu dan leher sungguh nyaman.",
        audioToSpeak = "工作累了去做个肩颈按摩真舒服",
        options = listOf(
            "Lelah bekerja pergi pijat bahu dan leher sungguh nyaman.",
            "Olahraga aerobik secukupnya sangat baik untuk jantung.",
            "Buah segar mengandung banyak vitamin.",
            "Suhu turun, keluar rumah harus jaga kehangatan tubuh."
        )
    ),

    Exercise(
        id = "u212_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "周末 去 郊外 散步 能 很好地 放松 身心",
        targetPinyin = "Zhōumò qù jiāowài sànbù néng hěnhǎode fàngsōng shēnxīn",
        targetTranslation = "Akhir pekan jalan-jalan ke pinggiran kota sangat merilekskan raga dan jiwa.",
        correctAnswer = "Akhir pekan jalan-jalan ke pinggiran kota sangat merilekskan raga dan jiwa.",
        illustrationRes = 0,
        audioToSpeak = "周末去郊外散步能很好地放松身心",
        options = listOf(
            "Akhir pekan jalan-jalan ke pinggiran kota sangat merilekskan raga dan jiwa.",
            "Suhu turun, keluar rumah harus jaga kehangatan tubuh.",
            "Mantel kasmir ini selain ringan juga sangat hangat.",
            "Saya berterima kasih dari lubuk hati atas kebersamaanmu selama ini."
        )
    ),

    Exercise(
        id = "u212_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lelah bekerja pergi pijat bahu dan leher sungguh nyaman.",
        targetHanzi = "工作 累 了 去 做 个 肩颈 按摩 真 舒服",
        targetPinyin = "Gōngzuò lèi le qù zuò ge jiānjǐng ànmó zhēn shūfu",
        wordChips = listOf("肩颈:jiānjǐng", "了:le", "做:zuò", "真:zhēn", "按摩:ànmó", "舒服:shūfu", "累:lèi", "工作:Gōngzuò", "个:ge", "去:qù"),
        correctAnswer = "工作,累,了,去,做,个,肩颈,按摩,真,舒服",
        illustrationRes = 0,
        audioToSpeak = "工作累了去做个肩颈按摩真舒服"
    ),

    Exercise(
        id = "u212_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan jalan-jalan ke pinggiran kota sangat merilekskan raga dan jiwa.",
        targetHanzi = "周末 去 郊外 散步 能 很好地 放松 身心",
        targetPinyin = "Zhōumò qù jiāowài sànbù néng hěnhǎode fàngsōng shēnxīn",
        wordChips = listOf("能:néng", "放松:fàngsōng", "散步:sànbù", "周末:Zhōumò", "去:qù", "身心:shēnxīn", "郊外:jiāowài", "很好地:hěnhǎode"),
        correctAnswer = "周末,去,郊外,散步,能,很好地,放松,身心",
        audioToSpeak = "周末去郊外散步能很好地放松身心"
    )
)

val bab212Stage1Part2Exercises = listOf(
    Exercise(
        id = "u212_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "身心",
        targetPinyin = "shēnxīn",
        targetTranslation = "jasmani dan rohani",
        correctAnswer = "jasmani dan rohani",
        audioToSpeak = "身心",
        pictureOptions = listOf(
            PictureOption("u212_s1_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u212_s1_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u212_s1_p2_opt1_1", "jasmani dan rohani", "", R.drawable.art_med_healthy, true),
            PictureOption("u212_s1_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u212_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "活力",
        targetPinyin = "huólì",
        targetTranslation = "energi / vitalitas",
        correctAnswer = "energi / vitalitas",
        audioToSpeak = "活力",
        pictureOptions = listOf(
            PictureOption("u212_s1_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u212_s1_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u212_s1_p2_opt2_1", "energi / vitalitas", "", R.drawable.art_med_healthy, true),
            PictureOption("u212_s1_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u212_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "按摩",
        targetPinyin = "ànmó",
        targetTranslation = "pijat / memijat",
        correctAnswer = "pijat / memijat",
        audioToSpeak = "按摩",
        pictureOptions = listOf(
            PictureOption("u212_s1_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u212_s1_p2_q3_pc1_opt2", "pijat / memijat", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u212_s1_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u212_s1_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u212_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u212_s1_p2_m3_1", "按摩", "ànmó", "pijat / memijat"),
            MatchPairItem("u212_s1_p2_m3_2", "身心", "shēnxīn", "jasmani dan rohani"),
            MatchPairItem("u212_s1_p2_m3_3", "活力", "huólì", "energi / vitalitas")
        )
    ),

    Exercise(
        id = "u212_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jasmani dan rohani",
        sentenceWithBlank = "身心 (________)",
        targetHanzi = "身心",
        targetPinyin = "shēnxīn",
        correctAnswer = "shenxin",
        keyboardKeys = listOf("s", "h", "e", "n", "x", "i", "a", "o", "u", "g", "t", "l"),
        audioToSpeak = "身心"
    ),

    Exercise(
        id = "u212_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "energi / vitalitas",
        sentenceWithBlank = "活力 (________)",
        targetHanzi = "活力",
        targetPinyin = "huólì",
        correctAnswer = "huoli",
        keyboardKeys = listOf("h", "u", "o", "l", "i", "a", "e", "n", "g", "s", "t", "m"),
        audioToSpeak = "活力"
    ),

    Exercise(
        id = "u212_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每天 坚持 晨跑 让 他 充满 了 青春 活力",
        targetPinyin = "Měitiān jiānchí chénpǎo ràng tā chōngmǎn le qīngchūn huólì",
        targetTranslation = "Rutin lari pagi setiap hari membuatnya penuh vitalitas.",
        correctAnswer = "Rutin lari pagi setiap hari membuatnya penuh vitalitas.",
        audioToSpeak = "每天坚持晨跑让他充满了青春活力",
        options = listOf(
            "Rutin lari pagi setiap hari membuatnya penuh vitalitas.",
            "Buah segar mengandung banyak vitamin.",
            "Suhu turun, keluar rumah harus jaga kehangatan tubuh.",
            "Mantel kasmir ini selain ringan juga sangat hangat."
        )
    ),

    Exercise(
        id = "u212_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "睡前 按摩 一下 太阳穴 有助于 改善 睡眠",
        targetPinyin = "Shuìqián ànmó yíxià tàiyángxué yǒuzhùyú gǎishàn shuìmián",
        targetTranslation = "Memijat pelipis sebelum tidur membantu memperbaiki kualitas tidur.",
        correctAnswer = "Memijat pelipis sebelum tidur membantu memperbaiki kualitas tidur.",
        illustrationRes = 0,
        audioToSpeak = "睡前按摩一下太阳穴有助于改善睡眠",
        options = listOf(
            "Memijat pelipis sebelum tidur membantu memperbaiki kualitas tidur.",
            "Mantel kasmir ini selain ringan juga sangat hangat.",
            "Saya berterima kasih dari lubuk hati atas kebersamaanmu selama ini.",
            "Di mata saya ayah adalah teladan terbaik."
        )
    ),

    Exercise(
        id = "u212_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rutin lari pagi setiap hari membuatnya penuh vitalitas.",
        targetHanzi = "每天 坚持 晨跑 让 他 充满 了 青春 活力",
        targetPinyin = "Měitiān jiānchí chénpǎo ràng tā chōngmǎn le qīngchūn huólì",
        wordChips = listOf("坚持:jiānchí", "让:ràng", "了:le", "晨跑:chénpǎo", "他:tā", "充满:chōngmǎn", "活力:huólì", "每天:Měitiān", "青春:qīngchūn"),
        correctAnswer = "每天,坚持,晨跑,让,他,充满,了,青春,活力",
        illustrationRes = 0,
        audioToSpeak = "每天坚持晨跑让他充满了青春活力"
    ),

    Exercise(
        id = "u212_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Memijat pelipis sebelum tidur membantu memperbaiki kualitas tidur.",
        targetHanzi = "睡前 按摩 一下 太阳穴 有助于 改善 睡眠",
        targetPinyin = "Shuìqián ànmó yíxià tàiyángxué yǒuzhùyú gǎishàn shuìmián",
        wordChips = listOf("太阳穴:tàiyángxué", "有助于:yǒuzhùyú", "按摩:ànmó", "睡前:Shuìqián", "睡眠:shuìmián", "改善:gǎishàn", "一下:yíxià"),
        correctAnswer = "睡前,按摩,一下,太阳穴,有助于,改善,睡眠",
        audioToSpeak = "睡前按摩一下太阳穴有助于改善睡眠"
    )
)
