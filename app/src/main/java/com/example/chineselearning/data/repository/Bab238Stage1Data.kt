package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 238 - Stage 1: Keuangan, Aset & Kekayaan
 * Kosakata: 金融 (jīnróng), 财产 (cáichǎn), 财富 (cáifù)
 */

val bab238Stage1Part1Exercises = listOf(
    Exercise(
        id = "u238_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "金融",
        targetPinyin = "jīnróng",
        targetTranslation = "keuangan / finansial",
        correctAnswer = "keuangan / finansial",
        audioToSpeak = "金融",
        pictureOptions = listOf(
            PictureOption("u238_s1_p1_p1_1", "keuangan / finansial", "", R.drawable.art_yuan_currency, true),
            PictureOption("u238_s1_p1_p1_2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u238_s1_p1_p1_3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u238_s1_p1_p1_4", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u238_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "财产",
        targetPinyin = "cáichǎn",
        targetTranslation = "harta / properti",
        correctAnswer = "harta / properti",
        audioToSpeak = "财产",
        pictureOptions = listOf(
            PictureOption("u238_s1_p1_p2_1", "harta / properti", "", R.drawable.art_yuan_currency, true),
            PictureOption("u238_s1_p1_p2_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u238_s1_p1_p2_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u238_s1_p1_p2_4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u238_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "财富",
        targetPinyin = "cáifù",
        targetTranslation = "kekayaan",
        correctAnswer = "kekayaan",
        audioToSpeak = "财富",
        pictureOptions = listOf(
            PictureOption("u238_s1_p1_q3_pc1_opt1", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u238_s1_p1_q3_pc1_opt2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u238_s1_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u238_s1_p1_q3_pc1_opt4", "kekayaan", "", R.drawable.art_yuan_currency, true)
        )
    ),
    Exercise(
        id = "u238_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "财务",
        targetPinyin = "cáiwù",
        targetTranslation = "urusan keuangan",
        correctAnswer = "urusan keuangan",
        audioToSpeak = "财务",
        pictureOptions = listOf(
            PictureOption("u238_s1_p1_q3_pc2_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u238_s1_p1_q3_pc2_opt2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u238_s1_p1_q3_pc2_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u238_s1_p1_q3_pc2_opt4", "urusan keuangan", "", R.drawable.art_yuan_currency, true)
        )
    ),
    Exercise(
        id = "u238_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u238_s1_p1_q3_1", "金融", "jīnróng", "keuangan / finansial"),
            MatchPairItem("u238_s1_p1_q3_2", "财产", "cáichǎn", "harta / properti"),
            MatchPairItem("u238_s1_p1_q3_3", "财富", "cáifù", "kekayaan"),
            MatchPairItem("u238_s1_p1_q3_4", "财务", "cáiwù", "urusan keuangan")
        )
    ),
    Exercise(
        id = "u238_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keuangan / finansial",
        sentenceWithBlank = "金融 (________)",
        targetHanzi = "金融",
        targetPinyin = "jīnróng",
        correctAnswer = "jinrong",
        keyboardKeys = listOf("j", "i", "n", "r", "o", "g", "a", "e", "u", "b", "d", "h"),
        audioToSpeak = "金融"
    ),
    Exercise(
        id = "u238_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "harta / properti",
        sentenceWithBlank = "财产 (________)",
        targetHanzi = "财产",
        targetPinyin = "cáichǎn",
        correctAnswer = "caichan",
        keyboardKeys = listOf("c", "a", "i", "h", "n", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "财产"
    ),
    Exercise(
        id = "u238_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "姐姐 在 金融 中心 的 银行 工作",
        targetPinyin = "Jiějie zài jīnróng zhōngxīn de yínháng gōngzuò",
        targetTranslation = "Kakak perempuan bekerja di bank di pusat keuangan.",
        options = listOf(
            "Kakak perempuan bekerja di bank di pusat keuangan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kakak perempuan bekerja di bank di pusat keuangan.",
        audioToSpeak = "姐姐在金融中心的银行工作。"
    ),
    Exercise(
        id = "u238_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出门 旅游 时 要 保管好 个人 财产",
        targetPinyin = "Chūmén lǚyóu shí yào bǎoguǎnhǎo gèrén cáichǎn",
        targetTranslation = "Saat bepergian wisata, jagalah harta pribadi dengan baik.",
        options = listOf(
            "Saat bepergian wisata, jagalah harta pribadi dengan baik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat bepergian wisata, jagalah harta pribadi dengan baik.",
        audioToSpeak = "出门旅游时要保管好个人财产。"
    ),
    Exercise(
        id = "u238_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "姐姐 在 金融 中心 的 银行 工作",
        targetPinyin = "Jiějie zài jīnróng zhōngxīn de yínháng gōngzuò",
        targetTranslation = "Kakak perempuan bekerja di bank di pusat keuangan.",
        sentenceWithBlank = "Kakak perempuan bekerja di bank di pusat keuangan. (arti 金融 = ________)",
        options = listOf("kekayaan", "keuangan", "urusan keuangan", "harta"),
        correctAnswer = "keuangan",
        audioToSpeak = "姐姐在金融中心的银行工作。"
    ),
    Exercise(
        id = "u238_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakak perempuan bekerja di bank di pusat keuangan.",
        targetHanzi = "姐姐 在 金融 中心 的 银行 工作",
        targetPinyin = "Jiějie zài jīnróng zhōngxīn de yínháng gōngzuò",
        wordChips = listOf("在:zài", "中心:zhōngxīn", "的:de", "银行:yínháng", "工作:gōngzuò", "姐姐:Jiějie", "金融:jīnróng"),
        correctAnswer = "姐姐,在,金融,中心,的,银行,工作",
        illustrationRes = 0,
        audioToSpeak = "姐姐在金融中心的银行工作。"
    ),
    Exercise(
        id = "u238_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat bepergian wisata, jagalah harta pribadi dengan baik.",
        targetHanzi = "出门 旅游 时 要 保管好 个人 财产",
        targetPinyin = "Chūmén lǚyóu shí yào bǎoguǎnhǎo gèrén cáichǎn",
        wordChips = listOf("要:yào", "财产:cáichǎn", "时:shí", "个人:gèrén", "保管好:bǎoguǎnhǎo", "出门:Chūmén", "旅游:lǚyóu"),
        correctAnswer = "出门,旅游,时,要,保管好,个人,财产",
        audioToSpeak = "出门旅游时要保管好个人财产。"
    )
)

val bab238Stage1Part2Exercises = listOf(
    Exercise(
        id = "u238_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "财产",
        targetPinyin = "cáichǎn",
        targetTranslation = "harta / properti",
        correctAnswer = "harta / properti",
        audioToSpeak = "财产",
        pictureOptions = listOf(
            PictureOption("u238_s1_p2_p1_1", "harta / properti", "", R.drawable.art_yuan_currency, true),
            PictureOption("u238_s1_p2_p1_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u238_s1_p2_p1_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u238_s1_p2_p1_4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u238_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "财富",
        targetPinyin = "cáifù",
        targetTranslation = "kekayaan",
        correctAnswer = "kekayaan",
        audioToSpeak = "财富",
        pictureOptions = listOf(
            PictureOption("u238_s1_p2_p2_1", "kekayaan", "", R.drawable.art_yuan_currency, true),
            PictureOption("u238_s1_p2_p2_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u238_s1_p2_p2_3", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u238_s1_p2_p2_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u238_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "金融",
        targetPinyin = "jīnróng",
        targetTranslation = "keuangan / finansial",
        correctAnswer = "keuangan / finansial",
        audioToSpeak = "金融",
        pictureOptions = listOf(
            PictureOption("u238_s1_p2_q3_pc1_opt1", "keuangan / finansial", "", R.drawable.art_yuan_currency, true),
            PictureOption("u238_s1_p2_q3_pc1_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u238_s1_p2_q3_pc1_opt3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u238_s1_p2_q3_pc1_opt4", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u238_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "财务",
        targetPinyin = "cáiwù",
        targetTranslation = "urusan keuangan",
        correctAnswer = "urusan keuangan",
        audioToSpeak = "财务",
        pictureOptions = listOf(
            PictureOption("u238_s1_p2_q3_pc2_opt1", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u238_s1_p2_q3_pc2_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u238_s1_p2_q3_pc2_opt3", "urusan keuangan", "", R.drawable.art_yuan_currency, true),
            PictureOption("u238_s1_p2_q3_pc2_opt4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u238_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u238_s1_p2_q3_1", "财产", "cáichǎn", "harta / properti"),
            MatchPairItem("u238_s1_p2_q3_2", "财富", "cáifù", "kekayaan"),
            MatchPairItem("u238_s1_p2_q3_3", "金融", "jīnróng", "keuangan / finansial"),
            MatchPairItem("u238_s1_p2_q3_4", "财务", "cáiwù", "urusan keuangan")
        )
    ),
    Exercise(
        id = "u238_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "harta / properti",
        sentenceWithBlank = "财产 (________)",
        targetHanzi = "财产",
        targetPinyin = "cáichǎn",
        correctAnswer = "caichan",
        keyboardKeys = listOf("c", "a", "i", "h", "n", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "财产"
    ),
    Exercise(
        id = "u238_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kekayaan",
        sentenceWithBlank = "财富 (________)",
        targetHanzi = "财富",
        targetPinyin = "cáifù",
        correctAnswer = "caifu",
        keyboardKeys = listOf("c", "a", "i", "f", "u", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "财富"
    ),
    Exercise(
        id = "u238_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "健康 是 人生 最 宝贵 的 财富",
        targetPinyin = "Jiànkāng shì rénshēng zuì bǎoguì de cáifù",
        targetTranslation = "Kesehatan adalah kekayaan paling berharga dalam hidup.",
        options = listOf(
            "Kesehatan adalah kekayaan paling berharga dalam hidup.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kesehatan adalah kekayaan paling berharga dalam hidup.",
        audioToSpeak = "健康是人生最宝贵的财富。"
    ),
    Exercise(
        id = "u238_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 大学 学的 专业 是 国际 金融",
        targetPinyin = "Tā dàxué xuéde zhuānyè shì guójì jīnróng",
        targetTranslation = "Jurusan yang dia ambil saat kuliah adalah keuangan internasional.",
        options = listOf(
            "Jurusan yang dia ambil saat kuliah adalah keuangan internasional.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jurusan yang dia ambil saat kuliah adalah keuangan internasional.",
        audioToSpeak = "他大学学的专业是国际金融。"
    ),
    Exercise(
        id = "u238_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "健康 是 人生 最 宝贵 的 财富",
        targetPinyin = "Jiànkāng shì rénshēng zuì bǎoguì de cáifù",
        targetTranslation = "Kesehatan adalah kekayaan paling berharga dalam hidup.",
        sentenceWithBlank = "Kesehatan adalah kekayaan paling berharga dalam hidup. (arti 财产 = ________)",
        options = listOf("urusan keuangan", "harta", "keuangan", "kekayaan"),
        correctAnswer = "harta",
        audioToSpeak = "健康是人生最宝贵的财富。"
    ),
    Exercise(
        id = "u238_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kesehatan adalah kekayaan paling berharga dalam hidup.",
        targetHanzi = "健康 是 人生 最 宝贵 的 财富",
        targetPinyin = "Jiànkāng shì rénshēng zuì bǎoguì de cáifù",
        wordChips = listOf("人生:rénshēng", "是:shì", "的:de", "财富:cáifù", "最:zuì", "宝贵:bǎoguì", "健康:Jiànkāng"),
        correctAnswer = "健康,是,人生,最,宝贵,的,财富",
        illustrationRes = 0,
        audioToSpeak = "健康是人生最宝贵的财富。"
    ),
    Exercise(
        id = "u238_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Jurusan yang dia ambil saat kuliah adalah keuangan internasional.",
        targetHanzi = "他 大学 学的 专业 是 国际 金融",
        targetPinyin = "Tā dàxué xuéde zhuānyè shì guójì jīnróng",
        wordChips = listOf("大学:dàxué", "专业:zhuānyè", "学的:xuéde", "他:Tā", "金融:jīnróng", "是:shì", "国际:guójì"),
        correctAnswer = "他,大学,学的,专业,是,国际,金融",
        audioToSpeak = "他大学学的专业是国际金融。"
    )
)
