package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 65: Pengetahuan, Pengalaman & Kebijaksanaan - STAGE 3
// =========================================================================

val bab65Stage3Part1Exercises = listOf(
    Exercise(
        id = "u65_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "理解",
        targetPinyin = "lǐjiě",
        targetTranslation = "memahami",
        correctAnswer = "memahami",
        audioToSpeak = "理解",
        pictureOptions = listOf(
            PictureOption("u65_s3_p1_opt1_1", "memahami", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u65_s3_p1_opt1_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u65_s3_p1_opt1_3", "gelas", "", R.drawable.art_food_cup, false),
            PictureOption("u65_s3_p1_opt1_4", "mantel", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u65_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saling memahami adalah dasar penting sebuah persahabatan sejati.",
        targetHanzi = "互相 理解 是 保持 深厚 友谊 的 基础",
        targetPinyin = "Hùxiāng lǐjiě shì bǎochí shēnhòu yǒuyì de jīchǔ",
        wordChips = listOf("互相:Hùxiāng", "理解:lǐjiě", "是:shì", "保持:bǎochí", "深厚:shēnhòu", "友谊:yǒuyì", "的:de", "基础:jīchǔ"),
        correctAnswer = "互相,理解,是,保持,深厚,友谊,的,基础",
        audioToSpeak = "互相理解是保持深厚友谊的基础。"
    ),

    Exercise(
        id = "u65_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u65_s3_p1_m3_1", "理解", "lǐjiě", "memahami"),
            MatchPairItem("u65_s3_p1_m3_2", "难忘", "nánwàng", "tak terlupakan"),
            MatchPairItem("u65_s3_p1_m3_3", "友谊", "yǒuyì", "persahabatan"),
            MatchPairItem("u65_s3_p1_m3_4", "经历", "jīnglì", "pengalaman hidup")
        )
    ),

    Exercise(
        id = "u65_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memahami",
        sentenceWithBlank = "理解 (________)",
        targetHanzi = "理解",
        targetPinyin = "lǐjiě",
        correctAnswer = "lijie",
        keyboardKeys = listOf("l", "i", "j", "e", "a", "o", "u", "b", "d", "g", "h", "m"),
        audioToSpeak = "理解"
    ),

    Exercise(
        id = "u65_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perjalanan wisata kali ini memberi kami kenangan tak terlupakan.",
        targetHanzi = "这次 旅行 给 我们 留下 了 难忘 的 印象",
        targetPinyin = "Zhècì lǚxíng gěi wǒmen liúxià le nánwàng de yìnxiàng",
        wordChips = listOf("这次:Zhècì", "旅行:lǚxíng", "给:gěi", "我们:wǒmen", "留下:liúxià", "了:le", "难忘:nánwàng", "的:de", "印象:yìnxiàng"),
        correctAnswer = "这次,旅行,给,我们,留下,了,难忘,的,印象",
        illustrationRes = 0,
        audioToSpeak = "这次旅行给我们留下了难忘的印象。"
    ),

    Exercise(
        id = "u65_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 完全 理解 这段 文章 的 意思 了 吗 ？",
        targetPinyin = "Nǐ wánquán lǐjiě zhèduàn wénzhāng de yìsi le ma ?",
        targetTranslation = "Apakah kamu sepenuhnya memahami makna paragraf ini?",
        correctAnswer = "Nǐ wánquán lǐjiě zhèduàn wénzhāng de yìsi le ma ?\n你 完全 理解 这段 文章 的 意思 了 吗 ？",
        options = listOf(
            "Nǐ wánquán lǐjiě zhèduàn wénzhāng de yìsi le ma ?\n你 完全 理解 这段 文章 的 意思 了 吗 ？",
            "Nǐ tíqián yùdìng zhèjiā jiǔdiàn de fángjiān le ma ?\n你 提前 预订 这家 酒店 的 房间 了 吗 ？",
            "Nǐ gāngcái kàndào nàwèi yīshēng de tōngzhī le ma ?\n你 刚才 看到 那位 医生 的 通知 了 吗 ？"
        ),
        audioToSpeak = "你完全理解这段文章的意思了吗？"
    ),

    Exercise(
        id = "u65_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难忘",
        targetPinyin = "nánwàng",
        targetTranslation = "tak terlupakan",
        correctAnswer = "tak terlupakan",
        audioToSpeak = "难忘",
        pictureOptions = listOf(
            PictureOption("u65_s3_p1_opt7_1", "tak terlupakan", "", R.drawable.art_tour_travel, true),
            PictureOption("u65_s3_p1_opt7_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u65_s3_p1_opt7_3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u65_s3_p1_opt7_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u65_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tak terlupakan",
        sentenceWithBlank = "难忘 (________)",
        targetHanzi = "难忘",
        targetPinyin = "nánwàng",
        correctAnswer = "nanwang",
        keyboardKeys = listOf("n", "a", "w", "g", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "难忘"
    ),

    Exercise(
        id = "u65_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari kelulusan itu adalah momen paling tak terlupakan.",
        targetHanzi = "毕业 那天 是 我 一生 中 最 难忘 的 日子",
        targetPinyin = "Bìyè nàtiān shì wǒ yìshēng zhōng zuì nánwàng de rìzi",
        wordChips = listOf("毕业:Bìyè", "那天:nàtiān", "是:shì", "我:wǒ", "一生:yìshēng", "中:zhōng", "最:zuì", "难忘:nánwàng", "的:de", "日子:rìzi"),
        correctAnswer = "毕业,那天,是,我,一生,中,最,难忘,的,日子",
        audioToSpeak = "毕业那天是我一生中最难忘的日子。"
    ),

    Exercise(
        id = "u65_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u65_s3_p1_m10_1", "理解", "lǐjiě", "memahami"),
            MatchPairItem("u65_s3_p1_m10_2", "难忘", "nánwàng", "tak terlupakan"),
            MatchPairItem("u65_s3_p1_m10_3", "印象", "yìnxiàng", "kesan"),
            MatchPairItem("u65_s3_p1_m10_4", "意思", "yìsi", "makna / arti")
        )
    )
)

val bab65Stage3Part2Exercises = listOf(
    Exercise(
        id = "u65_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "判断",
        targetPinyin = "pànduàn",
        targetTranslation = "menilai / menentukan",
        correctAnswer = "menilai / menentukan",
        audioToSpeak = "判断",
        pictureOptions = listOf(
            PictureOption("u65_s3_p2_opt1_1", "menilai / menentukan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u65_s3_p2_opt1_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u65_s3_p2_opt1_3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u65_s3_p2_opt1_4", "rambut", "", R.drawable.art_body_hair, false)
        )
    ),

    Exercise(
        id = "u65_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Fakta membuktikan bahwa penilaian awal dia benar sekali.",
        targetHanzi = "事实 证明 他 当初 的 判断 完全 正确",
        targetPinyin = "Shìshí zhèngmíng tā dāngchū de pànduàn wánquán zhèngquè",
        wordChips = listOf("事实:Shìshí", "证明:zhèngmíng", "他:tā", "当初:dāngchū", "的:de", "判断:pànduàn", "完全:wánquán", "正确:zhèngquè"),
        correctAnswer = "事实,证明,他,当初,的,判断,完全,正确",
        audioToSpeak = "事实证明他当初的判断完全正确。"
    ),

    Exercise(
        id = "u65_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u65_s3_p2_m3_1", "判断", "pànduàn", "menilai / menentukan"),
            MatchPairItem("u65_s3_p2_m3_2", "深", "shēn", "dalam / mendalam"),
            MatchPairItem("u65_s3_p2_m3_3", "事实", "shìshí", "fakta"),
            MatchPairItem("u65_s3_p2_m3_4", "感情", "gǎnqíng", "perasaan / ikatan")
        )
    ),

    Exercise(
        id = "u65_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menilai / menentukan",
        sentenceWithBlank = "判断 (________)",
        targetHanzi = "判断",
        targetPinyin = "pànduàn",
        correctAnswer = "panduan",
        keyboardKeys = listOf("p", "a", "n", "d", "u", "e", "i", "o", "b", "g", "h", "j"),
        audioToSpeak = "判断"
    ),

    Exercise(
        id = "u65_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Karya sastra klasik ini meninggalkan kesan yang sangat mendalam.",
        targetHanzi = "这部 经典 作品 给 读者 留下 很 深 的 印象",
        targetPinyin = "Zhèbù jīngdiǎn zuòpǐn gěi dúzhě liúxià hěn shēn de yìnxiàng",
        wordChips = listOf("这部:Zhèbù", "经典:jīngdiǎn", "作品:zuòpǐn", "给:gěi", "读者:dúzhě", "留下:liúxià", "很:hěn", "深:shēn", "的:de", "印象:yìnxiàng"),
        correctAnswer = "这部,经典,作品,给,读者,留下,很,深,的,印象",
        illustrationRes = 0,
        audioToSpeak = "这部经典作品给读者留下很深的印象。"
    ),

    Exercise(
        id = "u65_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 湖 的 水 很 深 ， 千万 不要 在 这里 游泳 。",
        targetPinyin = "Zhège hú de shuǐ hěn shēn , qiānwàn búyào zài zhèlǐ yóuyǒng .",
        targetTranslation = "Air danau ini sangat dalam, jangan berenang di sini.",
        correctAnswer = "Zhège hú de shuǐ hěn shēn , qiānwàn búyào zài zhèlǐ yóuyǒng .\n这个 湖 的 水 很 深 ， 千万 不要 在 这里 游泳 。",
        options = listOf(
            "Zhège hú de shuǐ hěn shēn , qiānwàn búyào zài zhèlǐ yóuyǒng .\n这个 湖 的 水 很 深 ， 千万 不要 在 这里 游泳 。",
            "Zhèzuò shān de lù hěn cháng , dàjiā yìqǐ zài zhèlǐ xiūxi .\n这座 山 的 路 很 长 ， 大家 一起 在 这里 休息 。",
            "Nàjiā diàn de cài hěn xiāng , zánmen zhōumò zài nàlǐ jùcān .\n那家 店 的 菜 很 香 ， 咱们 周末 在 那里 聚餐 。"
        ),
        audioToSpeak = "这个湖的水很深，千万不要在这里游泳。"
    ),

    Exercise(
        id = "u65_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "深",
        targetPinyin = "shēn",
        targetTranslation = "dalam / mendalam",
        correctAnswer = "dalam / mendalam",
        audioToSpeak = "深",
        pictureOptions = listOf(
            PictureOption("u65_s3_p2_opt7_1", "dalam / mendalam", "", R.drawable.art_pos_down, true),
            PictureOption("u65_s3_p2_opt7_2", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u65_s3_p2_opt7_3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u65_s3_p2_opt7_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u65_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dalam / mendalam",
        sentenceWithBlank = "深 (________)",
        targetHanzi = "深",
        targetPinyin = "shēn",
        correctAnswer = "shen",
        keyboardKeys = listOf("s", "h", "e", "n", "a", "i", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "深"
    ),

    Exercise(
        id = "u65_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus menilai suatu persoalan berdasarkan fakta objektif.",
        targetHanzi = "我们 要 根据 事实 来 做出 准确 判断",
        targetPinyin = "Wǒmen yào gēnjù shìshí lái zuòchū zhǔnquè pànduàn",
        wordChips = listOf("我们:Wǒmen", "要:yào", "根据:gēnjù", "事实:shìshí", "来:lái", "做出:zuòchū", "准确:zhǔnquè", "判断:pànduàn"),
        correctAnswer = "我们,要,根据,事实,来,做出,准确,判断",
        audioToSpeak = "我们要根据事实来做出准确判断。"
    ),

    Exercise(
        id = "u65_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u65_s3_p2_m10_1", "理解", "lǐjiě", "memahami"),
            MatchPairItem("u65_s3_p2_m10_2", "难忘", "nánwàng", "tak terlupakan"),
            MatchPairItem("u65_s3_p2_m10_3", "判断", "pànduàn", "menilai / menentukan"),
            MatchPairItem("u65_s3_p2_m10_4", "深", "shēn", "dalam / mendalam")
        )
    )
)
