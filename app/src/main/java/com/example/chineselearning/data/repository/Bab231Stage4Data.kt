package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 231 - Stage 4: Pengangkutan & Operasional
 * Kosakata: 运送 (yùnsòng), 运行 (yùnxíng), 流通 (liútōng)
 */

val bab231Stage4Part1Exercises = listOf(
    Exercise(
        id = "u231_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这批水果连夜运送到市场",
        targetPinyin = "Zhè pī shuǐguǒ liányè yùnsòng dào shìchǎng",
        targetTranslation = "Buah-buahan ini diangkut semalaman ke pasar.",
        dialogueSpeakerText = "地铁系统今天运行非常稳定",
        dialogueSpeakerPinyin = "Dìtiě xìtǒng jīntiān yùnxíng fēicháng wěndìng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("到:dào", "批:pī", "市场:shìchǎng", "运送:yùnsòng", "连夜:liányè", "这:Zhè", "水果:shuǐguǒ"),
        correctAnswer = "这,批,水果,连夜,运送,到,市场",
        audioToSpeak = "这批水果连夜运送到市场。"
    ),
    Exercise(
        id = "u231_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "地铁系统今天运行非常稳定",
        targetPinyin = "Dìtiě xìtǒng jīntiān yùnxíng fēicháng wěndìng",
        targetTranslation = "Sistem kereta bawah tanah hari ini beroperasi sangat stabil.",
        dialogueSpeakerText = "这批水果连夜运送到市场",
        dialogueSpeakerPinyin = "Zhè pī shuǐguǒ liányè yùnsòng dào shìchǎng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("运行:yùnxíng", "今天:jīntiān", "地铁:Dìtiě", "稳定:wěndìng", "非常:fēicháng", "系统:xìtǒng"),
        correctAnswer = "地铁,系统,今天,运行,非常,稳定",
        audioToSpeak = "地铁系统今天运行非常稳定。"
    ),
    Exercise(
        id = "u231_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这批水果连夜运送到市场",
        targetPinyin = "Zhè pī shuǐguǒ liányè yùnsòng dào shìchǎng",
        targetTranslation = "Buah-buahan ini diangkut semalaman ke pasar.",
        sentenceWithBlank = "____ 批 水果 连夜 运送 到 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "市场:shìchǎng", "到:dào", "批:pī"),
        correctAnswer = "这,市场",
        audioToSpeak = "这批水果连夜运送到市场。"
    ),
    Exercise(
        id = "u231_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "地铁系统今天运行非常稳定",
        targetPinyin = "Dìtiě xìtǒng jīntiān yùnxíng fēicháng wěndìng",
        targetTranslation = "Sistem kereta bawah tanah hari ini beroperasi sangat stabil.",
        sentenceWithBlank = "____ 系统 今天 运行 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("地铁:Dìtiě", "稳定:wěndìng", "运行:yùnxíng", "今天:jīntiān"),
        correctAnswer = "地铁,稳定",
        audioToSpeak = "地铁系统今天运行非常稳定。"
    ),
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
            PictureOption("u231_s4_p1_p1_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u231_s4_p1_p1_4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u231_s4_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u231_s4_p1_p1_1", "mengangkut", "", R.drawable.art_etq_gift, true)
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
            PictureOption("u231_s4_p1_p2_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u231_s4_p1_p2_1", "beroperasi", "", R.drawable.art_eval_check_correct, true),
            PictureOption("u231_s4_p1_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u231_s4_p1_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u231_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "港口",
        targetPinyin = "gǎngkǒu",
        targetTranslation = "pelabuhan",
        correctAnswer = "pelabuhan",
        audioToSpeak = "港口",
        pictureOptions = listOf(
            PictureOption("u231_s4_p1_q3_pc1_opt1", "pelabuhan", "", R.drawable.art_trans_train_station, true),
            PictureOption("u231_s4_p1_q3_pc1_opt3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u231_s4_p1_q3_pc1_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u231_s4_p1_q3_pc1_opt2", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u231_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "航空",
        targetPinyin = "hángkōng",
        targetTranslation = "penerbangan",
        correctAnswer = "penerbangan",
        audioToSpeak = "航空",
        pictureOptions = listOf(
            PictureOption("u231_s4_p1_q3_pc2_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u231_s4_p1_q3_pc2_opt4", "penerbangan", "", R.drawable.art_tour_airport, true),
            PictureOption("u231_s4_p1_q3_pc2_opt1", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u231_s4_p1_q3_pc2_opt3", "bunga", "", R.drawable.art_nature_flower, false)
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
        sentenceWithBlank = "Arti dari 「运送」 adalah ________.",
        options = listOf("penerbangan", "pelabuhan", "mengangkut", "truk barang"),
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
        wordChips = listOf("到:dào", "批:pī", "市场:shìchǎng", "运送:yùnsòng", "连夜:liányè", "这:Zhè", "水果:shuǐguǒ"),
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
        wordChips = listOf("运行:yùnxíng", "今天:jīntiān", "地铁:Dìtiě", "稳定:wěndìng", "非常:fēicháng", "系统:xìtǒng"),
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
            PictureOption("u231_s4_p2_p1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u231_s4_p2_p1_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u231_s4_p2_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u231_s4_p2_p1_1", "beroperasi", "", R.drawable.art_eval_check_correct, true)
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
            PictureOption("u231_s4_p2_p2_1", "beredar", "", R.drawable.art_food_water, true),
            PictureOption("u231_s4_p2_p2_2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u231_s4_p2_p2_4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u231_s4_p2_p2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u231_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "港口",
        targetPinyin = "gǎngkǒu",
        targetTranslation = "pelabuhan",
        correctAnswer = "pelabuhan",
        audioToSpeak = "港口",
        pictureOptions = listOf(
            PictureOption("u231_s4_p2_q3_pc1_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u231_s4_p2_q3_pc1_opt3", "pelabuhan", "", R.drawable.art_trans_train_station, true),
            PictureOption("u231_s4_p2_q3_pc1_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u231_s4_p2_q3_pc1_opt4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u231_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "航空",
        targetPinyin = "hángkōng",
        targetTranslation = "penerbangan",
        correctAnswer = "penerbangan",
        audioToSpeak = "航空",
        pictureOptions = listOf(
            PictureOption("u231_s4_p2_q3_pc2_opt1", "penerbangan", "", R.drawable.art_tour_airport, true),
            PictureOption("u231_s4_p2_q3_pc2_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u231_s4_p2_q3_pc2_opt4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u231_s4_p2_q3_pc2_opt3", "burung", "", R.drawable.art_nature_bird, false)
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
        sentenceWithBlank = "Arti dari 「运行」 adalah ________.",
        options = listOf("truk barang", "penerbangan", "pelabuhan", "beroperasi"),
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
        wordChips = listOf("方便:fāngbiàn", "加快:jiākuài", "更:gèng", "购物:gòuwù", "流通:liútōng", "让:ràng", "商品:Shāngpǐn"),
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
        wordChips = listOf("从:cóng", "开始:kāishǐ", "运行:yùnxíng", "线路:xiànlù", "新:Xīn", "下个月:xiàgèyuè", "正式:zhèngshì"),
        correctAnswer = "新,线路,从,下个月,开始,正式,运行",
        audioToSpeak = "新线路从下个月开始正式运行。"
    )
)
