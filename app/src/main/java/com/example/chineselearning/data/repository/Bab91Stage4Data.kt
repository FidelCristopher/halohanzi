package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab91Stage4Part1Exercises = listOf(
    Exercise(
        id = "u91_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个剧院很大。",
        targetPinyin = "Zhè ge jùyuàn hěn dà.",
        targetTranslation = "Gedung teater ini sangat besar.",
        dialogueSpeakerText = "我问售票员买票。",
        dialogueSpeakerPinyin = "Wǒ wèn shòupiàoyuán mǎi piào.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("大。:dà.", "很:hěn", "剧院:jùyuàn", "这:Zhè", "个:ge"),
        correctAnswer = "这,个,剧院,很,大。",
        audioToSpeak = "这个剧院很大。"
    ),
    Exercise(
        id = "u91_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我问售票员买票。",
        targetPinyin = "Wǒ wèn shòupiàoyuán mǎi piào.",
        targetTranslation = "Saya membeli tiket dari penjual tiket.",
        dialogueSpeakerText = "这个剧院很大。",
        dialogueSpeakerPinyin = "Zhè ge jùyuàn hěn dà.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("票。:piào.", "售票员:shòupiàoyuán", "我:Wǒ", "买:mǎi", "问:wèn"),
        correctAnswer = "我,问,售票员,买,票。",
        audioToSpeak = "我问售票员买票。"
    ),
    Exercise(
        id = "u91_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个剧院很大。",
        targetPinyin = "Zhè ge jùyuàn hěn dà.",
        targetTranslation = "Gedung teater ini sangat besar.",
        sentenceWithBlank = "____ 个 剧院 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "大。:dà.", "很:hěn", "剧院:jùyuàn"),
        correctAnswer = "这,大。",
        audioToSpeak = "这个剧院很大。"
    ),
    Exercise(
        id = "u91_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我问售票员买票。",
        targetPinyin = "Wǒ wèn shòupiàoyuán mǎi piào.",
        targetTranslation = "Saya membeli tiket dari penjual tiket.",
        sentenceWithBlank = "____ 问 售票员 买 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "票。:piào.", "售票员:shòupiàoyuán", "买:mǎi"),
        correctAnswer = "我,票。",
        audioToSpeak = "我问售票员买票。"
    ),
    Exercise(
        id = "u91_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "剧院",
        targetPinyin = "jùyuàn",
        targetTranslation = "Gedung teater",
        correctAnswer = "Gedung teater",
        audioToSpeak = "剧院",
        pictureOptions = listOf(
            PictureOption("u91_s4_p1_opt1_1", "Gedung teater", "", R.drawable.art_art_actor, true),
            PictureOption("u91_s4_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u91_s4_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u91_s4_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u91_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "售票员",
        targetPinyin = "shòupiàoyuán",
        targetTranslation = "Penjual tiket",
        correctAnswer = "Penjual tiket",
        audioToSpeak = "售票员",
        pictureOptions = listOf(
            PictureOption("u91_s4_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u91_s4_p1_opt2_1", "Penjual tiket", "", R.drawable.art_tour_flight_ticket, true),
            PictureOption("u91_s4_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u91_s4_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u91_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "台",
        targetPinyin = "tái",
        targetTranslation = "Panggung / satuan perangkat",
        correctAnswer = "Panggung / satuan perangkat",
        audioToSpeak = "台",
        pictureOptions = listOf(
            PictureOption("u91_s4_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u91_s4_p1_q3_pc1_opt4", "Panggung / satuan perangkat", "", R.drawable.art_tech_ai_robot, true),
            PictureOption("u91_s4_p1_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u91_s4_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u91_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u91_s4_p1_m3_1", "剧院", "jùyuàn", "Gedung teater"),
            MatchPairItem("u91_s4_p1_m3_2", "售票员", "shòupiàoyuán", "Penjual tiket"),
            MatchPairItem("u91_s4_p1_m3_3", "台", "tái", "Panggung / satuan perangkat")
        )
    ),

    Exercise(
        id = "u91_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Gedung teater",
        sentenceWithBlank = "剧院 (________)",
        targetHanzi = "剧院",
        targetPinyin = "jùyuàn",
        correctAnswer = "juyuan",
        keyboardKeys = listOf("j", "u", "y", "a", "n", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "剧院"
    ),

    Exercise(
        id = "u91_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Penjual tiket",
        sentenceWithBlank = "售票员 (________)",
        targetHanzi = "售票员",
        targetPinyin = "shòupiàoyuán",
        correctAnswer = "shoupiaoyuan",
        keyboardKeys = listOf("s", "h", "o", "u", "p", "i", "a", "y", "n", "e", "g", "t"),
        audioToSpeak = "售票员"
    ),

    Exercise(
        id = "u91_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 个 剧院 很 大。",
        targetPinyin = "Zhè ge jùyuàn hěn dà.",
        targetTranslation = "Gedung teater ini sangat besar.",
        correctAnswer = "Gedung teater ini sangat besar.",
        audioToSpeak = "这个剧院很大。",
        options = listOf(
            "Gedung teater ini sangat besar.",
            "Suara nyanyiannya sangat merdu.",
            "Di dalam kamar ada sebuah alat musik petik.",
            "Semua orang menyukai suara nyanyiannya."
        )
    ),

    Exercise(
        id = "u91_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 问 售票员 买 票。",
        targetPinyin = "Wǒ wèn shòupiàoyuán mǎi piào.",
        targetTranslation = "Saya membeli tiket dari penjual tiket.",
        correctAnswer = "Saya membeli tiket dari penjual tiket.",
        illustrationRes = 0,
        audioToSpeak = "我问售票员买票。",
        options = listOf(
            "Saya membeli tiket dari penjual tiket.",
            "Penjual tiket bekerja di pintu masuk gedung teater.",
            "Kami pergi berekreasi ke taman.",
            "Di malam hari ada banyak bintang."
        )
    ),

    Exercise(
        id = "u91_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Gedung teater ini sangat besar.",
        targetHanzi = "这 个 剧院 很 大。",
        targetPinyin = "Zhè ge jùyuàn hěn dà.",
        wordChips = listOf("大。:dà.", "很:hěn", "剧院:jùyuàn", "这:Zhè", "个:ge"),
        correctAnswer = "这,个,剧院,很,大。",
        illustrationRes = 0,
        audioToSpeak = "这个剧院很大。"
    ),

    Exercise(
        id = "u91_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya membeli tiket dari penjual tiket.",
        targetHanzi = "我 问 售票员 买 票。",
        targetPinyin = "Wǒ wèn shòupiàoyuán mǎi piào.",
        wordChips = listOf("票。:piào.", "售票员:shòupiàoyuán", "我:Wǒ", "买:mǎi", "问:wèn"),
        correctAnswer = "我,问,售票员,买,票。",
        audioToSpeak = "我问售票员买票。"
    )
)

val bab91Stage4Part2Exercises = listOf(
    Exercise(
        id = "u91_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "售票员",
        targetPinyin = "shòupiàoyuán",
        targetTranslation = "Penjual tiket",
        correctAnswer = "Penjual tiket",
        audioToSpeak = "售票员",
        pictureOptions = listOf(
            PictureOption("u91_s4_p2_opt1_1", "Penjual tiket", "", R.drawable.art_tour_flight_ticket, true),
            PictureOption("u91_s4_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u91_s4_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u91_s4_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u91_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "台",
        targetPinyin = "tái",
        targetTranslation = "Panggung / satuan perangkat",
        correctAnswer = "Panggung / satuan perangkat",
        audioToSpeak = "台",
        pictureOptions = listOf(
            PictureOption("u91_s4_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u91_s4_p2_opt2_1", "Panggung / satuan perangkat", "", R.drawable.art_tech_ai_robot, true),
            PictureOption("u91_s4_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u91_s4_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u91_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "剧院",
        targetPinyin = "jùyuàn",
        targetTranslation = "Gedung teater",
        correctAnswer = "Gedung teater",
        audioToSpeak = "剧院",
        pictureOptions = listOf(
            PictureOption("u91_s4_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u91_s4_p2_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u91_s4_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u91_s4_p2_q3_pc1_opt4", "Gedung teater", "", R.drawable.art_art_actor, true)
        )
    ),
    Exercise(
        id = "u91_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u91_s4_p2_m3_1", "剧院", "jùyuàn", "Gedung teater"),
            MatchPairItem("u91_s4_p2_m3_2", "售票员", "shòupiàoyuán", "Penjual tiket"),
            MatchPairItem("u91_s4_p2_m3_3", "台", "tái", "Panggung / satuan perangkat")
        )
    ),

    Exercise(
        id = "u91_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Penjual tiket",
        sentenceWithBlank = "售票员 (________)",
        targetHanzi = "售票员",
        targetPinyin = "shòupiàoyuán",
        correctAnswer = "shoupiaoyuan",
        keyboardKeys = listOf("s", "h", "o", "u", "p", "i", "a", "y", "n", "e", "g", "t"),
        audioToSpeak = "售票员"
    ),

    Exercise(
        id = "u91_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Panggung / satuan perangkat",
        sentenceWithBlank = "台 (________)",
        targetHanzi = "台",
        targetPinyin = "tái",
        correctAnswer = "tai",
        keyboardKeys = listOf("t", "a", "i", "e", "o", "u", "n", "g", "h", "s", "l", "m"),
        audioToSpeak = "台"
    ),

    Exercise(
        id = "u91_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爸爸 买 了 一 台 电视。",
        targetPinyin = "Bàba mǎi le yì tái diànshì.",
        targetTranslation = "Ayah membeli satu unit televisi.",
        correctAnswer = "Ayah membeli satu unit televisi.",
        audioToSpeak = "爸爸买了一台电视。",
        options = listOf(
            "Ayah membeli satu unit televisi.",
            "Di dalam kamar ada sebuah alat musik petik.",
            "Semua orang menyukai suara nyanyiannya.",
            "Gedung teater ini sangat besar."
        )
    ),

    Exercise(
        id = "u91_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "售票员 在 剧院 门口 工作。",
        targetPinyin = "Shòupiàoyuán zài jùyuàn ménkǒu gōngzuò.",
        targetTranslation = "Penjual tiket bekerja di pintu masuk gedung teater.",
        correctAnswer = "Penjual tiket bekerja di pintu masuk gedung teater.",
        illustrationRes = 0,
        audioToSpeak = "售票员在剧院门口工作。",
        options = listOf(
            "Penjual tiket bekerja di pintu masuk gedung teater.",
            "Kami pergi berekreasi ke taman.",
            "Di malam hari ada banyak bintang.",
            "Akhir pekan ayah mengajak kami pergi jalan-jalan."
        )
    ),

    Exercise(
        id = "u91_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ayah membeli satu unit televisi.",
        targetHanzi = "爸爸 买 了 一 台 电视。",
        targetPinyin = "Bàba mǎi le yì tái diànshì.",
        wordChips = listOf("一:yì", "买:mǎi", "台:tái", "爸爸:Bàba", "电视。:diànshì.", "了:le"),
        correctAnswer = "爸爸,买,了,一,台,电视。",
        illustrationRes = 0,
        audioToSpeak = "爸爸买了一台电视。"
    ),

    Exercise(
        id = "u91_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Penjual tiket bekerja di pintu masuk gedung teater.",
        targetHanzi = "售票员 在 剧院 门口 工作。",
        targetPinyin = "Shòupiàoyuán zài jùyuàn ménkǒu gōngzuò.",
        wordChips = listOf("售票员:Shòupiàoyuán", "工作。:gōngzuò.", "剧院:jùyuàn", "在:zài", "门口:ménkǒu"),
        correctAnswer = "售票员,在,剧院,门口,工作。",
        audioToSpeak = "售票员在剧院门口工作。"
    )
)
