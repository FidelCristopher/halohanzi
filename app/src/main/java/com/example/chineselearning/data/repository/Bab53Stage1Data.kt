package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab53Stage1Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (越 -> kian bertambah)
    Exercise(
        id = "u53_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "越",
        targetPinyin = "yuè",
        targetTranslation = "makin bertambah",
        correctAnswer = "makin bertambah",
        audioToSpeak = "越",
        pictureOptions = listOf(
            PictureOption("u53_s1_p1_opt1", "makin bertambah", "", R.drawable.ic_nature_flower_bloom, true),
            PictureOption("u53_s1_p1_opt2", "jam", "", R.drawable.ic_calendar_clock, false),
            PictureOption("u53_s1_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u53_s1_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Angin bertiup daun kian merah.)
    Exercise(
        id = "u53_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Angin berhembus lewat, dedaunan berubah kian memerah.",
        targetHanzi = "风 吹过 ， 树叶 变得 越来越 红 。",
        targetPinyin = "Fēng chuīguò , shùyè biànde yuèláiyuè hóng .",
        wordChips = listOf("风:Fēng", "吹过:chuīguò", "，:,", "树叶:shùyè", "变得:biànde", "越来越:yuèláiyuè", "红:hóng", "。:."),
        correctAnswer = "风,吹过,，,树叶,变得,越来越,红,。",
        audioToSpeak = "秋风吹过枫树林，满山的枫树叶子变得越来越红。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kian Bertambah & Lagipula)
    Exercise(
        id = "u53_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s1_p1_m1", "越", "yuè", "makin bertambah"),
            MatchPairItem("u53_s1_p1_m2", "而且", "érqiě", "bahkan / lagipula"),
            MatchPairItem("u53_s1_p1_m3", "实惠", "shíhuì", "harga terjangkau"),
            MatchPairItem("u53_s1_p1_m4", "营养", "yíngyǎng", "gizi nutrisi")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (makin bertambah -> yuè)
    Exercise(
        id = "u53_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "makin / kian bertambah",
        sentenceWithBlank = "越 (________)",
        targetHanzi = "越",
        targetPinyin = "yuè",
        correctAnswer = "yue",
        keyboardKeys = listOf("y", "u", "e", "a", "i", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "越"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u53_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rumah makan ini hemat harganya dan hidangannya bergizi.",
        targetHanzi = "这家 饭馆 价格 实惠 ， 而且 菜肴 营养 。",
        targetPinyin = "Zhèjiā fànguǎn jiàgé shíhuì , érqiě càiyáo yíngyǎng .",
        wordChips = listOf("这家:Zhèjiā", "饭馆:fànguǎn", "价格:jiàgé", "实惠:shíhuì", "，:,", "而且:érqiě", "菜肴:càiyáo", "营养:yíngyǎng", "。:."),
        correctAnswer = "这家,饭馆,价格,实惠,，,而且,菜肴,营养,。",
        illustrationRes = 0,
        audioToSpeak = "这家饭馆不仅价格实惠，而且饭菜的营养搭配也极其丰富。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u53_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 会 唱歌 ， 而且 跳舞 也 很 好 。",
        targetPinyin = "Tā huì chànggē , érqiě tiàowǔ yě hěn hǎo .",
        targetTranslation = "Dia bisa bernyanyi, serta menarinya pun sangat bagus.",
        correctAnswer = "Tā huì chànggē , érqiě tiàowǔ yě hěn hǎo .\n他 会 唱歌 ， 而且 跳舞 也 很 好 。",
        options = listOf(
            "Tā huì chànggē , érqiě tiàowǔ yě hěn hǎo .\n他 会 唱歌 ， 而且 跳舞 也 很 好 。",
            "Tā shàn fǔqín , jiānqiě yínsòng yì shèn jiā .\n她 善 抚琴 ， 兼且 吟诵 亦 甚 佳 。",
            "Yī néng zuòhuà , bìngqiě tíshī dào jí jué .\n伊 能 作画 ， 并且 题诗 倒 极 绝 。"
        ),
        audioToSpeak = "他会唱歌，而且跳舞也很好。"
    ),

    // 7. Soal 7: Pilihan Gambar (而且 -> bahkan lagipula)
    Exercise(
        id = "u53_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "而且",
        targetPinyin = "érqiě",
        targetTranslation = "bahkan",
        correctAnswer = "bahkan",
        audioToSpeak = "而且",
        pictureOptions = listOf(
            PictureOption("u53_s1_p1_opt7_1", "bahkan", "", R.drawable.art_fam_home, true),
            PictureOption("u53_s1_p1_opt7_2", "dingin", "", R.drawable.ic_weather_cold, false),
            PictureOption("u53_s1_p1_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u53_s1_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (bahkan -> érqiě)
    Exercise(
        id = "u53_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bahkan / lagipula serta",
        sentenceWithBlank = "而且 (________)",
        targetHanzi = "而且",
        targetPinyin = "érqiě",
        correctAnswer = "erqie",
        keyboardKeys = listOf("e", "r", "q", "i", "a", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "而且"
    ),

    // 9. Soal 9: Susun Kalimat (Mandarin kian dilatih kian lancar tuturnya.)
    Exercise(
        id = "u53_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bahasa Mandarin makin dilatih, tutur katanya makin lancar.",
        targetHanzi = "汉语 越 练 ， 表达 越 流利 。",
        targetPinyin = "Hànyǔ yuè liàn , biǎodá yuè liúlì .",
        wordChips = listOf("汉语:Hànyǔ", "越:yuè", "练:liàn", "，:,", "表达:biǎodá", "越:yuè", "流利:liúlì", "。:."),
        correctAnswer = "汉语,越,练,，,表达,越,流利,。",
        audioToSpeak = "汉语越练，表达越流利。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kian & Serta)
    Exercise(
        id = "u53_s1_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s1_p1_m10_1", "越", "yuè", "kian bertambah"),
            MatchPairItem("u53_s1_p1_m10_2", "而且", "érqiě", "lagipula serta"),
            MatchPairItem("u53_s1_p1_m3", "流利", "liúlì", "fasih lancar"),
            MatchPairItem("u53_s1_p1_m4", "唱歌", "chànggē", "bernyanyi")
        )
    )
)

val bab53Stage1Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (不但 -> tidak hanya)
    Exercise(
        id = "u53_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不但",
        targetPinyin = "búdàn",
        targetTranslation = "tidak hanya",
        correctAnswer = "tidak hanya",
        audioToSpeak = "不但",
        pictureOptions = listOf(
            PictureOption("u53_s1_p2_opt1", "tidak hanya", "", R.drawable.art_person_murid, true),
            PictureOption("u53_s1_p2_opt2", "jam", "", R.drawable.ic_clock_analog, false),
            PictureOption("u53_s1_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u53_s1_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Bukan hanya suka bantu nilainya juga unggul.)
    Exercise(
        id = "u53_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia tidak hanya gemar menolong, prestasinya pun unggul.",
        targetHanzi = "他 不但 热心 助人 ， 而且 成绩 优秀 。",
        targetPinyin = "Tā búdàn rèxīn zhùrén , érqiě chéngjì yōuxiù .",
        wordChips = listOf("他:Tā", "不但:búdàn", "热心:rèxīn", "助人:zhùrén", "，:,", "而且:érqiě", "成绩:chéngjì", "优秀:yōuxiù", "。:."),
        correctAnswer = "他,不但,热心,助人,，,而且,成绩,优秀,。",
        audioToSpeak = "小李不但热心班级集体公益活动，而且学业成绩名列前茅。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Bukan Hanya & Syarat Mutlak)
    Exercise(
        id = "u53_s1_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s1_p2_m1", "不但", "búdàn", "tidak hanya"),
            MatchPairItem("u53_s1_p2_m2", "只有", "zhǐyǒu", "hanya jika"),
            MatchPairItem("u53_s1_p2_m3_1", "练习", "liànxí", "berlatih"),
            MatchPairItem("u53_s1_p2_m4", "优秀", "yōuxiù", "unggul")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (tidak hanya -> búdàn)
    Exercise(
        id = "u53_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bukan hanya / tidak hanya",
        sentenceWithBlank = "不但 (________)",
        targetHanzi = "不但",
        targetPinyin = "búdàn",
        correctAnswer = "budan",
        keyboardKeys = listOf("b", "u", "d", "a", "n", "e", "i", "o", "g", "h", "j", "l"),
        audioToSpeak = "不但"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u53_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hanya tekun berlatih baru bisa kuasai lafal asli.",
        targetHanzi = "只有 坚持 练习 ， 才能 掌握 纯正 发音 。",
        targetPinyin = "Zhǐyǒu jiānchí liànxí , cáinéng zhǎngwò chúnzhèng fāyīn .",
        wordChips = listOf("只有:Zhǐyǒu", "坚持:jiānchí", "练习:liànxí", "，:,", "才能:cáinéng", "掌握:zhǎngwò", "纯正:chúnzhèng", "发音:fāyīn", "。:."),
        correctAnswer = "只有,坚持,练习,，,才能,掌握,纯正,发音,。",
        illustrationRes = 0,
        audioToSpeak = "只有通过日积月累的踏实练习，才能全面掌握地道的口语发音。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u53_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 不但 能 读 懂 ， 而且 会 写 。",
        targetPinyin = "Tā búdàn néng dú dǒng , érqiě huì xiě .",
        targetTranslation = "Dia tak hanya bisa baca paham, serta bisa tulis.",
        correctAnswer = "Tā búdàn néng dú dǒng , érqiě huì xiě .\n他 不但 能 读 懂 ， 而且 会 写 。",
        options = listOf(
            "Tā búdàn néng dú dǒng , érqiě huì xiě .\n他 不但 能 读 懂 ， 而且 会 写 。",
            "Tā búdàn huì tīngshuō huà , qiě néng bǐyì .\n她 不但 会 听说 话 ， 且 能 笔译 。",
            "Jūn búdàn tōng yīnlǜ yùn , yòu xiǎo qíyì .\n君 不但 通 音律 韵 ， 又 晓 棋艺 。"
        ),
        audioToSpeak = "他不但能读懂，而且会写。"
    ),

    // 7. Soal 7: Pilihan Gambar (只有 -> hanya jika)
    Exercise(
        id = "u53_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "只有",
        targetPinyin = "zhǐyǒu",
        targetTranslation = "hanya jika",
        correctAnswer = "hanya jika",
        audioToSpeak = "只有",
        pictureOptions = listOf(
            PictureOption("u53_s1_p2_opt7_1", "hanya jika", "", R.drawable.ic_trophy_celebration, true),
            PictureOption("u53_s1_p2_opt7_2", "buku", "", R.drawable.ic_story_book_open, false),
            PictureOption("u53_s1_p2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u53_s1_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (hanya jika -> zhǐyǒu)
    Exercise(
        id = "u53_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hanya jika (syarat)",
        sentenceWithBlank = "只有 (________)",
        targetHanzi = "只有",
        targetPinyin = "zhǐyǒu",
        correctAnswer = "zhiyou",
        keyboardKeys = listOf("z", "h", "i", "y", "o", "u", "a", "e", "b", "d", "g", "j"),
        audioToSpeak = "只有"
    ),

    // 9. Soal 9: Susun Kalimat (Hanya saling percaya tim baru raih kemenangan.)
    Exercise(
        id = "u53_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hanya saling percaya, tim baru bisa meraih kemenangan.",
        targetHanzi = "只有 相互 信任 ， 团队 才能 取得 胜利 。",
        targetPinyin = "Zhǐyǒu xiānghù xìnrèn , tuánduì cáinéng qǔdé shènglì .",
        wordChips = listOf("只有:Zhǐyǒu", "相互:xiānghù", "信任:xìnrèn", "，:,", "团队:tuánduì", "才能:cáinéng", "取得:qǔdé", "胜利:shènglì", "。:."),
        correctAnswer = "只有,相互,信任,，,团队,才能,取得,胜利,。",
        audioToSpeak = "只有相互信任，团队才能取得胜利。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Tidak Hanya & Hanya Jika)
    Exercise(
        id = "u53_s1_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s1_p2_m10_1", "不但", "búdàn", "bukan hanya"),
            MatchPairItem("u53_s1_p2_m10_2", "只有", "zhǐyǒu", "hanya jika"),
            MatchPairItem("u53_s1_p2_m3", "纯正", "chúnzhèng", "murni autentik"),
            MatchPairItem("u53_s1_p2_m4", "信任", "xìnrèn", "saling percaya")
        )
    )
)
