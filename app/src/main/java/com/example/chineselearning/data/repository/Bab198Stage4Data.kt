package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab198Stage4Part1Exercises = listOf(
    Exercise(
        id = "u198_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "凌晨",
        targetPinyin = "língchén",
        targetTranslation = "dini hari",
        correctAnswer = "dini hari",
        audioToSpeak = "凌晨",
        pictureOptions = listOf(
            PictureOption("u198_s4_p1_opt1_1", "dini hari", "", R.drawable.art_time_clock, true),
            PictureOption("u198_s4_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u198_s4_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u198_s4_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u198_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "惊人",
        targetPinyin = "jīngrén",
        targetTranslation = "menakjubkan / mencengangkan",
        correctAnswer = "menakjubkan / mencengangkan",
        audioToSpeak = "惊人",
        pictureOptions = listOf(
            PictureOption("u198_s4_p1_opt2_1", "menakjubkan / mencengangkan", "", R.drawable.art_digi_camera, true),
            PictureOption("u198_s4_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u198_s4_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u198_s4_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u198_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u198_s4_p1_m3_1", "凌晨", "língchén", "dini hari"),
            MatchPairItem("u198_s4_p1_m3_2", "惊人", "jīngrén", "menakjubkan / mencengangkan"),
            MatchPairItem("u198_s4_p1_m3_3", "干燥", "gānzào", "kering (udara/kulit)")
        )
    ),

    Exercise(
        id = "u198_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dini hari",
        sentenceWithBlank = "凌晨 (________)",
        targetHanzi = "凌晨",
        targetPinyin = "língchén",
        correctAnswer = "lingchen",
        keyboardKeys = listOf("l", "i", "n", "g", "c", "h", "e", "a", "o", "u", "s", "t"),
        audioToSpeak = "凌晨"
    ),

    Exercise(
        id = "u198_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menakjubkan / mencengangkan",
        sentenceWithBlank = "惊人 (________)",
        targetHanzi = "惊人",
        targetPinyin = "jīngrén",
        correctAnswer = "jingren",
        keyboardKeys = listOf("j", "i", "n", "g", "r", "e", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "惊人"
    ),

    Exercise(
        id = "u198_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他们 凌晨 四 点 就 出发 去 看 日出",
        targetPinyin = "Tāmen língchén sì diǎn jiù chūfā qù kàn rìchū",
        targetTranslation = "Mereka berangkat pukul empat dini hari untuk melihat matahari terbit.",
        correctAnswer = "Mereka berangkat pukul empat dini hari untuk melihat matahari terbit.",
        audioToSpeak = "他们凌晨四点就出发去看日出",
        options = listOf(
            "Mereka berangkat pukul empat dini hari untuk melihat matahari terbit.",
            "Perusahaan sangat menghargai kemampuan praktik pelamar.",
            "Karena izin sakit dia perlu kelas pengganti di akhir pekan.",
            "Masalah kualitas produk bisa hubungi layanan purna jual pabrik."
        )
    ),

    Exercise(
        id = "u198_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 的 记忆力 简直 惊人",
        targetPinyin = "Tā de jìyìlì jiǎnzhí jīngrén",
        targetTranslation = "Daya ingatnya sungguh menakjubkan.",
        correctAnswer = "Daya ingatnya sungguh menakjubkan.",
        illustrationRes = 0,
        audioToSpeak = "她的记忆力简直惊人",
        options = listOf(
            "Daya ingatnya sungguh menakjubkan.",
            "Cuaca kering ingatlah banyak minum air.",
            "Ketinggian gunung salju ini melebihi lima ribu meter.",
            "Matahari terbenam menyinari permukaan laut yang tenang sangat indah."
        )
    ),

    Exercise(
        id = "u198_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mereka berangkat pukul empat dini hari untuk melihat matahari terbit.",
        targetHanzi = "他们 凌晨 四 点 就 出发 去 看 日出",
        targetPinyin = "Tāmen língchén sì diǎn jiù chūfā qù kàn rìchū",
        wordChips = listOf("他们:Tāmen", "凌晨:língchén", "四:sì", "点:diǎn", "就:jiù", "出发:chūfā", "去:qù", "看:kàn", "日出:rìchū"),
        correctAnswer = "他们,凌晨,四,点,就,出发,去,看,日出",
        illustrationRes = 0,
        audioToSpeak = "他们凌晨四点就出发去看日出"
    ),

    Exercise(
        id = "u198_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Daya ingatnya sungguh menakjubkan.",
        targetHanzi = "她 的 记忆力 简直 惊人",
        targetPinyin = "Tā de jìyìlì jiǎnzhí jīngrén",
        wordChips = listOf("她:Tā", "的:de", "记忆力:jìyìlì", "简直:jiǎnzhí", "惊人:jīngrén"),
        correctAnswer = "她,的,记忆力,简直,惊人",
        audioToSpeak = "她的记忆力简直惊人"
    )
)

val bab198Stage4Part2Exercises = listOf(
    Exercise(
        id = "u198_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "惊人",
        targetPinyin = "jīngrén",
        targetTranslation = "menakjubkan / mencengangkan",
        correctAnswer = "menakjubkan / mencengangkan",
        audioToSpeak = "惊人",
        pictureOptions = listOf(
            PictureOption("u198_s4_p2_opt1_1", "menakjubkan / mencengangkan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u198_s4_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u198_s4_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u198_s4_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u198_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "干燥",
        targetPinyin = "gānzào",
        targetTranslation = "kering (udara/kulit)",
        correctAnswer = "kering (udara/kulit)",
        audioToSpeak = "干燥",
        pictureOptions = listOf(
            PictureOption("u198_s4_p2_opt2_1", "kering (udara/kulit)", "", R.drawable.art_weather_hot, true),
            PictureOption("u198_s4_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u198_s4_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u198_s4_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u198_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u198_s4_p2_m3_1", "凌晨", "língchén", "dini hari"),
            MatchPairItem("u198_s4_p2_m3_2", "惊人", "jīngrén", "menakjubkan / mencengangkan"),
            MatchPairItem("u198_s4_p2_m3_3", "干燥", "gānzào", "kering (udara/kulit)")
        )
    ),

    Exercise(
        id = "u198_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menakjubkan / mencengangkan",
        sentenceWithBlank = "惊人 (________)",
        targetHanzi = "惊人",
        targetPinyin = "jīngrén",
        correctAnswer = "jingren",
        keyboardKeys = listOf("j", "i", "n", "g", "r", "e", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "惊人"
    ),

    Exercise(
        id = "u198_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kering (udara/kulit)",
        sentenceWithBlank = "干燥 (________)",
        targetHanzi = "干燥",
        targetPinyin = "gānzào",
        correctAnswer = "ganzao",
        keyboardKeys = listOf("g", "a", "n", "z", "o", "e", "i", "u", "h", "s", "t", "l"),
        audioToSpeak = "干燥"
    ),

    Exercise(
        id = "u198_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "北方 的 冬天 气候 比较 干燥",
        targetPinyin = "Běifāng de dōngtiān qìhòu bǐjiào gānzào",
        targetTranslation = "Iklim musim dingin di utara cukup kering.",
        correctAnswer = "Iklim musim dingin di utara cukup kering.",
        audioToSpeak = "北方的冬天气候比较干燥",
        options = listOf(
            "Iklim musim dingin di utara cukup kering.",
            "Karena izin sakit dia perlu kelas pengganti di akhir pekan.",
            "Masalah kualitas produk bisa hubungi layanan purna jual pabrik.",
            "Mereka berangkat pukul empat dini hari untuk melihat matahari terbit."
        )
    ),

    Exercise(
        id = "u198_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "天气 干燥 要 记得 多 喝 水",
        targetPinyin = "Tiānqì gānzào yào jìde duō hē shuǐ",
        targetTranslation = "Cuaca kering ingatlah banyak minum air.",
        correctAnswer = "Cuaca kering ingatlah banyak minum air.",
        illustrationRes = 0,
        audioToSpeak = "天气干燥要记得多喝水",
        options = listOf(
            "Cuaca kering ingatlah banyak minum air.",
            "Ketinggian gunung salju ini melebihi lima ribu meter.",
            "Matahari terbenam menyinari permukaan laut yang tenang sangat indah.",
            "Kami mendaki dua jam akhirnya sampai di puncak gunung."
        )
    ),

    Exercise(
        id = "u198_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Iklim musim dingin di utara cukup kering.",
        targetHanzi = "北方 的 冬天 气候 比较 干燥",
        targetPinyin = "Běifāng de dōngtiān qìhòu bǐjiào gānzào",
        wordChips = listOf("北方:Běifāng", "的:de", "冬天:dōngtiān", "气候:qìhòu", "比较:bǐjiào", "干燥:gānzào"),
        correctAnswer = "北方,的,冬天,气候,比较,干燥",
        illustrationRes = 0,
        audioToSpeak = "北方的冬天气候比较干燥"
    ),

    Exercise(
        id = "u198_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Cuaca kering ingatlah banyak minum air.",
        targetHanzi = "天气 干燥 要 记得 多 喝 水",
        targetPinyin = "Tiānqì gānzào yào jìde duō hē shuǐ",
        wordChips = listOf("天气:Tiānqì", "干燥:gānzào", "要:yào", "记得:jìde", "多:duō", "喝:hē", "水:shuǐ"),
        correctAnswer = "天气,干燥,要,记得,多,喝,水",
        audioToSpeak = "天气干燥要记得多喝水"
    )
)
