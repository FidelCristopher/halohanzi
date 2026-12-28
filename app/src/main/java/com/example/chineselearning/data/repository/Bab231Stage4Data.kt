package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 231 - Stage 4: Pengangkutan & Operasional
 * Kosakata: 运送 (yùnsòng), 运行 (yùnxíng), 流通 (liútōng)
 */

val bab231Stage4Part1Exercises = listOf(
    Exercise(
        id = "u231_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运送",
        targetPinyin = "yùnsòng",
        targetTranslation = "mengangkut",
        correctAnswer = "mengangkut",
        audioToSpeak = "运送",
        pictureOptions = listOf(
            PictureOption("u231_s4_p1_p1_1", "mengangkut", "", R.drawable.art_two_friends, true),
            PictureOption("u231_s4_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u231_s4_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u231_s4_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u231_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运行",
        targetPinyin = "yùnxíng",
        targetTranslation = "beroperasi",
        correctAnswer = "beroperasi",
        audioToSpeak = "运行",
        pictureOptions = listOf(
            PictureOption("u231_s4_p1_p2_1", "beroperasi", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u231_s4_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u231_s4_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u231_s4_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u231_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u231_s4_p1_q3_1", "运送", "yùnsòng", "mengangkut"),
            MatchPairItem("u231_s4_p1_q3_2", "运行", "yùnxíng", "beroperasi"),
            MatchPairItem("u231_s4_p1_q3_3", "港口", "gǎngkǒu", "pelabuhan"),
            MatchPairItem("u231_s4_p1_q3_4", "航空", "hángkōng", "penerbangan")
        )
    ),
    Exercise(
        id = "u231_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengangkut",
        sentenceWithBlank = "运送 (________)",
        targetHanzi = "运送",
        targetPinyin = "yùnsòng",
        correctAnswer = "yunsong",
        keyboardKeys = listOf("y", "u", "n", "s", "o", "g", "a", "e", "i", "b", "d", "h"),
        audioToSpeak = "运送"
    ),
    Exercise(
        id = "u231_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "beroperasi",
        sentenceWithBlank = "运行 (________)",
        targetHanzi = "运行",
        targetPinyin = "yùnxíng",
        correctAnswer = "yunxing",
        keyboardKeys = listOf("y", "u", "n", "x", "i", "g", "a", "e", "o", "b", "d", "h"),
        audioToSpeak = "运行"
    ),
    Exercise(
        id = "u231_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 批 水果 连夜 运送 到 市场",
        targetPinyin = "Zhè pī shuǐguǒ liányè yùnsòng dào shìchǎng",
        targetTranslation = "Buah-buahan ini diangkut semalaman ke pasar.",
        options = listOf(
            "Buah-buahan ini diangkut semalaman ke pasar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Buah-buahan ini diangkut semalaman ke pasar.",
        audioToSpeak = "这批水果连夜运送到市场。"
    ),
    Exercise(
        id = "u231_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "地铁 系统 今天 运行 非常 稳定",
        targetPinyin = "Dìtiě xìtǒng jīntiān yùnxíng fēicháng wěndìng",
        targetTranslation = "Sistem kereta bawah tanah hari ini beroperasi sangat stabil.",
        options = listOf(
            "Sistem kereta bawah tanah hari ini beroperasi sangat stabil.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sistem kereta bawah tanah hari ini beroperasi sangat stabil.",
        audioToSpeak = "地铁系统今天运行非常稳定。"
    ),
    Exercise(
        id = "u231_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 批 水果 连夜 运送 到 市场",
        targetPinyin = "Zhè pī shuǐguǒ liányè yùnsòng dào shìchǎng",
        targetTranslation = "Buah-buahan ini diangkut semalaman ke pasar.",
        sentenceWithBlank = "Buah-buahan ini diangkut semalaman ke pasar. (arti 运送 = ________)",
        options = listOf("mengangkut", "pelabuhan", "penerbangan", "truk barang"),
        correctAnswer = "mengangkut",
        audioToSpeak = "这批水果连夜运送到市场。"
    ),
    Exercise(
        id = "u231_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Buah-buahan ini diangkut semalaman ke pasar.",
        targetHanzi = "这 批 水果 连夜 运送 到 市场",
        targetPinyin = "Zhè pī shuǐguǒ liányè yùnsòng dào shìchǎng",
        wordChips = listOf("这:Zhè", "批:pī", "水果:shuǐguǒ", "连夜:liányè", "运送:yùnsòng", "到:dào", "市场:shìchǎng"),
        correctAnswer = "这,批,水果,连夜,运送,到,市场",
        illustrationRes = 0,
        audioToSpeak = "这批水果连夜运送到市场。"
    ),
    Exercise(
        id = "u231_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sistem kereta bawah tanah hari ini beroperasi sangat stabil.",
        targetHanzi = "地铁 系统 今天 运行 非常 稳定",
        targetPinyin = "Dìtiě xìtǒng jīntiān yùnxíng fēicháng wěndìng",
        wordChips = listOf("地铁:Dìtiě", "系统:xìtǒng", "今天:jīntiān", "运行:yùnxíng", "非常:fēicháng", "稳定:wěndìng"),
        correctAnswer = "地铁,系统,今天,运行,非常,稳定",
        audioToSpeak = "地铁系统今天运行非常稳定。"
    )
)

val bab231Stage4Part2Exercises = listOf(
    Exercise(
        id = "u231_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运行",
        targetPinyin = "yùnxíng",
        targetTranslation = "beroperasi",
        correctAnswer = "beroperasi",
        audioToSpeak = "运行",
        pictureOptions = listOf(
            PictureOption("u231_s4_p2_p1_1", "beroperasi", "", R.drawable.art_work_clipboard, true),
            PictureOption("u231_s4_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u231_s4_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u231_s4_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u231_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "流通",
        targetPinyin = "liútōng",
        targetTranslation = "beredar",
        correctAnswer = "beredar",
        audioToSpeak = "流通",
        pictureOptions = listOf(
            PictureOption("u231_s4_p2_p2_1", "beredar", "", R.drawable.art_edu_study, true),
            PictureOption("u231_s4_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u231_s4_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u231_s4_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u231_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u231_s4_p2_q3_1", "运行", "yùnxíng", "beroperasi"),
            MatchPairItem("u231_s4_p2_q3_2", "流通", "liútōng", "beredar"),
            MatchPairItem("u231_s4_p2_q3_3", "港口", "gǎngkǒu", "pelabuhan"),
            MatchPairItem("u231_s4_p2_q3_4", "航空", "hángkōng", "penerbangan")
        )
    ),
    Exercise(
        id = "u231_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "beroperasi",
        sentenceWithBlank = "运行 (________)",
        targetHanzi = "运行",
        targetPinyin = "yùnxíng",
        correctAnswer = "yunxing",
        keyboardKeys = listOf("y", "u", "n", "x", "i", "g", "a", "e", "o", "b", "d", "h"),
        audioToSpeak = "运行"
    ),
    Exercise(
        id = "u231_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "beredar",
        sentenceWithBlank = "流通 (________)",
        targetHanzi = "流通",
        targetPinyin = "liútōng",
        correctAnswer = "liutong",
        keyboardKeys = listOf("l", "i", "u", "t", "o", "n", "g", "a", "e", "b", "d", "h"),
        audioToSpeak = "流通"
    ),
    Exercise(
        id = "u231_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "商品 流通 加快 让 购物 更 方便",
        targetPinyin = "Shāngpǐn liútōng jiākuài ràng gòuwù gèng fāngbiàn",
        targetTranslation = "Peredaran barang yang makin cepat membuat belanja lebih mudah.",
        options = listOf(
            "Peredaran barang yang makin cepat membuat belanja lebih mudah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Peredaran barang yang makin cepat membuat belanja lebih mudah.",
        audioToSpeak = "商品流通加快让购物更方便。"
    ),
    Exercise(
        id = "u231_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "新 线路 从 下个月 开始 正式 运行",
        targetPinyin = "Xīn xiànlù cóng xiàgèyuè kāishǐ zhèngshì yùnxíng",
        targetTranslation = "Rute baru mulai resmi beroperasi bulan depan.",
        options = listOf(
            "Rute baru mulai resmi beroperasi bulan depan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Rute baru mulai resmi beroperasi bulan depan.",
        audioToSpeak = "新线路从下个月开始正式运行。"
    ),
    Exercise(
        id = "u231_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "商品 流通 加快 让 购物 更 方便",
        targetPinyin = "Shāngpǐn liútōng jiākuài ràng gòuwù gèng fāngbiàn",
        targetTranslation = "Peredaran barang yang makin cepat membuat belanja lebih mudah.",
        sentenceWithBlank = "Peredaran barang yang makin cepat membuat belanja lebih mudah. (arti 运行 = ________)",
        options = listOf("beroperasi", "pelabuhan", "penerbangan", "truk barang"),
        correctAnswer = "beroperasi",
        audioToSpeak = "商品流通加快让购物更方便。"
    ),
    Exercise(
        id = "u231_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Peredaran barang yang makin cepat membuat belanja lebih mudah.",
        targetHanzi = "商品 流通 加快 让 购物 更 方便",
        targetPinyin = "Shāngpǐn liútōng jiākuài ràng gòuwù gèng fāngbiàn",
        wordChips = listOf("商品:Shāngpǐn", "流通:liútōng", "加快:jiākuài", "让:ràng", "购物:gòuwù", "更:gèng", "方便:fāngbiàn"),
        correctAnswer = "商品,流通,加快,让,购物,更,方便",
        illustrationRes = 0,
        audioToSpeak = "商品流通加快让购物更方便。"
    ),
    Exercise(
        id = "u231_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Rute baru mulai resmi beroperasi bulan depan.",
        targetHanzi = "新 线路 从 下个月 开始 正式 运行",
        targetPinyin = "Xīn xiànlù cóng xiàgèyuè kāishǐ zhèngshì yùnxíng",
        wordChips = listOf("新:Xīn", "线路:xiànlù", "从:cóng", "下个月:xiàgèyuè", "开始:kāishǐ", "正式:zhèngshì", "运行:yùnxíng"),
        correctAnswer = "新,线路,从,下个月,开始,正式,运行",
        audioToSpeak = "新线路从下个月开始正式运行。"
    )
)
