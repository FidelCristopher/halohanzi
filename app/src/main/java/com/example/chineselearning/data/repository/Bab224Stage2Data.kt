package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab224Stage2Part1Exercises = listOf(
    Exercise(
        id = "u224_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "连日暴雨导致河水上涨引发了洪水",
        targetPinyin = "Liánrì bàoyǔ dǎozhì héshuǐ shàngzhǎng yǐnfā le hóngshuǐ",
        targetTranslation = "Hujan deras berhari-hari membuat air sungai naik dan memicu banjir.",
        dialogueSpeakerText = "冬季干燥家里要注意用电安全预防火灾",
        dialogueSpeakerPinyin = "Dōngjì gānzào jiālǐ yào zhùyì yòngdiàn ānquán yùfáng huǒzāi",
        dialogueBlankIsFirst = true,
        wordChips = listOf("连日:Liánrì", "导致:dǎozhì", "了:le", "上涨:shàngzhǎng", "洪水:hóngshuǐ", "引发:yǐnfā", "河水:héshuǐ", "暴雨:bàoyǔ"),
        correctAnswer = "连日,暴雨,导致,河水,上涨,引发,了,洪水",
        audioToSpeak = "连日暴雨导致河水上涨引发了洪水"
    ),
    Exercise(
        id = "u224_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "冬季干燥家里要注意用电安全预防火灾",
        targetPinyin = "Dōngjì gānzào jiālǐ yào zhùyì yòngdiàn ānquán yùfáng huǒzāi",
        targetTranslation = "Musim dingin kering, di rumah harus jaga keamanan listrik cegah kebakaran.",
        dialogueSpeakerText = "连日暴雨导致河水上涨引发了洪水",
        dialogueSpeakerPinyin = "Liánrì bàoyǔ dǎozhì héshuǐ shàngzhǎng yǐnfā le hóngshuǐ",
        dialogueBlankIsFirst = false,
        wordChips = listOf("火灾:huǒzāi", "预防:yùfáng", "用电:yòngdiàn", "家里:jiālǐ", "冬季:Dōngjì", "要:yào", "干燥:gānzào", "注意:zhùyì", "安全:ānquán"),
        correctAnswer = "冬季,干燥,家里,要,注意,用电,安全,预防,火灾",
        audioToSpeak = "冬季干燥家里要注意用电安全预防火灾"
    ),
    Exercise(
        id = "u224_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "连日暴雨导致河水上涨引发了洪水",
        targetPinyin = "Liánrì bàoyǔ dǎozhì héshuǐ shàngzhǎng yǐnfā le hóngshuǐ",
        targetTranslation = "Hujan deras berhari-hari membuat air sungai naik dan memicu banjir.",
        sentenceWithBlank = "____ 暴雨 导致 河水 上涨 引发 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("连日:Liánrì", "洪水:hóngshuǐ", "导致:dǎozhì", "了:le"),
        correctAnswer = "连日,洪水",
        audioToSpeak = "连日暴雨导致河水上涨引发了洪水"
    ),
    Exercise(
        id = "u224_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "冬季干燥家里要注意用电安全预防火灾",
        targetPinyin = "Dōngjì gānzào jiālǐ yào zhùyì yòngdiàn ānquán yùfáng huǒzāi",
        targetTranslation = "Musim dingin kering, di rumah harus jaga keamanan listrik cegah kebakaran.",
        sentenceWithBlank = "____ 干燥 家里 要 注意 用电 安全 预防 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("冬季:Dōngjì", "火灾:huǒzāi", "预防:yùfáng", "用电:yòngdiàn"),
        correctAnswer = "冬季,火灾",
        audioToSpeak = "冬季干燥家里要注意用电安全预防火灾"
    ),
    Exercise(
        id = "u224_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "洪水",
        targetPinyin = "hóngshuǐ",
        targetTranslation = "banjir bandang",
        correctAnswer = "banjir bandang",
        audioToSpeak = "洪水",
        pictureOptions = listOf(
            PictureOption("u224_s2_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u224_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u224_s2_p1_opt1_1", "banjir bandang", "", R.drawable.art_weather_rain, true),
            PictureOption("u224_s2_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u224_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "火灾",
        targetPinyin = "huǒzāi",
        targetTranslation = "kebakaran",
        correctAnswer = "kebakaran",
        audioToSpeak = "火灾",
        pictureOptions = listOf(
            PictureOption("u224_s2_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u224_s2_p1_opt2_1", "kebakaran", "", R.drawable.art_weather_hot, true),
            PictureOption("u224_s2_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u224_s2_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u224_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "淹",
        targetPinyin = "yān",
        targetTranslation = "merendam / kebanjiran",
        correctAnswer = "merendam / kebanjiran",
        audioToSpeak = "淹",
        pictureOptions = listOf(
            PictureOption("u224_s2_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u224_s2_p1_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u224_s2_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u224_s2_p1_q3_pc1_opt2", "merendam / kebanjiran", "", R.drawable.art_weather_rain, true)
        )
    ),
    Exercise(
        id = "u224_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u224_s2_p1_m3_1", "洪水", "hóngshuǐ", "banjir bandang"),
            MatchPairItem("u224_s2_p1_m3_2", "火灾", "huǒzāi", "kebakaran"),
            MatchPairItem("u224_s2_p1_m3_3", "淹", "yān", "merendam / kebanjiran")
        )
    ),

    Exercise(
        id = "u224_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "banjir bandang",
        sentenceWithBlank = "洪水 (________)",
        targetHanzi = "洪水",
        targetPinyin = "hóngshuǐ",
        correctAnswer = "hongshui",
        keyboardKeys = listOf("h", "o", "n", "g", "s", "u", "i", "a", "e", "t", "l", "m"),
        audioToSpeak = "洪水"
    ),

    Exercise(
        id = "u224_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kebakaran",
        sentenceWithBlank = "火灾 (________)",
        targetHanzi = "火灾",
        targetPinyin = "huǒzāi",
        correctAnswer = "huozai",
        keyboardKeys = listOf("h", "u", "o", "z", "a", "i", "e", "n", "g", "s", "t", "l"),
        audioToSpeak = "火灾"
    ),

    Exercise(
        id = "u224_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "连日 暴雨 导致 河水 上涨 引发 了 洪水",
        targetPinyin = "Liánrì bàoyǔ dǎozhì héshuǐ shàngzhǎng yǐnfā le hóngshuǐ",
        targetTranslation = "Hujan deras berhari-hari membuat air sungai naik dan memicu banjir.",
        correctAnswer = "Hujan deras berhari-hari membuat air sungai naik dan memicu banjir.",
        audioToSpeak = "连日暴雨导致河水上涨引发了洪水",
        options = listOf(
            "Hujan deras berhari-hari membuat air sungai naik dan memicu banjir.",
            "Tadi malam hujan terlalu deras, jalan rendah terendam genangan air.",
            "Saat terjadi kebakaran jangan sekali-kali naik lift untuk menyelamatkan diri.",
            "Tim penyelamat profesional tiba di lokasi kejadian pada kesempatan pertama."
        )
    ),

    Exercise(
        id = "u224_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "冬季 干燥 家里 要 注意 用电 安全 预防 火灾",
        targetPinyin = "Dōngjì gānzào jiālǐ yào zhùyì yòngdiàn ānquán yùfáng huǒzāi",
        targetTranslation = "Musim dingin kering, di rumah harus jaga keamanan listrik cegah kebakaran.",
        correctAnswer = "Musim dingin kering, di rumah harus jaga keamanan listrik cegah kebakaran.",
        illustrationRes = 0,
        audioToSpeak = "冬季干燥家里要注意用电安全预防火灾",
        options = listOf(
            "Musim dingin kering, di rumah harus jaga keamanan listrik cegah kebakaran.",
            "Seluruh negeri segera menggelar aksi tanggap darurat bencana.",
            "Pemerintah menampung semua warga terdampak bencana dengan baik.",
            "Terima kasih kepada tim penyelamat pemberani yang berjuang siang malam."
        )
    ),

    Exercise(
        id = "u224_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hujan deras berhari-hari membuat air sungai naik dan memicu banjir.",
        targetHanzi = "连日 暴雨 导致 河水 上涨 引发 了 洪水",
        targetPinyin = "Liánrì bàoyǔ dǎozhì héshuǐ shàngzhǎng yǐnfā le hóngshuǐ",
        wordChips = listOf("连日:Liánrì", "导致:dǎozhì", "了:le", "上涨:shàngzhǎng", "洪水:hóngshuǐ", "引发:yǐnfā", "河水:héshuǐ", "暴雨:bàoyǔ"),
        correctAnswer = "连日,暴雨,导致,河水,上涨,引发,了,洪水",
        illustrationRes = 0,
        audioToSpeak = "连日暴雨导致河水上涨引发了洪水"
    ),

    Exercise(
        id = "u224_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musim dingin kering, di rumah harus jaga keamanan listrik cegah kebakaran.",
        targetHanzi = "冬季 干燥 家里 要 注意 用电 安全 预防 火灾",
        targetPinyin = "Dōngjì gānzào jiālǐ yào zhùyì yòngdiàn ānquán yùfáng huǒzāi",
        wordChips = listOf("火灾:huǒzāi", "预防:yùfáng", "用电:yòngdiàn", "家里:jiālǐ", "冬季:Dōngjì", "要:yào", "干燥:gānzào", "注意:zhùyì", "安全:ānquán"),
        correctAnswer = "冬季,干燥,家里,要,注意,用电,安全,预防,火灾",
        audioToSpeak = "冬季干燥家里要注意用电安全预防火灾"
    )
)

val bab224Stage2Part2Exercises = listOf(
    Exercise(
        id = "u224_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "火灾",
        targetPinyin = "huǒzāi",
        targetTranslation = "kebakaran",
        correctAnswer = "kebakaran",
        audioToSpeak = "火灾",
        pictureOptions = listOf(
            PictureOption("u224_s2_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u224_s2_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u224_s2_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u224_s2_p2_opt1_1", "kebakaran", "", R.drawable.art_weather_hot, true)
        )
    ),

    Exercise(
        id = "u224_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "淹",
        targetPinyin = "yān",
        targetTranslation = "merendam / kebanjiran",
        correctAnswer = "merendam / kebanjiran",
        audioToSpeak = "淹",
        pictureOptions = listOf(
            PictureOption("u224_s2_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u224_s2_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u224_s2_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u224_s2_p2_opt2_1", "merendam / kebanjiran", "", R.drawable.art_weather_rain, true)
        )
    ),

    Exercise(
        id = "u224_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "洪水",
        targetPinyin = "hóngshuǐ",
        targetTranslation = "banjir bandang",
        correctAnswer = "banjir bandang",
        audioToSpeak = "洪水",
        pictureOptions = listOf(
            PictureOption("u224_s2_p2_q3_pc1_opt1", "banjir bandang", "", R.drawable.art_weather_rain, true),
            PictureOption("u224_s2_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u224_s2_p2_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u224_s2_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u224_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u224_s2_p2_m3_1", "洪水", "hóngshuǐ", "banjir bandang"),
            MatchPairItem("u224_s2_p2_m3_2", "火灾", "huǒzāi", "kebakaran"),
            MatchPairItem("u224_s2_p2_m3_3", "淹", "yān", "merendam / kebanjiran")
        )
    ),

    Exercise(
        id = "u224_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kebakaran",
        sentenceWithBlank = "火灾 (________)",
        targetHanzi = "火灾",
        targetPinyin = "huǒzāi",
        correctAnswer = "huozai",
        keyboardKeys = listOf("h", "u", "o", "z", "a", "i", "e", "n", "g", "s", "t", "l"),
        audioToSpeak = "火灾"
    ),

    Exercise(
        id = "u224_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merendam / kebanjiran",
        sentenceWithBlank = "淹 (________)",
        targetHanzi = "淹",
        targetPinyin = "yān",
        correctAnswer = "yan",
        keyboardKeys = listOf("y", "a", "n", "e", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "淹"
    ),

    Exercise(
        id = "u224_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "昨晚 雨 太 大 低洼 路段 都 被 积水 淹 了",
        targetPinyin = "Zuówǎn yǔ tài dà dīwā lùduàn dōu bèi jīshuǐ yān le",
        targetTranslation = "Tadi malam hujan terlalu deras, jalan rendah terendam genangan air.",
        correctAnswer = "Tadi malam hujan terlalu deras, jalan rendah terendam genangan air.",
        audioToSpeak = "昨晚雨太大低洼路段都被积水淹了",
        options = listOf(
            "Tadi malam hujan terlalu deras, jalan rendah terendam genangan air.",
            "Saat terjadi kebakaran jangan sekali-kali naik lift untuk menyelamatkan diri.",
            "Tim penyelamat profesional tiba di lokasi kejadian pada kesempatan pertama.",
            "Seluruh negeri segera menggelar aksi tanggap darurat bencana."
        )
    ),

    Exercise(
        id = "u224_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "发生 火灾 时 千万 不要 乘坐 电梯 逃生",
        targetPinyin = "Fāshēng huǒzāi shí qiānwàn búyào chéngzuò diàntī táoshēng",
        targetTranslation = "Saat terjadi kebakaran jangan sekali-kali naik lift untuk menyelamatkan diri.",
        correctAnswer = "Saat terjadi kebakaran jangan sekali-kali naik lift untuk menyelamatkan diri.",
        illustrationRes = 0,
        audioToSpeak = "发生火灾时千万不要乘坐电梯逃生",
        options = listOf(
            "Saat terjadi kebakaran jangan sekali-kali naik lift untuk menyelamatkan diri.",
            "Pemerintah menampung semua warga terdampak bencana dengan baik.",
            "Terima kasih kepada tim penyelamat pemberani yang berjuang siang malam.",
            "Dengan bantuan semua orang pembangunan kembali kampung segera dimulai."
        )
    ),

    Exercise(
        id = "u224_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tadi malam hujan terlalu deras, jalan rendah terendam genangan air.",
        targetHanzi = "昨晚 雨 太 大 低洼 路段 都 被 积水 淹 了",
        targetPinyin = "Zuówǎn yǔ tài dà dīwā lùduàn dōu bèi jīshuǐ yān le",
        wordChips = listOf("低洼:dīwā", "都:dōu", "了:le", "太:tài", "积水:jīshuǐ", "淹:yān", "雨:yǔ", "被:bèi", "路段:lùduàn", "大:dà", "昨晚:Zuówǎn"),
        correctAnswer = "昨晚,雨,太,大,低洼,路段,都,被,积水,淹,了",
        illustrationRes = 0,
        audioToSpeak = "昨晚雨太大低洼路段都被积水淹了"
    ),

    Exercise(
        id = "u224_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat terjadi kebakaran jangan sekali-kali naik lift untuk menyelamatkan diri.",
        targetHanzi = "发生 火灾 时 千万 不要 乘坐 电梯 逃生",
        targetPinyin = "Fāshēng huǒzāi shí qiānwàn búyào chéngzuò diàntī táoshēng",
        wordChips = listOf("不要:búyào", "乘坐:chéngzuò", "时:shí", "发生:Fāshēng", "逃生:táoshēng", "千万:qiānwàn", "电梯:diàntī", "火灾:huǒzāi"),
        correctAnswer = "发生,火灾,时,千万,不要,乘坐,电梯,逃生",
        audioToSpeak = "发生火灾时千万不要乘坐电梯逃生"
    )
)
