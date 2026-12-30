package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 238 - Stage 3: Investasi, Saham & Main Saham
 * Kosakata: 投资 (tóuzī), 股票 (gǔpiào), 炒股 (chǎogǔ)
 */

val bab238Stage3Part1Exercises = listOf(
    Exercise(
        id = "u238_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "投资有风险做决定前要谨慎",
        targetPinyin = "Tóuzī yǒu fēngxiǎn zuò juédìng qián yào jǐnshèn",
        targetTranslation = "Investasi ada risikonya, harus berhati-hati sebelum mengambil keputusan.",
        dialogueSpeakerText = "这家科技公司的股票最近涨了",
        dialogueSpeakerPinyin = "Zhèjiā kējì gōngsī de gǔpiào zuìjìn zhǎngle",
        dialogueBlankIsFirst = true,
        wordChips = listOf("风险:fēngxiǎn", "做:zuò", "投资:Tóuzī", "前:qián", "有:yǒu", "谨慎:jǐnshèn", "决定:juédìng", "要:yào"),
        correctAnswer = "投资,有,风险,做,决定,前,要,谨慎",
        audioToSpeak = "投资有风险做决定前要谨慎。"
    ),
    Exercise(
        id = "u238_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这家科技公司的股票最近涨了",
        targetPinyin = "Zhèjiā kējì gōngsī de gǔpiào zuìjìn zhǎngle",
        targetTranslation = "Saham perusahaan teknologi ini belakangan ini naik.",
        dialogueSpeakerText = "投资有风险做决定前要谨慎",
        dialogueSpeakerPinyin = "Tóuzī yǒu fēngxiǎn zuò juédìng qián yào jǐnshèn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("股票:gǔpiào", "最近:zuìjìn", "的:de", "科技:kējì", "这家:Zhèjiā", "公司:gōngsī", "涨了:zhǎngle"),
        correctAnswer = "这家,科技,公司,的,股票,最近,涨了",
        audioToSpeak = "这家科技公司的股票最近涨了。"
    ),
    Exercise(
        id = "u238_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "投资有风险做决定前要谨慎",
        targetPinyin = "Tóuzī yǒu fēngxiǎn zuò juédìng qián yào jǐnshèn",
        targetTranslation = "Investasi ada risikonya, harus berhati-hati sebelum mengambil keputusan.",
        sentenceWithBlank = "____ 有 风险 做 决定 前 要 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("投资:Tóuzī", "谨慎:jǐnshèn", "风险:fēngxiǎn", "做:zuò"),
        correctAnswer = "投资,谨慎",
        audioToSpeak = "投资有风险做决定前要谨慎。"
    ),
    Exercise(
        id = "u238_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这家科技公司的股票最近涨了",
        targetPinyin = "Zhèjiā kējì gōngsī de gǔpiào zuìjìn zhǎngle",
        targetTranslation = "Saham perusahaan teknologi ini belakangan ini naik.",
        sentenceWithBlank = "____ 科技 公司 的 股票 最近 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这家:Zhèjiā", "涨了:zhǎngle", "股票:gǔpiào", "最近:zuìjìn"),
        correctAnswer = "这家,涨了",
        audioToSpeak = "这家科技公司的股票最近涨了。"
    ),
    Exercise(
        id = "u238_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "投资",
        targetPinyin = "tóuzī",
        targetTranslation = "investasi / berinvestasi",
        correctAnswer = "investasi / berinvestasi",
        audioToSpeak = "投资",
        pictureOptions = listOf(
            PictureOption("u238_s3_p1_p1_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u238_s3_p1_p1_1", "investasi / berinvestasi", "", R.drawable.art_yuan_currency, true),
            PictureOption("u238_s3_p1_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u238_s3_p1_p1_3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u238_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "股票",
        targetPinyin = "gǔpiào",
        targetTranslation = "saham",
        correctAnswer = "saham",
        audioToSpeak = "股票",
        pictureOptions = listOf(
            PictureOption("u238_s3_p1_p2_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u238_s3_p1_p2_1", "saham", "", R.drawable.art_tour_flight_ticket, true),
            PictureOption("u238_s3_p1_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u238_s3_p1_p2_2", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u238_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "金融",
        targetPinyin = "jīnróng",
        targetTranslation = "keuangan / finansial",
        correctAnswer = "keuangan / finansial",
        audioToSpeak = "金融",
        pictureOptions = listOf(
            PictureOption("u238_s3_p1_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u238_s3_p1_q3_pc1_opt2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u238_s3_p1_q3_pc1_opt3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u238_s3_p1_q3_pc1_opt1", "keuangan / finansial", "", R.drawable.art_yuan_currency, true)
        )
    ),
    Exercise(
        id = "u238_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "财产",
        targetPinyin = "cáichǎn",
        targetTranslation = "harta / properti",
        correctAnswer = "harta / properti",
        audioToSpeak = "财产",
        pictureOptions = listOf(
            PictureOption("u238_s3_p1_q3_pc2_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u238_s3_p1_q3_pc2_opt3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u238_s3_p1_q3_pc2_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u238_s3_p1_q3_pc2_opt4", "harta / properti", "", R.drawable.art_yuan_currency, true)
        )
    ),
    Exercise(
        id = "u238_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u238_s3_p1_q3_1", "投资", "tóuzī", "investasi / berinvestasi"),
            MatchPairItem("u238_s3_p1_q3_2", "股票", "gǔpiào", "saham"),
            MatchPairItem("u238_s3_p1_q3_3", "金融", "jīnróng", "keuangan / finansial"),
            MatchPairItem("u238_s3_p1_q3_4", "财产", "cáichǎn", "harta / properti")
        )
    ),
    Exercise(
        id = "u238_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "investasi / berinvestasi",
        sentenceWithBlank = "投资 (________)",
        targetHanzi = "投资",
        targetPinyin = "tóuzī",
        correctAnswer = "touzi",
        keyboardKeys = listOf("t", "o", "u", "z", "i", "a", "e", "b", "d", "g", "h", "j"),
        audioToSpeak = "投资"
    ),
    Exercise(
        id = "u238_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "saham",
        sentenceWithBlank = "股票 (________)",
        targetHanzi = "股票",
        targetPinyin = "gǔpiào",
        correctAnswer = "gupiao",
        keyboardKeys = listOf("g", "u", "p", "i", "a", "o", "e", "b", "d", "h", "j", "l"),
        audioToSpeak = "股票"
    ),
    Exercise(
        id = "u238_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "投资 有 风险 做 决定 前 要 谨慎",
        targetPinyin = "Tóuzī yǒu fēngxiǎn zuò juédìng qián yào jǐnshèn",
        targetTranslation = "Investasi ada risikonya, harus berhati-hati sebelum mengambil keputusan.",
        options = listOf(
            "Investasi ada risikonya, harus berhati-hati sebelum mengambil keputusan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Investasi ada risikonya, harus berhati-hati sebelum mengambil keputusan.",
        audioToSpeak = "投资有风险做决定前要谨慎。"
    ),
    Exercise(
        id = "u238_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 科技 公司 的 股票 最近 涨了",
        targetPinyin = "Zhèjiā kējì gōngsī de gǔpiào zuìjìn zhǎngle",
        targetTranslation = "Saham perusahaan teknologi ini belakangan ini naik.",
        options = listOf(
            "Saham perusahaan teknologi ini belakangan ini naik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saham perusahaan teknologi ini belakangan ini naik.",
        audioToSpeak = "这家科技公司的股票最近涨了。"
    ),
    Exercise(
        id = "u238_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "投资 有 风险 做 决定 前 要 谨慎",
        targetPinyin = "Tóuzī yǒu fēngxiǎn zuò juédìng qián yào jǐnshèn",
        targetTranslation = "Investasi ada risikonya, harus berhati-hati sebelum mengambil keputusan.",
        sentenceWithBlank = "________ ada risikonya, harus berhati-hati sebelum mengambil keputusan.",
        options = listOf("investasi", "harta", "keuangan", "kekayaan"),
        correctAnswer = "investasi",
        audioToSpeak = "投资有风险做决定前要谨慎。"
    ),
    Exercise(
        id = "u238_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Investasi ada risikonya, harus berhati-hati sebelum mengambil keputusan.",
        targetHanzi = "投资 有 风险 做 决定 前 要 谨慎",
        targetPinyin = "Tóuzī yǒu fēngxiǎn zuò juédìng qián yào jǐnshèn",
        wordChips = listOf("风险:fēngxiǎn", "做:zuò", "投资:Tóuzī", "前:qián", "有:yǒu", "谨慎:jǐnshèn", "决定:juédìng", "要:yào"),
        correctAnswer = "投资,有,风险,做,决定,前,要,谨慎",
        illustrationRes = 0,
        audioToSpeak = "投资有风险做决定前要谨慎。"
    ),
    Exercise(
        id = "u238_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saham perusahaan teknologi ini belakangan ini naik.",
        targetHanzi = "这家 科技 公司 的 股票 最近 涨了",
        targetPinyin = "Zhèjiā kējì gōngsī de gǔpiào zuìjìn zhǎngle",
        wordChips = listOf("股票:gǔpiào", "最近:zuìjìn", "的:de", "科技:kējì", "这家:Zhèjiā", "公司:gōngsī", "涨了:zhǎngle"),
        correctAnswer = "这家,科技,公司,的,股票,最近,涨了",
        audioToSpeak = "这家科技公司的股票最近涨了。"
    )
)

val bab238Stage3Part2Exercises = listOf(
    Exercise(
        id = "u238_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "股票",
        targetPinyin = "gǔpiào",
        targetTranslation = "saham",
        correctAnswer = "saham",
        audioToSpeak = "股票",
        pictureOptions = listOf(
            PictureOption("u238_s3_p2_p1_1", "saham", "", R.drawable.art_tour_flight_ticket, true),
            PictureOption("u238_s3_p2_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u238_s3_p2_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u238_s3_p2_p1_3", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u238_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "炒股",
        targetPinyin = "chǎogǔ",
        targetTranslation = "bermain saham",
        correctAnswer = "bermain saham",
        audioToSpeak = "炒股",
        pictureOptions = listOf(
            PictureOption("u238_s3_p2_p2_2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u238_s3_p2_p2_4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u238_s3_p2_p2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u238_s3_p2_p2_1", "bermain saham", "", R.drawable.art_sport_soccer, true)
        )
    ),
    Exercise(
        id = "u238_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "金融",
        targetPinyin = "jīnróng",
        targetTranslation = "keuangan / finansial",
        correctAnswer = "keuangan / finansial",
        audioToSpeak = "金融",
        pictureOptions = listOf(
            PictureOption("u238_s3_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u238_s3_p2_q3_pc1_opt2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u238_s3_p2_q3_pc1_opt4", "keuangan / finansial", "", R.drawable.art_yuan_currency, true),
            PictureOption("u238_s3_p2_q3_pc1_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u238_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "财产",
        targetPinyin = "cáichǎn",
        targetTranslation = "harta / properti",
        correctAnswer = "harta / properti",
        audioToSpeak = "财产",
        pictureOptions = listOf(
            PictureOption("u238_s3_p2_q3_pc2_opt1", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u238_s3_p2_q3_pc2_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u238_s3_p2_q3_pc2_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u238_s3_p2_q3_pc2_opt2", "harta / properti", "", R.drawable.art_yuan_currency, true)
        )
    ),
    Exercise(
        id = "u238_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u238_s3_p2_q3_1", "股票", "gǔpiào", "saham"),
            MatchPairItem("u238_s3_p2_q3_2", "炒股", "chǎogǔ", "bermain saham"),
            MatchPairItem("u238_s3_p2_q3_3", "金融", "jīnróng", "keuangan / finansial"),
            MatchPairItem("u238_s3_p2_q3_4", "财产", "cáichǎn", "harta / properti")
        )
    ),
    Exercise(
        id = "u238_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "saham",
        sentenceWithBlank = "股票 (________)",
        targetHanzi = "股票",
        targetPinyin = "gǔpiào",
        correctAnswer = "gupiao",
        keyboardKeys = listOf("g", "u", "p", "i", "a", "o", "e", "b", "d", "h", "j", "l"),
        audioToSpeak = "股票"
    ),
    Exercise(
        id = "u238_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bermain saham",
        sentenceWithBlank = "炒股 (________)",
        targetHanzi = "炒股",
        targetPinyin = "chǎogǔ",
        correctAnswer = "chaogu",
        keyboardKeys = listOf("c", "h", "a", "o", "g", "u", "e", "i", "b", "d", "j", "l"),
        audioToSpeak = "炒股"
    ),
    Exercise(
        id = "u238_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "叔叔 退休 后 偶尔 用 闲钱 炒股",
        targetPinyin = "Shūshu tuìxiū hòu ǒu'ěr yòng xiánqián chǎogǔ",
        targetTranslation = "Setelah pensiun, Paman sesekali bermain saham memakai uang dingin.",
        options = listOf(
            "Setelah pensiun, Paman sesekali bermain saham memakai uang dingin.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah pensiun, Paman sesekali bermain saham memakai uang dingin.",
        audioToSpeak = "叔叔退休后偶尔用闲钱炒股。"
    ),
    Exercise(
        id = "u238_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学习 新 技能 是 最 好的 自我 投资",
        targetPinyin = "Xuéxí xīn jìnéng shì zuì hǎode zìwǒ tóuzī",
        targetTranslation = "Mempelajari keterampilan baru adalah investasi diri terbaik.",
        options = listOf(
            "Mempelajari keterampilan baru adalah investasi diri terbaik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mempelajari keterampilan baru adalah investasi diri terbaik.",
        audioToSpeak = "学习新技能是最好的自我投资。"
    ),
    Exercise(
        id = "u238_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "叔叔 退休 后 偶尔 用 闲钱 炒股",
        targetPinyin = "Shūshu tuìxiū hòu ǒu'ěr yòng xiánqián chǎogǔ",
        targetTranslation = "Setelah pensiun, Paman sesekali bermain saham memakai uang dingin.",
        sentenceWithBlank = "Setelah pensiun, Paman sesekali bermain ________ memakai uang dingin.",
        options = listOf("keuangan", "saham", "kekayaan", "harta"),
        correctAnswer = "saham",
        audioToSpeak = "叔叔退休后偶尔用闲钱炒股。"
    ),
    Exercise(
        id = "u238_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah pensiun, Paman sesekali bermain saham memakai uang dingin.",
        targetHanzi = "叔叔 退休 后 偶尔 用 闲钱 炒股",
        targetPinyin = "Shūshu tuìxiū hòu ǒu'ěr yòng xiánqián chǎogǔ",
        wordChips = listOf("闲钱:xiánqián", "后:hòu", "用:yòng", "叔叔:Shūshu", "炒股:chǎogǔ", "偶尔:ǒu'ěr", "退休:tuìxiū"),
        correctAnswer = "叔叔,退休,后,偶尔,用,闲钱,炒股",
        illustrationRes = 0,
        audioToSpeak = "叔叔退休后偶尔用闲钱炒股。"
    ),
    Exercise(
        id = "u238_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Mempelajari keterampilan baru adalah investasi diri terbaik.",
        targetHanzi = "学习 新 技能 是 最 好的 自我 投资",
        targetPinyin = "Xuéxí xīn jìnéng shì zuì hǎode zìwǒ tóuzī",
        wordChips = listOf("是:shì", "好的:hǎode", "最:zuì", "学习:Xuéxí", "投资:tóuzī", "自我:zìwǒ", "新:xīn", "技能:jìnéng"),
        correctAnswer = "学习,新,技能,是,最,好的,自我,投资",
        audioToSpeak = "学习新技能是最好的自我投资。"
    )
)
