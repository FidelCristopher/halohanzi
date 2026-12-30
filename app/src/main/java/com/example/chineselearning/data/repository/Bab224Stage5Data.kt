package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab224Stage5Part1Exercises = listOf(
    Exercise(
        id = "u224_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "暴雨过后空气格外清新凉爽",
        targetPinyin = "Bàoyǔ guòhòu kōngqì géwài qīngxīn liángshuǎng",
        targetTranslation = "Setelah hujan badai udara luar biasa segar dan sejuk.",
        dialogueSpeakerText = "这部电影已经拍完正在做后期剪辑",
        dialogueSpeakerPinyin = "Zhèbù diànyǐng yǐjīng pāiwán zhèngzài zuò hòuqī jiǎnjí",
        dialogueBlankIsFirst = true,
        wordChips = listOf("空气:kōngqì", "过后:guòhòu", "暴雨:Bàoyǔ", "清新:qīngxīn", "格外:géwài", "凉爽:liángshuǎng"),
        correctAnswer = "暴雨,过后,空气,格外,清新,凉爽",
        audioToSpeak = "暴雨过后空气格外清新凉爽"
    ),
    Exercise(
        id = "u224_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这部电影已经拍完正在做后期剪辑",
        targetPinyin = "Zhèbù diànyǐng yǐjīng pāiwán zhèngzài zuò hòuqī jiǎnjí",
        targetTranslation = "Film ini sudah selesai syuting, sedang tahap penyuntingan akhir.",
        dialogueSpeakerText = "暴雨过后空气格外清新凉爽",
        dialogueSpeakerPinyin = "Bàoyǔ guòhòu kōngqì géwài qīngxīn liángshuǎng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("做:zuò", "已经:yǐjīng", "后期:hòuqī", "正在:zhèngzài", "电影:diànyǐng", "拍完:pāiwán", "这部:Zhèbù", "剪辑:jiǎnjí"),
        correctAnswer = "这部,电影,已经,拍完,正在,做,后期,剪辑",
        audioToSpeak = "这部电影已经拍完正在做后期剪辑"
    ),
    Exercise(
        id = "u224_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "暴雨过后空气格外清新凉爽",
        targetPinyin = "Bàoyǔ guòhòu kōngqì géwài qīngxīn liángshuǎng",
        targetTranslation = "Setelah hujan badai udara luar biasa segar dan sejuk.",
        sentenceWithBlank = "____ 过后 空气 格外 清新 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("暴雨:Bàoyǔ", "凉爽:liángshuǎng", "空气:kōngqì", "过后:guòhòu"),
        correctAnswer = "暴雨,凉爽",
        audioToSpeak = "暴雨过后空气格外清新凉爽"
    ),
    Exercise(
        id = "u224_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这部电影已经拍完正在做后期剪辑",
        targetPinyin = "Zhèbù diànyǐng yǐjīng pāiwán zhèngzài zuò hòuqī jiǎnjí",
        targetTranslation = "Film ini sudah selesai syuting, sedang tahap penyuntingan akhir.",
        sentenceWithBlank = "____ 电影 已经 拍完 正在 做 后期 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这部:Zhèbù", "剪辑:jiǎnjí", "做:zuò", "已经:yǐjīng"),
        correctAnswer = "这部,剪辑",
        audioToSpeak = "这部电影已经拍完正在做后期剪辑"
    ),
    Exercise(
        id = "u224_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "过后",
        targetPinyin = "guòhòu",
        targetTranslation = "setelah (kejadian)",
        correctAnswer = "setelah (kejadian)",
        audioToSpeak = "过后",
        pictureOptions = listOf(
            PictureOption("u224_s5_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u224_s5_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u224_s5_p1_opt1_1", "setelah (kejadian)", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u224_s5_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u224_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "后期",
        targetPinyin = "hòuqī",
        targetTranslation = "tahap akhir / pascaproduksi",
        correctAnswer = "tahap akhir / pascaproduksi",
        audioToSpeak = "后期",
        pictureOptions = listOf(
            PictureOption("u224_s5_p1_opt2_1", "tahap akhir / pascaproduksi", "", R.drawable.art_calendar_clock, true),
            PictureOption("u224_s5_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u224_s5_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u224_s5_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u224_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "往后",
        targetPinyin = "wǎnghòu",
        targetTranslation = "ke depannya / mundur",
        correctAnswer = "ke depannya / mundur",
        audioToSpeak = "往后",
        pictureOptions = listOf(
            PictureOption("u224_s5_p1_q3_pc1_opt1", "ke depannya / mundur", "", R.drawable.art_gram_future, true),
            PictureOption("u224_s5_p1_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u224_s5_p1_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u224_s5_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u224_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u224_s5_p1_m3_1", "过后", "guòhòu", "setelah (kejadian)"),
            MatchPairItem("u224_s5_p1_m3_2", "后期", "hòuqī", "tahap akhir / pascaproduksi"),
            MatchPairItem("u224_s5_p1_m3_3", "往后", "wǎnghòu", "ke depannya / mundur")
        )
    ),

    Exercise(
        id = "u224_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "setelah (kejadian)",
        sentenceWithBlank = "过后 (________)",
        targetHanzi = "过后",
        targetPinyin = "guòhòu",
        correctAnswer = "guohou",
        keyboardKeys = listOf("g", "u", "o", "h", "a", "e", "i", "n", "s", "t", "l", "m"),
        audioToSpeak = "过后"
    ),

    Exercise(
        id = "u224_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tahap akhir / pascaproduksi",
        sentenceWithBlank = "后期 (________)",
        targetHanzi = "后期",
        targetPinyin = "hòuqī",
        correctAnswer = "houqi",
        keyboardKeys = listOf("h", "o", "u", "q", "i", "a", "e", "n", "g", "s", "t", "l"),
        audioToSpeak = "后期"
    ),

    Exercise(
        id = "u224_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "暴雨 过后 空气 格外 清新 凉爽",
        targetPinyin = "Bàoyǔ guòhòu kōngqì géwài qīngxīn liángshuǎng",
        targetTranslation = "Setelah hujan badai udara luar biasa segar dan sejuk.",
        correctAnswer = "Setelah hujan badai udara luar biasa segar dan sejuk.",
        audioToSpeak = "暴雨过后空气格外清新凉爽",
        options = listOf(
            "Setelah hujan badai udara luar biasa segar dan sejuk.",
            "Terima kasih kepada tim penyelamat pemberani yang berjuang siang malam.",
            "Dengan bantuan semua orang pembangunan kembali kampung segera dimulai.",
            "Banyak menanam pohon efektif menahan angin dan mencegah bencana."
        )
    ),

    Exercise(
        id = "u224_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这部 电影 已经 拍完 正在 做 后期 剪辑",
        targetPinyin = "Zhèbù diànyǐng yǐjīng pāiwán zhèngzài zuò hòuqī jiǎnjí",
        targetTranslation = "Film ini sudah selesai syuting, sedang tahap penyuntingan akhir.",
        correctAnswer = "Film ini sudah selesai syuting, sedang tahap penyuntingan akhir.",
        illustrationRes = 0,
        audioToSpeak = "这部电影已经拍完正在做后期剪辑",
        options = listOf(
            "Film ini sudah selesai syuting, sedang tahap penyuntingan akhir.",
            "Ke depannya kita harus lebih memperhatikan kesehatan tubuh.",
            "Mohon Anda mundur sedikit satu langkah, terima kasih.",
            "Menghadapi kesulitan tak boleh mundur, harus berani maju."
        )
    ),

    Exercise(
        id = "u224_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah hujan badai udara luar biasa segar dan sejuk.",
        targetHanzi = "暴雨 过后 空气 格外 清新 凉爽",
        targetPinyin = "Bàoyǔ guòhòu kōngqì géwài qīngxīn liángshuǎng",
        wordChips = listOf("空气:kōngqì", "过后:guòhòu", "暴雨:Bàoyǔ", "清新:qīngxīn", "格外:géwài", "凉爽:liángshuǎng"),
        correctAnswer = "暴雨,过后,空气,格外,清新,凉爽",
        illustrationRes = 0,
        audioToSpeak = "暴雨过后空气格外清新凉爽"
    ),

    Exercise(
        id = "u224_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Film ini sudah selesai syuting, sedang tahap penyuntingan akhir.",
        targetHanzi = "这部 电影 已经 拍完 正在 做 后期 剪辑",
        targetPinyin = "Zhèbù diànyǐng yǐjīng pāiwán zhèngzài zuò hòuqī jiǎnjí",
        wordChips = listOf("做:zuò", "已经:yǐjīng", "后期:hòuqī", "正在:zhèngzài", "电影:diànyǐng", "拍完:pāiwán", "这部:Zhèbù", "剪辑:jiǎnjí"),
        correctAnswer = "这部,电影,已经,拍完,正在,做,后期,剪辑",
        audioToSpeak = "这部电影已经拍完正在做后期剪辑"
    )
)

val bab224Stage5Part2Exercises = listOf(
    Exercise(
        id = "u224_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "后期",
        targetPinyin = "hòuqī",
        targetTranslation = "tahap akhir / pascaproduksi",
        correctAnswer = "tahap akhir / pascaproduksi",
        audioToSpeak = "后期",
        pictureOptions = listOf(
            PictureOption("u224_s5_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u224_s5_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u224_s5_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u224_s5_p2_opt1_1", "tahap akhir / pascaproduksi", "", R.drawable.art_calendar_clock, true)
        )
    ),

    Exercise(
        id = "u224_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "往后",
        targetPinyin = "wǎnghòu",
        targetTranslation = "ke depannya / mundur",
        correctAnswer = "ke depannya / mundur",
        audioToSpeak = "往后",
        pictureOptions = listOf(
            PictureOption("u224_s5_p2_opt2_1", "ke depannya / mundur", "", R.drawable.art_gram_future, true),
            PictureOption("u224_s5_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u224_s5_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u224_s5_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u224_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "过后",
        targetPinyin = "guòhòu",
        targetTranslation = "setelah (kejadian)",
        correctAnswer = "setelah (kejadian)",
        audioToSpeak = "过后",
        pictureOptions = listOf(
            PictureOption("u224_s5_p2_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u224_s5_p2_q3_pc1_opt4", "setelah (kejadian)", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u224_s5_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u224_s5_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u224_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u224_s5_p2_m3_1", "过后", "guòhòu", "setelah (kejadian)"),
            MatchPairItem("u224_s5_p2_m3_2", "后期", "hòuqī", "tahap akhir / pascaproduksi"),
            MatchPairItem("u224_s5_p2_m3_3", "往后", "wǎnghòu", "ke depannya / mundur")
        )
    ),

    Exercise(
        id = "u224_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tahap akhir / pascaproduksi",
        sentenceWithBlank = "后期 (________)",
        targetHanzi = "后期",
        targetPinyin = "hòuqī",
        correctAnswer = "houqi",
        keyboardKeys = listOf("h", "o", "u", "q", "i", "a", "e", "n", "g", "s", "t", "l"),
        audioToSpeak = "后期"
    ),

    Exercise(
        id = "u224_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ke depannya / mundur",
        sentenceWithBlank = "往后 (________)",
        targetHanzi = "往后",
        targetPinyin = "wǎnghòu",
        correctAnswer = "wanghou",
        keyboardKeys = listOf("w", "a", "n", "g", "h", "o", "u", "e", "i", "s", "t", "l"),
        audioToSpeak = "往后"
    ),

    Exercise(
        id = "u224_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "往后 我们 一定 要 更 注意 身体 健康",
        targetPinyin = "Wǎnghòu wǒmen yídìng yào gèng zhùyì shēntǐ jiànkāng",
        targetTranslation = "Ke depannya kita harus lebih memperhatikan kesehatan tubuh.",
        correctAnswer = "Ke depannya kita harus lebih memperhatikan kesehatan tubuh.",
        audioToSpeak = "往后我们一定要更注意身体健康",
        options = listOf(
            "Ke depannya kita harus lebih memperhatikan kesehatan tubuh.",
            "Dengan bantuan semua orang pembangunan kembali kampung segera dimulai.",
            "Banyak menanam pohon efektif menahan angin dan mencegah bencana.",
            "Begadang terlalu malam membuatku mengantuk terus pagi ini."
        )
    ),

    Exercise(
        id = "u224_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "麻烦 您 稍微 往后 退 一 步 谢谢",
        targetPinyin = "Máfan nín shāowēi wǎnghòu tuì yí bù xièxie",
        targetTranslation = "Mohon Anda mundur sedikit satu langkah, terima kasih.",
        correctAnswer = "Mohon Anda mundur sedikit satu langkah, terima kasih.",
        illustrationRes = 0,
        audioToSpeak = "麻烦您稍微往后退一步谢谢",
        options = listOf(
            "Mohon Anda mundur sedikit satu langkah, terima kasih.",
            "Ke depannya kita harus lebih memperhatikan kesehatan tubuh.",
            "Menghadapi kesulitan tak boleh mundur, harus berani maju.",
            "Dibanding kopi dan teh saya lebih suka yang kedua."
        )
    ),

    Exercise(
        id = "u224_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ke depannya kita harus lebih memperhatikan kesehatan tubuh.",
        targetHanzi = "往后 我们 一定 要 更 注意 身体 健康",
        targetPinyin = "Wǎnghòu wǒmen yídìng yào gèng zhùyì shēntǐ jiànkāng",
        wordChips = listOf("身体:shēntǐ", "更:gèng", "往后:Wǎnghòu", "要:yào", "注意:zhùyì", "我们:wǒmen", "一定:yídìng", "健康:jiànkāng"),
        correctAnswer = "往后,我们,一定,要,更,注意,身体,健康",
        illustrationRes = 0,
        audioToSpeak = "往后我们一定要更注意身体健康"
    ),

    Exercise(
        id = "u224_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mohon Anda mundur sedikit satu langkah, terima kasih.",
        targetHanzi = "麻烦 您 稍微 往后 退 一 步 谢谢",
        targetPinyin = "Máfan nín shāowēi wǎnghòu tuì yí bù xièxie",
        wordChips = listOf("麻烦:Máfan", "步:bù", "往后:wǎnghòu", "稍微:shāowēi", "退:tuì", "一:yí", "谢谢:xièxie", "您:nín"),
        correctAnswer = "麻烦,您,稍微,往后,退,一,步,谢谢",
        audioToSpeak = "麻烦您稍微往后退一步谢谢"
    )
)
