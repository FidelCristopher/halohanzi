package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 237 - Stage 4: Pengumuman, Hal Penting & Setelahnya
 * Kosakata: 启事 (qǐshì), 事项 (shìxiàng), 事后 (shìhòu)
 */

val bab237Stage4Part1Exercises = listOf(
    Exercise(
        id = "u237_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "启事",
        targetPinyin = "qǐshì",
        targetTranslation = "pengumuman / iklan singkat",
        correctAnswer = "pengumuman / iklan singkat",
        audioToSpeak = "启事",
        pictureOptions = listOf(
            PictureOption("u237_s4_p1_p1_1", "pengumuman / iklan singkat", "", R.drawable.art_digi_camera, true),
            PictureOption("u237_s4_p1_p1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u237_s4_p1_p1_3", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u237_s4_p1_p1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u237_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "事项",
        targetPinyin = "shìxiàng",
        targetTranslation = "hal / poin penting",
        correctAnswer = "hal / poin penting",
        audioToSpeak = "事项",
        pictureOptions = listOf(
            PictureOption("u237_s4_p1_p2_1", "hal / poin penting", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u237_s4_p1_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u237_s4_p1_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u237_s4_p1_p2_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u237_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u237_s4_p1_q3_1", "启事", "qǐshì", "pengumuman / iklan singkat"),
            MatchPairItem("u237_s4_p1_q3_2", "事项", "shìxiàng", "hal / poin penting"),
            MatchPairItem("u237_s4_p1_q3_3", "集团", "jítuán", "grup perusahaan / korporasi"),
            MatchPairItem("u237_s4_p1_q3_4", "合并", "hébìng", "menggabungkan / merger")
        )
    ),
    Exercise(
        id = "u237_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pengumuman / iklan singkat",
        sentenceWithBlank = "启事 (________)",
        targetHanzi = "启事",
        targetPinyin = "qǐshì",
        correctAnswer = "qishi",
        keyboardKeys = listOf("q", "i", "s", "h", "a", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "启事"
    ),
    Exercise(
        id = "u237_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hal / poin penting",
        sentenceWithBlank = "事项 (________)",
        targetHanzi = "事项",
        targetPinyin = "shìxiàng",
        correctAnswer = "shixiang",
        keyboardKeys = listOf("s", "h", "i", "x", "a", "n", "g", "e", "o", "u", "b", "d"),
        audioToSpeak = "事项"
    ),
    Exercise(
        id = "u237_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小区 门口 贴了 一张 寻物 启事",
        targetPinyin = "Xiǎoqū ménkǒu tiēle yìzhāng xúnwù qǐshì",
        targetTranslation = "Di gerbang kompleks ditempel selembar pengumuman barang hilang.",
        options = listOf(
            "Di gerbang kompleks ditempel selembar pengumuman barang hilang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di gerbang kompleks ditempel selembar pengumuman barang hilang.",
        audioToSpeak = "小区门口贴了一张寻物启事。"
    ),
    Exercise(
        id = "u237_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出发 前 请 仔细 阅读 注意 事项",
        targetPinyin = "Chūfā qián qǐng zǐxì yuèdú zhùyì shìxiàng",
        targetTranslation = "Sebelum berangkat, harap baca poin-poin penting dengan saksama.",
        options = listOf(
            "Sebelum berangkat, harap baca poin-poin penting dengan saksama.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum berangkat, harap baca poin-poin penting dengan saksama.",
        audioToSpeak = "出发前请仔细阅读注意事项。"
    ),
    Exercise(
        id = "u237_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "小区 门口 贴了 一张 寻物 启事",
        targetPinyin = "Xiǎoqū ménkǒu tiēle yìzhāng xúnwù qǐshì",
        targetTranslation = "Di gerbang kompleks ditempel selembar pengumuman barang hilang.",
        sentenceWithBlank = "Di gerbang kompleks ditempel selembar pengumuman barang hilang. (arti 启事 = ________)",
        options = listOf("pengumuman", "grup perusahaan", "menggabungkan", "mengelola"),
        correctAnswer = "pengumuman",
        audioToSpeak = "小区门口贴了一张寻物启事。"
    ),
    Exercise(
        id = "u237_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di gerbang kompleks ditempel selembar pengumuman barang hilang.",
        targetHanzi = "小区 门口 贴了 一张 寻物 启事",
        targetPinyin = "Xiǎoqū ménkǒu tiēle yìzhāng xúnwù qǐshì",
        wordChips = listOf("小区:Xiǎoqū", "门口:ménkǒu", "贴了:tiēle", "一张:yìzhāng", "寻物:xúnwù", "启事:qǐshì"),
        correctAnswer = "小区,门口,贴了,一张,寻物,启事",
        illustrationRes = 0,
        audioToSpeak = "小区门口贴了一张寻物启事。"
    ),
    Exercise(
        id = "u237_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sebelum berangkat, harap baca poin-poin penting dengan saksama.",
        targetHanzi = "出发 前 请 仔细 阅读 注意 事项",
        targetPinyin = "Chūfā qián qǐng zǐxì yuèdú zhùyì shìxiàng",
        wordChips = listOf("出发:Chūfā", "前:qián", "请:qǐng", "仔细:zǐxì", "阅读:yuèdú", "注意:zhùyì", "事项:shìxiàng"),
        correctAnswer = "出发,前,请,仔细,阅读,注意,事项",
        audioToSpeak = "出发前请仔细阅读注意事项。"
    )
)

val bab237Stage4Part2Exercises = listOf(
    Exercise(
        id = "u237_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "事项",
        targetPinyin = "shìxiàng",
        targetTranslation = "hal / poin penting",
        correctAnswer = "hal / poin penting",
        audioToSpeak = "事项",
        pictureOptions = listOf(
            PictureOption("u237_s4_p2_p1_1", "hal / poin penting", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u237_s4_p2_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u237_s4_p2_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u237_s4_p2_p1_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u237_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "事后",
        targetPinyin = "shìhòu",
        targetTranslation = "setelah kejadian",
        correctAnswer = "setelah kejadian",
        audioToSpeak = "事后",
        pictureOptions = listOf(
            PictureOption("u237_s4_p2_p2_1", "setelah kejadian", "", R.drawable.art_two_friends, true),
            PictureOption("u237_s4_p2_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u237_s4_p2_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u237_s4_p2_p2_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u237_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u237_s4_p2_q3_1", "事项", "shìxiàng", "hal / poin penting"),
            MatchPairItem("u237_s4_p2_q3_2", "事后", "shìhòu", "setelah kejadian"),
            MatchPairItem("u237_s4_p2_q3_3", "集团", "jítuán", "grup perusahaan / korporasi"),
            MatchPairItem("u237_s4_p2_q3_4", "合并", "hébìng", "menggabungkan / merger")
        )
    ),
    Exercise(
        id = "u237_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hal / poin penting",
        sentenceWithBlank = "事项 (________)",
        targetHanzi = "事项",
        targetPinyin = "shìxiàng",
        correctAnswer = "shixiang",
        keyboardKeys = listOf("s", "h", "i", "x", "a", "n", "g", "e", "o", "u", "b", "d"),
        audioToSpeak = "事项"
    ),
    Exercise(
        id = "u237_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "setelah kejadian",
        sentenceWithBlank = "事后 (________)",
        targetHanzi = "事后",
        targetPinyin = "shìhòu",
        correctAnswer = "shihou",
        keyboardKeys = listOf("s", "h", "i", "o", "u", "a", "e", "b", "d", "g", "j", "l"),
        audioToSpeak = "事后"
    ),
    Exercise(
        id = "u237_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "事后 他 才 发现 自己 忘带 钥匙 了",
        targetPinyin = "Shìhòu tā cái fāxiàn zìjǐ wàngdài yàoshi le",
        targetTranslation = "Setelah kejadian itu, dia baru sadar lupa membawa kunci.",
        options = listOf(
            "Setelah kejadian itu, dia baru sadar lupa membawa kunci.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah kejadian itu, dia baru sadar lupa membawa kunci.",
        audioToSpeak = "事后他才发现自己忘带钥匙了。"
    ),
    Exercise(
        id = "u237_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "合同 里 写清了 所有 合作 事项",
        targetPinyin = "Hétong lǐ xiěqīngle suǒyǒu hézuò shìxiàng",
        targetTranslation = "Di dalam kontrak tertulis jelas seluruh poin kerja sama.",
        options = listOf(
            "Di dalam kontrak tertulis jelas seluruh poin kerja sama.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di dalam kontrak tertulis jelas seluruh poin kerja sama.",
        audioToSpeak = "合同里写清了所有合作事项。"
    ),
    Exercise(
        id = "u237_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "事后 他 才 发现 自己 忘带 钥匙 了",
        targetPinyin = "Shìhòu tā cái fāxiàn zìjǐ wàngdài yàoshi le",
        targetTranslation = "Setelah kejadian itu, dia baru sadar lupa membawa kunci.",
        sentenceWithBlank = "Setelah kejadian itu, dia baru sadar lupa membawa kunci. (arti 事项 = ________)",
        options = listOf("hal", "grup perusahaan", "menggabungkan", "mengelola"),
        correctAnswer = "hal",
        audioToSpeak = "事后他才发现自己忘带钥匙了。"
    ),
    Exercise(
        id = "u237_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah kejadian itu, dia baru sadar lupa membawa kunci.",
        targetHanzi = "事后 他 才 发现 自己 忘带 钥匙 了",
        targetPinyin = "Shìhòu tā cái fāxiàn zìjǐ wàngdài yàoshi le",
        wordChips = listOf("事后:Shìhòu", "他:tā", "才:cái", "发现:fāxiàn", "自己:zìjǐ", "忘带:wàngdài", "钥匙:yàoshi", "了:le"),
        correctAnswer = "事后,他,才,发现,自己,忘带,钥匙,了",
        illustrationRes = 0,
        audioToSpeak = "事后他才发现自己忘带钥匙了。"
    ),
    Exercise(
        id = "u237_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di dalam kontrak tertulis jelas seluruh poin kerja sama.",
        targetHanzi = "合同 里 写清了 所有 合作 事项",
        targetPinyin = "Hétong lǐ xiěqīngle suǒyǒu hézuò shìxiàng",
        wordChips = listOf("合同:Hétong", "里:lǐ", "写清了:xiěqīngle", "所有:suǒyǒu", "合作:hézuò", "事项:shìxiàng"),
        correctAnswer = "合同,里,写清了,所有,合作,事项",
        audioToSpeak = "合同里写清了所有合作事项。"
    )
)
