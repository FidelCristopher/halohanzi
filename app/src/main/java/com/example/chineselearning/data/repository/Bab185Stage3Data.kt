package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab185Stage3Part1Exercises = listOf(
    Exercise(
        id = "u185_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "全面",
        targetPinyin = "quánmiàn",
        targetTranslation = "menyeluruh / komprehensif",
        correctAnswer = "menyeluruh / komprehensif",
        audioToSpeak = "全面",
        pictureOptions = listOf(
            PictureOption("u185_s3_p1_opt1_1", "menyeluruh / komprehensif", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u185_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u185_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u185_s3_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u185_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "全新",
        targetPinyin = "quánxīn",
        targetTranslation = "sama sekali baru",
        correctAnswer = "sama sekali baru",
        audioToSpeak = "全新",
        pictureOptions = listOf(
            PictureOption("u185_s3_p1_opt2_1", "sama sekali baru", "", R.drawable.art_gram_future, true),
            PictureOption("u185_s3_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u185_s3_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u185_s3_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u185_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u185_s3_p1_m3_1", "全面", "quánmiàn", "menyeluruh / komprehensif"),
            MatchPairItem("u185_s3_p1_m3_2", "全新", "quánxīn", "sama sekali baru"),
            MatchPairItem("u185_s3_p1_m3_3", "酸甜苦辣", "suāntiánkǔlà", "asam manis pahit getir"),
            MatchPairItem("u185_s3_p1_m3_4", "特色", "tèsè", "ciri khas")
        )
    ),

    Exercise(
        id = "u185_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyeluruh / komprehensif",
        sentenceWithBlank = "全面 (________)",
        targetHanzi = "全面",
        targetPinyin = "quánmiàn",
        correctAnswer = "quanmian",
        keyboardKeys = listOf("q", "u", "a", "n", "m", "i", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "全面"
    ),

    Exercise(
        id = "u185_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sama sekali baru",
        sentenceWithBlank = "全新 (________)",
        targetHanzi = "全新",
        targetPinyin = "quánxīn",
        correctAnswer = "quanxin",
        keyboardKeys = listOf("q", "u", "a", "n", "x", "i", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "全新"
    ),

    Exercise(
        id = "u185_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "做 决定 前 ， 我们 需要 全面 了解 真实 情况 。",
        targetPinyin = "Zuò juédìng qián , wǒmen xūyào quánmiàn liǎojiě zhēnshí qíngkuàng .",
        targetTranslation = "Sebelum mengambil keputusan, kita perlu memahami situasi sebenarnya secara menyeluruh.",
        correctAnswer = "Sebelum mengambil keputusan, kita perlu memahami situasi sebenarnya secara menyeluruh.",
        audioToSpeak = "做决定前，我们需要全面了解真实情况。",
        options = listOf(
            "Sebelum mengambil keputusan, kita perlu memahami situasi sebenarnya secara menyeluruh.",
            "Aplikasi versi terbaru hadir dengan tampilan yang sama sekali baru.",
            "Perjalanan hidup penuh dengan asam manis pahit getir.",
            "Setiap kota di Tiongkok memiliki kuliner berciri khas sendiri."
        )
    ),

    Exercise(
        id = "u185_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "新 的 一 年 是 一 个 全新 的 开始 。",
        targetPinyin = "Xīn de yì nián shì yí ge quánxīn de kāishǐ .",
        targetTranslation = "Tahun yang baru adalah sebuah awal yang sama sekali baru.",
        correctAnswer = "Tahun yang baru adalah sebuah awal yang sama sekali baru.",
        illustrationRes = 0,
        audioToSpeak = "新的一年是一个全新的开始。",
        options = listOf(
            "Tahun yang baru adalah sebuah awal yang sama sekali baru.",
            "Laporan ini menganalisis masalah secara menyeluruh.",
            "Ia sudah merasakan asam manis pahit getir dunia kerja.",
            "Pasar malam ini penuh dengan jajanan khas daerah."
        )
    ),

    Exercise(
        id = "u185_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Panduan ini memperkenalkan transportasi dan kuliner setempat secara menyeluruh.",
        targetHanzi = "这 份 指南 全面 介绍 了 当地 的 交通 和 美食 。",
        targetPinyin = "Zhè fèn zhǐnán quánmiàn jièshào le dāngdì de jiāotōng hé měishí .",
        wordChips = listOf("这:Zhè", "份:fèn", "指南:zhǐnán", "全面:quánmiàn", "介绍:jièshào", "了:le", "当地:dāngdì", "的:de", "交通:jiāotōng", "和:hé", "美食:měishí", "。:."),
        correctAnswer = "这,份,指南,全面,介绍,了,当地,的,交通,和,美食,。",
        illustrationRes = 0,
        audioToSpeak = "这份指南全面介绍了当地的交通和美食。"
    ),

    Exercise(
        id = "u185_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Museum setelah direnovasi menyambut pengunjung dengan wajah yang sama sekali baru.",
        targetHanzi = "博物馆 经过 改造 ， 以 全新 的 面貌 迎接 游客 。",
        targetPinyin = "Bówùguǎn jīngguò gǎizào , yǐ quánxīn de miànmào yíngjiē yóukè .",
        wordChips = listOf("博物馆:Bówùguǎn", "经过:jīngguò", "改造:gǎizào", "，:,", "以:yǐ", "全新:quánxīn", "的:de", "面貌:miànmào", "迎接:yíngjiē", "游客:yóukè", "。:."),
        correctAnswer = "博物馆,经过,改造,，,以,全新,的,面貌,迎接,游客,。",
        audioToSpeak = "博物馆经过改造，以全新的面貌迎接游客。"
    ),

    Exercise(
        id = "u185_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Desain kursus yang sama sekali baru ini sangat praktis.",
        targetHanzi = "这 款 全新 的 课程 设计 非常 实用 。",
        targetPinyin = "Zhè kuǎn quánxīn de kèchéng shèjì fēicháng shíyòng .",
        wordChips = listOf("这:Zhè", "款:kuǎn", "全新:quánxīn", "的:de", "课程:kèchéng", "设计:shèjì", "非常:fēicháng", "实用:shíyòng", "。:."),
        correctAnswer = "这,款,全新,的,课程,设计,非常,实用,。",
        audioToSpeak = "这款全新的课程设计非常实用。"
    )
)

val bab185Stage3Part2Exercises = listOf(
    Exercise(
        id = "u185_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "酸甜苦辣",
        targetPinyin = "suāntiánkǔlà",
        targetTranslation = "asam manis pahit getir",
        correctAnswer = "asam manis pahit getir",
        audioToSpeak = "酸甜苦辣",
        pictureOptions = listOf(
            PictureOption("u185_s3_p2_opt1_1", "asam manis pahit getir", "", R.drawable.art_food_restaurant, true),
            PictureOption("u185_s3_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u185_s3_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u185_s3_p2_opt1_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u185_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "特色",
        targetPinyin = "tèsè",
        targetTranslation = "ciri khas",
        correctAnswer = "ciri khas",
        audioToSpeak = "特色",
        pictureOptions = listOf(
            PictureOption("u185_s3_p2_opt2_1", "ciri khas", "", R.drawable.art_food_tea, true),
            PictureOption("u185_s3_p2_opt2_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u185_s3_p2_opt2_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u185_s3_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u185_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u185_s3_p2_m3_1", "全面", "quánmiàn", "menyeluruh / komprehensif"),
            MatchPairItem("u185_s3_p2_m3_2", "全新", "quánxīn", "sama sekali baru"),
            MatchPairItem("u185_s3_p2_m3_3", "酸甜苦辣", "suāntiánkǔlà", "asam manis pahit getir"),
            MatchPairItem("u185_s3_p2_m3_4", "特色", "tèsè", "ciri khas")
        )
    ),

    Exercise(
        id = "u185_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "asam manis pahit getir",
        sentenceWithBlank = "酸甜苦辣 (________)",
        targetHanzi = "酸甜苦辣",
        targetPinyin = "suāntiánkǔlà",
        correctAnswer = "suantiankula",
        keyboardKeys = listOf("s", "u", "a", "n", "t", "i", "k", "l", "e", "o", "g", "h"),
        audioToSpeak = "酸甜苦辣"
    ),

    Exercise(
        id = "u185_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ciri khas",
        sentenceWithBlank = "特色 (________)",
        targetHanzi = "特色",
        targetPinyin = "tèsè",
        correctAnswer = "tese",
        keyboardKeys = listOf("t", "e", "s", "a", "i", "o", "u", "n", "g", "h", "l", "m"),
        audioToSpeak = "特色"
    ),

    Exercise(
        id = "u185_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "人生 就像 一 场 旅行 ， 充满 了 酸甜苦辣 。",
        targetPinyin = "Rénshēng jiùxiàng yì chǎng lǚxíng , chōngmǎn le suāntiánkǔlà .",
        targetTranslation = "Hidup bagaikan sebuah perjalanan, penuh dengan asam manis pahit getir.",
        correctAnswer = "Hidup bagaikan sebuah perjalanan, penuh dengan asam manis pahit getir.",
        audioToSpeak = "人生就像一场旅行，充满了酸甜苦辣。",
        options = listOf(
            "Hidup bagaikan sebuah perjalanan, penuh dengan asam manis pahit getir.",
            "Restoran ini terkenal karena hidangan khas pegunungannya.",
            "Kita harus melihat persoalan secara komprehensif.",
            "Saya baru saja membeli sepeda yang sama sekali baru."
        )
    ),

    Exercise(
        id = "u185_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这条 老街 最 大 的 特色 就是 保留 了 传统 手艺 。",
        targetPinyin = "Zhètiáo lǎojiē zuì dà de tèsè jiùshì bǎoliú le chuántǒng shǒuyì .",
        targetTranslation = "Ciri khas terbesar jalan tua ini adalah mempertahankan kerajinan tradisional.",
        correctAnswer = "Ciri khas terbesar jalan tua ini adalah mempertahankan kerajinan tradisional.",
        illustrationRes = 0,
        audioToSpeak = "这条老街最大的特色就是保留了传统手艺。",
        options = listOf(
            "Ciri khas terbesar jalan tua ini adalah mempertahankan kerajinan tradisional.",
            "Merasakan asam manis pahit getir membuat kita lebih dewasa.",
            "Pemeriksaan kesehatan menyeluruh sangat bermanfaat.",
            "Tim kami memulai babak baru yang sama sekali baru."
        )
    ),

    Exercise(
        id = "u185_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hanya setelah melewati asam manis pahit getir, kita lebih tahu menghargai kebahagiaan.",
        targetHanzi = "只有 经历 过 酸甜苦辣 ， 才 更 懂得 珍惜 幸福 。",
        targetPinyin = "Zhǐyǒu jīnglì guo suāntiánkǔlà , cái gèng dǒngde zhēnxī xìngfú .",
        wordChips = listOf("只有:Zhǐyǒu", "经历:jīnglì", "过:guo", "酸甜苦辣:suāntiánkǔlà", "，:,", "才:cái", "更:gèng", "懂得:dǒngde", "珍惜:zhēnxī", "幸福:xìngfú", "。:."),
        correctAnswer = "只有,经历,过,酸甜苦辣,，,才,更,懂得,珍惜,幸福,。",
        illustrationRes = 0,
        audioToSpeak = "只有经历过酸甜苦辣，才更懂得珍惜幸福。"
    ),

    Exercise(
        id = "u185_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Permisi, di restoran kalian ada menu andalan berciri khas apa?",
        targetHanzi = "请问 你们 店 里 有 什么 特色 招牌菜 ？",
        targetPinyin = "Qǐngwèn nǐmen diàn lǐ yǒu shénme tèsè zhāopáicài ?",
        wordChips = listOf("请问:Qǐngwèn", "你们:nǐmen", "店:diàn", "里:lǐ", "有:yǒu", "什么:shénme", "特色:tèsè", "招牌菜:zhāopáicài", "？:?"),
        correctAnswer = "请问,你们,店,里,有,什么,特色,招牌菜,？",
        audioToSpeak = "请问你们店里有什么特色招牌菜？"
    ),

    Exercise(
        id = "u185_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap kota memiliki ciri khas budayanya sendiri yang unik.",
        targetHanzi = "每 座 城市 都 有 自己 独特 的 文化 特色 。",
        targetPinyin = "Měi zuò chéngshì dōu yǒu zìjǐ dútè de wénhuà tèsè .",
        wordChips = listOf("每:Měi", "座:zuò", "城市:chéngshì", "都:dōu", "有:yǒu", "自己:zìjǐ", "独特:dútè", "的:de", "文化:wénhuà", "特色:tèsè", "。:."),
        correctAnswer = "每,座,城市,都,有,自己,独特,的,文化,特色,。",
        audioToSpeak = "每座城市都有自己独特的文化特色。"
    )
)
