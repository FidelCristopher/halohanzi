package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab224Stage4Part1Exercises = listOf(
    Exercise(
        id = "u224_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "在大家的帮助下家园很快开始了重建",
        targetPinyin = "Zài dàjiā de bāngzhù xià jiāyuán hěnkuài kāishǐ le chóngjiàn",
        targetTranslation = "Dengan bantuan semua orang pembangunan kembali kampung segera dimulai.",
        dialogueSpeakerText = "多植树造林可以有效防风防灾",
        dialogueSpeakerPinyin = "Duō zhíshùzàolín kěyǐ yǒuxiào fángfēng fáng zāi",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很快:hěnkuài", "家园:jiāyuán", "在:Zài", "大家:dàjiā", "的:de", "开始:kāishǐ", "帮助:bāngzhù", "下:xià", "重建:chóngjiàn", "了:le"),
        correctAnswer = "在,大家,的,帮助,下,家园,很快,开始,了,重建",
        audioToSpeak = "在大家的帮助下家园很快开始了重建"
    ),
    Exercise(
        id = "u224_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "多植树造林可以有效防风防灾",
        targetPinyin = "Duō zhíshùzàolín kěyǐ yǒuxiào fángfēng fáng zāi",
        targetTranslation = "Banyak menanam pohon efektif menahan angin dan mencegah bencana.",
        dialogueSpeakerText = "在大家的帮助下家园很快开始了重建",
        dialogueSpeakerPinyin = "Zài dàjiā de bāngzhù xià jiāyuán hěnkuài kāishǐ le chóngjiàn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("灾:zāi", "植树造林:zhíshùzàolín", "有效:yǒuxiào", "多:Duō", "防风:fángfēng", "可以:kěyǐ", "防:fáng"),
        correctAnswer = "多,植树造林,可以,有效,防风,防,灾",
        audioToSpeak = "多植树造林可以有效防风防灾"
    ),
    Exercise(
        id = "u224_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "在大家的帮助下家园很快开始了重建",
        targetPinyin = "Zài dàjiā de bāngzhù xià jiāyuán hěnkuài kāishǐ le chóngjiàn",
        targetTranslation = "Dengan bantuan semua orang pembangunan kembali kampung segera dimulai.",
        sentenceWithBlank = "____ 大家 的 帮助 下 家园 很快 开始 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("在:Zài", "重建:chóngjiàn", "很快:hěnkuài", "家园:jiāyuán"),
        correctAnswer = "在,重建",
        audioToSpeak = "在大家的帮助下家园很快开始了重建"
    ),
    Exercise(
        id = "u224_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "多植树造林可以有效防风防灾",
        targetPinyin = "Duō zhíshùzàolín kěyǐ yǒuxiào fángfēng fáng zāi",
        targetTranslation = "Banyak menanam pohon efektif menahan angin dan mencegah bencana.",
        sentenceWithBlank = "____ 植树造林 可以 有效 防风 防 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("多:Duō", "灾:zāi", "植树造林:zhíshùzàolín", "有效:yǒuxiào"),
        correctAnswer = "多,灾",
        audioToSpeak = "多植树造林可以有效防风防灾"
    ),
    Exercise(
        id = "u224_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "重建",
        targetPinyin = "chóngjiàn",
        targetTranslation = "membangun kembali",
        correctAnswer = "membangun kembali",
        audioToSpeak = "重建",
        pictureOptions = listOf(
            PictureOption("u224_s4_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u224_s4_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u224_s4_p1_opt1_1", "membangun kembali", "", R.drawable.art_body_height, true),
            PictureOption("u224_s4_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u224_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "灾",
        targetPinyin = "zāi",
        targetTranslation = "bencana / musibah",
        correctAnswer = "bencana / musibah",
        audioToSpeak = "灾",
        pictureOptions = listOf(
            PictureOption("u224_s4_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u224_s4_p1_opt2_1", "bencana / musibah", "", R.drawable.art_mod_wrong, true),
            PictureOption("u224_s4_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u224_s4_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u224_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "害",
        targetPinyin = "hài",
        targetTranslation = "merugikan",
        correctAnswer = "merugikan",
        audioToSpeak = "害",
        pictureOptions = listOf(
            PictureOption("u224_s4_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u224_s4_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u224_s4_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u224_s4_p1_q3_pc1_opt2", "merugikan", "", R.drawable.art_mod_wrong, true)
        )
    ),
    Exercise(
        id = "u224_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u224_s4_p1_m3_1", "重建", "chóngjiàn", "membangun kembali"),
            MatchPairItem("u224_s4_p1_m3_2", "灾", "zāi", "bencana / musibah"),
            MatchPairItem("u224_s4_p1_m3_3", "害", "hài", "merugikan")
        )
    ),

    Exercise(
        id = "u224_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membangun kembali",
        sentenceWithBlank = "重建 (________)",
        targetHanzi = "重建",
        targetPinyin = "chóngjiàn",
        correctAnswer = "chongjian",
        keyboardKeys = listOf("c", "h", "o", "n", "g", "j", "i", "a", "e", "u", "s", "t"),
        audioToSpeak = "重建"
    ),

    Exercise(
        id = "u224_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bencana / musibah",
        sentenceWithBlank = "灾 (________)",
        targetHanzi = "灾",
        targetPinyin = "zāi",
        correctAnswer = "zai",
        keyboardKeys = listOf("z", "a", "i", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "灾"
    ),

    Exercise(
        id = "u224_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 大家 的 帮助 下 家园 很快 开始 了 重建",
        targetPinyin = "Zài dàjiā de bāngzhù xià jiāyuán hěnkuài kāishǐ le chóngjiàn",
        targetTranslation = "Dengan bantuan semua orang pembangunan kembali kampung segera dimulai.",
        correctAnswer = "Dengan bantuan semua orang pembangunan kembali kampung segera dimulai.",
        audioToSpeak = "在大家的帮助下家园很快开始了重建",
        options = listOf(
            "Dengan bantuan semua orang pembangunan kembali kampung segera dimulai.",
            "Seluruh negeri segera menggelar aksi tanggap darurat bencana.",
            "Pemerintah menampung semua warga terdampak bencana dengan baik.",
            "Terima kasih kepada tim penyelamat pemberani yang berjuang siang malam."
        )
    ),

    Exercise(
        id = "u224_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "多 植树造林 可以 有效 防风 防 灾",
        targetPinyin = "Duō zhíshùzàolín kěyǐ yǒuxiào fángfēng fáng zāi",
        targetTranslation = "Banyak menanam pohon efektif menahan angin dan mencegah bencana.",
        correctAnswer = "Banyak menanam pohon efektif menahan angin dan mencegah bencana.",
        illustrationRes = 0,
        audioToSpeak = "多植树造林可以有效防风防灾",
        options = listOf(
            "Banyak menanam pohon efektif menahan angin dan mencegah bencana.",
            "Merokok merugikan kesehatan diri sendiri dan keluarga.",
            "Setelah hujan badai udara luar biasa segar dan sejuk.",
            "Film ini sudah selesai syuting, sedang tahap penyuntingan akhir."
        )
    ),

    Exercise(
        id = "u224_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dengan bantuan semua orang pembangunan kembali kampung segera dimulai.",
        targetHanzi = "在 大家 的 帮助 下 家园 很快 开始 了 重建",
        targetPinyin = "Zài dàjiā de bāngzhù xià jiāyuán hěnkuài kāishǐ le chóngjiàn",
        wordChips = listOf("很快:hěnkuài", "家园:jiāyuán", "在:Zài", "大家:dàjiā", "的:de", "开始:kāishǐ", "帮助:bāngzhù", "下:xià", "重建:chóngjiàn", "了:le"),
        correctAnswer = "在,大家,的,帮助,下,家园,很快,开始,了,重建",
        illustrationRes = 0,
        audioToSpeak = "在大家的帮助下家园很快开始了重建"
    ),

    Exercise(
        id = "u224_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak menanam pohon efektif menahan angin dan mencegah bencana.",
        targetHanzi = "多 植树造林 可以 有效 防风 防 灾",
        targetPinyin = "Duō zhíshùzàolín kěyǐ yǒuxiào fángfēng fáng zāi",
        wordChips = listOf("灾:zāi", "植树造林:zhíshùzàolín", "有效:yǒuxiào", "多:Duō", "防风:fángfēng", "可以:kěyǐ", "防:fáng"),
        correctAnswer = "多,植树造林,可以,有效,防风,防,灾",
        audioToSpeak = "多植树造林可以有效防风防灾"
    )
)

val bab224Stage4Part2Exercises = listOf(
    Exercise(
        id = "u224_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "灾",
        targetPinyin = "zāi",
        targetTranslation = "bencana / musibah",
        correctAnswer = "bencana / musibah",
        audioToSpeak = "灾",
        pictureOptions = listOf(
            PictureOption("u224_s4_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u224_s4_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u224_s4_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u224_s4_p2_opt1_1", "bencana / musibah", "", R.drawable.art_mod_wrong, true)
        )
    ),

    Exercise(
        id = "u224_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "害",
        targetPinyin = "hài",
        targetTranslation = "merugikan",
        correctAnswer = "merugikan",
        audioToSpeak = "害",
        pictureOptions = listOf(
            PictureOption("u224_s4_p2_opt2_1", "merugikan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u224_s4_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u224_s4_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u224_s4_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u224_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "重建",
        targetPinyin = "chóngjiàn",
        targetTranslation = "membangun kembali",
        correctAnswer = "membangun kembali",
        audioToSpeak = "重建",
        pictureOptions = listOf(
            PictureOption("u224_s4_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u224_s4_p2_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u224_s4_p2_q3_pc1_opt2", "membangun kembali", "", R.drawable.art_body_height, true),
            PictureOption("u224_s4_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u224_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u224_s4_p2_m3_1", "重建", "chóngjiàn", "membangun kembali"),
            MatchPairItem("u224_s4_p2_m3_2", "灾", "zāi", "bencana / musibah"),
            MatchPairItem("u224_s4_p2_m3_3", "害", "hài", "merugikan")
        )
    ),

    Exercise(
        id = "u224_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bencana / musibah",
        sentenceWithBlank = "灾 (________)",
        targetHanzi = "灾",
        targetPinyin = "zāi",
        correctAnswer = "zai",
        keyboardKeys = listOf("z", "a", "i", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "灾"
    ),

    Exercise(
        id = "u224_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merugikan",
        sentenceWithBlank = "害 (________)",
        targetHanzi = "害",
        targetPinyin = "hài",
        correctAnswer = "hai",
        keyboardKeys = listOf("h", "a", "i", "e", "o", "u", "n", "g", "s", "t", "l", "m"),
        audioToSpeak = "害"
    ),

    Exercise(
        id = "u224_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "熬夜 太 晚 害 我 今天 上午 一直 打瞌睡",
        targetPinyin = "Áoyè tài wǎn hài wǒ jīntiān shàngwǔ yìzhí dǎkēshuì",
        targetTranslation = "Begadang terlalu malam membuatku mengantuk terus pagi ini.",
        correctAnswer = "Begadang terlalu malam membuatku mengantuk terus pagi ini.",
        audioToSpeak = "熬夜太晚害我今天上午一直打瞌睡",
        options = listOf(
            "Begadang terlalu malam membuatku mengantuk terus pagi ini.",
            "Pemerintah menampung semua warga terdampak bencana dengan baik.",
            "Terima kasih kepada tim penyelamat pemberani yang berjuang siang malam.",
            "Dengan bantuan semua orang pembangunan kembali kampung segera dimulai."
        )
    ),

    Exercise(
        id = "u224_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "抽烟 对 自己 和 家人 的 健康 都 有 害",
        targetPinyin = "Chōuyān duì zìjǐ hé jiārén de jiànkāng dōu yǒu hài",
        targetTranslation = "Merokok merugikan kesehatan diri sendiri dan keluarga.",
        correctAnswer = "Merokok merugikan kesehatan diri sendiri dan keluarga.",
        illustrationRes = 0,
        audioToSpeak = "抽烟对自己和家人的健康都有害",
        options = listOf(
            "Merokok merugikan kesehatan diri sendiri dan keluarga.",
            "Setelah hujan badai udara luar biasa segar dan sejuk.",
            "Film ini sudah selesai syuting, sedang tahap penyuntingan akhir.",
            "Ke depannya kita harus lebih memperhatikan kesehatan tubuh."
        )
    ),

    Exercise(
        id = "u224_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Begadang terlalu malam membuatku mengantuk terus pagi ini.",
        targetHanzi = "熬夜 太 晚 害 我 今天 上午 一直 打瞌睡",
        targetPinyin = "Áoyè tài wǎn hài wǒ jīntiān shàngwǔ yìzhí dǎkēshuì",
        wordChips = listOf("太:tài", "害:hài", "打瞌睡:dǎkēshuì", "上午:shàngwǔ", "我:wǒ", "熬夜:Áoyè", "晚:wǎn", "今天:jīntiān", "一直:yìzhí"),
        correctAnswer = "熬夜,太,晚,害,我,今天,上午,一直,打瞌睡",
        illustrationRes = 0,
        audioToSpeak = "熬夜太晚害我今天上午一直打瞌睡"
    ),

    Exercise(
        id = "u224_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Merokok merugikan kesehatan diri sendiri dan keluarga.",
        targetHanzi = "抽烟 对 自己 和 家人 的 健康 都 有 害",
        targetPinyin = "Chōuyān duì zìjǐ hé jiārén de jiànkāng dōu yǒu hài",
        wordChips = listOf("家人:jiārén", "和:hé", "对:duì", "都:dōu", "自己:zìjǐ", "的:de", "健康:jiànkāng", "有:yǒu", "害:hài", "抽烟:Chōuyān"),
        correctAnswer = "抽烟,对,自己,和,家人,的,健康,都,有,害",
        audioToSpeak = "抽烟对自己和家人的健康都有害"
    )
)
