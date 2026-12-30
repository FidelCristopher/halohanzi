package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab131Stage7Part1Exercises = listOf(
    Exercise(
        id = "u131_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "行李可以存放这里。",
        targetPinyin = "Xíngli kěyǐ cúnfàng zhèlǐ.",
        targetTranslation = "Bagasi bisa dititipkan di sini.",
        dialogueSpeakerText = "过年收到很多压岁钱。",
        dialogueSpeakerPinyin = "Guònián shōudào hěnduō yāsuìqián.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("行李:Xíngli", "存放:cúnfàng", "可以:kěyǐ", "这里。:zhèlǐ."),
        correctAnswer = "行李,可以,存放,这里。",
        audioToSpeak = "行李可以存放这里。"
    ),
    Exercise(
        id = "u131_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "过年收到很多压岁钱。",
        targetPinyin = "Guònián shōudào hěnduō yāsuìqián.",
        targetTranslation = "Saat Tahun Baru menerima banyak angpao.",
        dialogueSpeakerText = "行李可以存放这里。",
        dialogueSpeakerPinyin = "Xíngli kěyǐ cúnfàng zhèlǐ.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("收到:shōudào", "很多:hěnduō", "过年:Guònián", "压岁钱。:yāsuìqián."),
        correctAnswer = "过年,收到,很多,压岁钱。",
        audioToSpeak = "过年收到很多压岁钱。"
    ),
    Exercise(
        id = "u131_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "行李可以存放这里。",
        targetPinyin = "Xíngli kěyǐ cúnfàng zhèlǐ.",
        targetTranslation = "Bagasi bisa dititipkan di sini.",
        sentenceWithBlank = "____ 可以 存放 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("行李:Xíngli", "这里。:zhèlǐ.", "存放:cúnfàng", "可以:kěyǐ"),
        correctAnswer = "行李,这里。",
        audioToSpeak = "行李可以存放这里。"
    ),
    Exercise(
        id = "u131_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "过年收到很多压岁钱。",
        targetPinyin = "Guònián shōudào hěnduō yāsuìqián.",
        targetTranslation = "Saat Tahun Baru menerima banyak angpao.",
        sentenceWithBlank = "____ 收到 很多 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("过年:Guònián", "压岁钱。:yāsuìqián.", "收到:shōudào", "很多:hěnduō"),
        correctAnswer = "过年,压岁钱。",
        audioToSpeak = "过年收到很多压岁钱。"
    ),
    Exercise(
        id = "u131_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "存放",
        targetPinyin = "cúnfàng",
        targetTranslation = "menyimpan, menitipkan",
        correctAnswer = "menyimpan, menitipkan",
        audioToSpeak = "存放",
        pictureOptions = listOf(
            PictureOption("u131_s7_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u131_s7_p1_opt1_1", "menyimpan, menitipkan", "", R.drawable.art_time_clock, true),
            PictureOption("u131_s7_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u131_s7_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u131_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "压岁钱",
        targetPinyin = "yāsuìqián",
        targetTranslation = "uang angpao Tahun Baru",
        correctAnswer = "uang angpao Tahun Baru",
        audioToSpeak = "压岁钱",
        pictureOptions = listOf(
            PictureOption("u131_s7_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u131_s7_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u131_s7_p1_opt2_1", "uang angpao Tahun Baru", "", R.drawable.art_yuan_currency, true),
            PictureOption("u131_s7_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u131_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u131_s7_p1_m3_1", "存放", "cúnfàng", "menyimpan, menitipkan"),
            MatchPairItem("u131_s7_p1_m3_2", "压岁钱", "yāsuìqián", "uang angpao Tahun Baru")
        )
    ),

    Exercise(
        id = "u131_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyimpan, menitipkan",
        sentenceWithBlank = "存放 (________)",
        targetHanzi = "存放",
        targetPinyin = "cúnfàng",
        correctAnswer = "cunfang",
        keyboardKeys = listOf("c", "u", "n", "f", "a", "g", "e", "i", "o", "h", "s", "t"),
        audioToSpeak = "存放"
    ),

    Exercise(
        id = "u131_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "uang angpao Tahun Baru",
        sentenceWithBlank = "压岁钱 (________)",
        targetHanzi = "压岁钱",
        targetPinyin = "yāsuìqián",
        correctAnswer = "yasuiqian",
        keyboardKeys = listOf("y", "a", "s", "u", "i", "q", "n", "e", "o", "g", "h", "t"),
        audioToSpeak = "压岁钱"
    ),

    Exercise(
        id = "u131_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "行李 可以 存放 这里。",
        targetPinyin = "Xíngli kěyǐ cúnfàng zhèlǐ.",
        targetTranslation = "Bagasi bisa dititipkan di sini.",
        correctAnswer = "Bagasi bisa dititipkan di sini.",
        audioToSpeak = "行李可以存放这里。",
        options = listOf(
            "Bagasi bisa dititipkan di sini.",
            "Dia sangat peduli pada perasaan keluarganya.",
            "Sepatu ini agak sempit.",
            "Ini adalah situasi darurat."
        )
    ),

    Exercise(
        id = "u131_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "过年 收到 很多 压岁钱。",
        targetPinyin = "Guònián shōudào hěnduō yāsuìqián.",
        targetTranslation = "Saat Tahun Baru menerima banyak angpao.",
        correctAnswer = "Saat Tahun Baru menerima banyak angpao.",
        illustrationRes = 0,
        audioToSpeak = "过年收到很多压岁钱。",
        options = listOf(
            "Saat Tahun Baru menerima banyak angpao.",
            "Semua orang berdiskusi sengit mengenai masalah ini.",
            "Bagasi bisa dititipkan di sini.",
            "Ibu membantu saya menabung uang angpao ke bank."
        )
    ),

    Exercise(
        id = "u131_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bagasi bisa dititipkan di sini.",
        targetHanzi = "行李 可以 存放 这里。",
        targetPinyin = "Xíngli kěyǐ cúnfàng zhèlǐ.",
        wordChips = listOf("行李:Xíngli", "存放:cúnfàng", "可以:kěyǐ", "这里。:zhèlǐ."),
        correctAnswer = "行李,可以,存放,这里。",
        illustrationRes = 0,
        audioToSpeak = "行李可以存放这里。"
    ),

    Exercise(
        id = "u131_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat Tahun Baru menerima banyak angpao.",
        targetHanzi = "过年 收到 很多 压岁钱。",
        targetPinyin = "Guònián shōudào hěnduō yāsuìqián.",
        wordChips = listOf("收到:shōudào", "很多:hěnduō", "过年:Guònián", "压岁钱。:yāsuìqián."),
        correctAnswer = "过年,收到,很多,压岁钱。",
        audioToSpeak = "过年收到很多压岁钱。"
    )
)

val bab131Stage7Part2Exercises = listOf(
    Exercise(
        id = "u131_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "压岁钱",
        targetPinyin = "yāsuìqián",
        targetTranslation = "uang angpao Tahun Baru",
        correctAnswer = "uang angpao Tahun Baru",
        audioToSpeak = "压岁钱",
        pictureOptions = listOf(
            PictureOption("u131_s7_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u131_s7_p2_opt1_1", "uang angpao Tahun Baru", "", R.drawable.art_yuan_currency, true),
            PictureOption("u131_s7_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u131_s7_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u131_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "存放",
        targetPinyin = "cúnfàng",
        targetTranslation = "menyimpan, menitipkan",
        correctAnswer = "menyimpan, menitipkan",
        audioToSpeak = "存放",
        pictureOptions = listOf(
            PictureOption("u131_s7_p2_q2_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u131_s7_p2_q2_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u131_s7_p2_q2_pc1_opt4", "menyimpan, menitipkan", "", R.drawable.art_time_clock, true),
            PictureOption("u131_s7_p2_q2_pc1_opt3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u131_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u131_s7_p2_m2_1", "存放", "cúnfàng", "menyimpan, menitipkan"),
            MatchPairItem("u131_s7_p2_m2_2", "压岁钱", "yāsuìqián", "uang angpao Tahun Baru")
        )
    ),

    Exercise(
        id = "u131_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "uang angpao Tahun Baru",
        sentenceWithBlank = "压岁钱 (________)",
        targetHanzi = "压岁钱",
        targetPinyin = "yāsuìqián",
        correctAnswer = "yasuiqian",
        keyboardKeys = listOf("y", "a", "s", "u", "i", "q", "n", "e", "o", "g", "h", "t"),
        audioToSpeak = "压岁钱"
    ),

    Exercise(
        id = "u131_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 帮我 把 压岁钱 存进 银行。",
        targetPinyin = "Māma bāngwǒ bǎ yāsuìqián cúnjìn yínháng.",
        targetTranslation = "Ibu membantu saya menabung uang angpao ke bank.",
        correctAnswer = "Ibu membantu saya menabung uang angpao ke bank.",
        audioToSpeak = "妈妈帮我把压岁钱存进银行。",
        options = listOf(
            "Ibu membantu saya menabung uang angpao ke bank.",
            "Sepatu ini agak sempit.",
            "Ini adalah situasi darurat.",
            "Kerja sama kedua perusahaan kami sangat erat."
        )
    ),

    Exercise(
        id = "u131_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "贵重 物品请 存放在 安全 的 地方。",
        targetPinyin = "Guìzhòng wùpǐnqǐng cúnfàngzài ānquán de dìfang.",
        targetTranslation = "Barang berharga harap disimpan di tempat yang aman.",
        correctAnswer = "Barang berharga harap disimpan di tempat yang aman.",
        illustrationRes = 0,
        audioToSpeak = "贵重物品请存放在安全的地方。",
        options = listOf(
            "Barang berharga harap disimpan di tempat yang aman.",
            "Bagasi bisa dititipkan di sini.",
            "Saat Tahun Baru menerima banyak angpao.",
            "Ibu membantu saya menabung uang angpao ke bank."
        )
    ),

    Exercise(
        id = "u131_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu membantu saya menabung uang angpao ke bank.",
        targetHanzi = "妈妈 帮我 把 压岁钱 存进 银行。",
        targetPinyin = "Māma bāngwǒ bǎ yāsuìqián cúnjìn yínháng.",
        wordChips = listOf("银行。:yínháng.", "帮我:bāngwǒ", "把:bǎ", "存进:cúnjìn", "压岁钱:yāsuìqián", "妈妈:Māma"),
        correctAnswer = "妈妈,帮我,把,压岁钱,存进,银行。",
        illustrationRes = 0,
        audioToSpeak = "妈妈帮我把压岁钱存进银行。"
    ),

    Exercise(
        id = "u131_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Barang berharga harap disimpan di tempat yang aman.",
        targetHanzi = "贵重 物品请 存放在 安全 的 地方。",
        targetPinyin = "Guìzhòng wùpǐnqǐng cúnfàngzài ānquán de dìfang.",
        wordChips = listOf("地方。:dìfang.", "存放在:cúnfàngzài", "安全:ānquán", "的:de", "贵重:Guìzhòng", "物品请:wùpǐnqǐng"),
        correctAnswer = "贵重,物品请,存放在,安全,的,地方。",
        audioToSpeak = "贵重物品请存放在安全的地方。"
    )
)
