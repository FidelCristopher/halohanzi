package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 237 - Stage 4: Pengumuman, Hal Penting & Setelahnya
 * Kosakata: 启事 (qǐshì), 事项 (shìxiàng), 事后 (shìhòu)
 */

val bab237Stage4Part1Exercises = listOf(
    Exercise(
        id = "u237_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "小区门口贴了一张寻物启事",
        targetPinyin = "Xiǎoqū ménkǒu tiēle yìzhāng xúnwù qǐshì",
        targetTranslation = "Di gerbang kompleks ditempel selembar pengumuman barang hilang.",
        dialogueSpeakerText = "出发前请仔细阅读注意事项",
        dialogueSpeakerPinyin = "Chūfā qián qǐng zǐxì yuèdú zhùyì shìxiàng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("小区:Xiǎoqū", "一张:yìzhāng", "贴了:tiēle", "启事:qǐshì", "门口:ménkǒu", "寻物:xúnwù"),
        correctAnswer = "小区,门口,贴了,一张,寻物,启事",
        audioToSpeak = "小区门口贴了一张寻物启事。"
    ),
    Exercise(
        id = "u237_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "出发前请仔细阅读注意事项",
        targetPinyin = "Chūfā qián qǐng zǐxì yuèdú zhùyì shìxiàng",
        targetTranslation = "Sebelum berangkat, harap baca poin-poin penting dengan saksama.",
        dialogueSpeakerText = "小区门口贴了一张寻物启事",
        dialogueSpeakerPinyin = "Xiǎoqū ménkǒu tiēle yìzhāng xúnwù qǐshì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("注意:zhùyì", "前:qián", "阅读:yuèdú", "出发:Chūfā", "请:qǐng", "仔细:zǐxì", "事项:shìxiàng"),
        correctAnswer = "出发,前,请,仔细,阅读,注意,事项",
        audioToSpeak = "出发前请仔细阅读注意事项。"
    ),
    Exercise(
        id = "u237_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "小区门口贴了一张寻物启事",
        targetPinyin = "Xiǎoqū ménkǒu tiēle yìzhāng xúnwù qǐshì",
        targetTranslation = "Di gerbang kompleks ditempel selembar pengumuman barang hilang.",
        sentenceWithBlank = "____ 门口 贴了 一张 寻物 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("小区:Xiǎoqū", "启事:qǐshì", "一张:yìzhāng", "贴了:tiēle"),
        correctAnswer = "小区,启事",
        audioToSpeak = "小区门口贴了一张寻物启事。"
    ),
    Exercise(
        id = "u237_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "出发前请仔细阅读注意事项",
        targetPinyin = "Chūfā qián qǐng zǐxì yuèdú zhùyì shìxiàng",
        targetTranslation = "Sebelum berangkat, harap baca poin-poin penting dengan saksama.",
        sentenceWithBlank = "____ 前 请 仔细 阅读 注意 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("出发:Chūfā", "事项:shìxiàng", "注意:zhùyì", "前:qián"),
        correctAnswer = "出发,事项",
        audioToSpeak = "出发前请仔细阅读注意事项。"
    ),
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
            PictureOption("u237_s4_p1_p1_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u237_s4_p1_p1_2", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u237_s4_p1_p1_1", "pengumuman / iklan singkat", "", R.drawable.art_digi_camera, true),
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
            PictureOption("u237_s4_p1_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u237_s4_p1_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u237_s4_p1_p2_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u237_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "集团",
        targetPinyin = "jítuán",
        targetTranslation = "grup perusahaan / korporasi",
        correctAnswer = "grup perusahaan / korporasi",
        audioToSpeak = "集团",
        pictureOptions = listOf(
            PictureOption("u237_s4_p1_q3_pc1_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u237_s4_p1_q3_pc1_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u237_s4_p1_q3_pc1_opt2", "grup perusahaan / korporasi", "", R.drawable.art_work_office, true),
            PictureOption("u237_s4_p1_q3_pc1_opt4", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u237_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "合并",
        targetPinyin = "hébìng",
        targetTranslation = "menggabungkan / merger",
        correctAnswer = "menggabungkan / merger",
        audioToSpeak = "合并",
        pictureOptions = listOf(
            PictureOption("u237_s4_p1_q3_pc2_opt3", "menggabungkan / merger", "", R.drawable.art_biz_merger, true),
            PictureOption("u237_s4_p1_q3_pc2_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u237_s4_p1_q3_pc2_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u237_s4_p1_q3_pc2_opt2", "angpao", "", R.drawable.art_cul_hongbao, false)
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
        sentenceWithBlank = "Di gerbang kompleks ditempel selembar ________ barang hilang.",
        options = listOf("mengelola", "pengumuman", "grup perusahaan", "menggabungkan"),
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
        wordChips = listOf("小区:Xiǎoqū", "一张:yìzhāng", "贴了:tiēle", "启事:qǐshì", "门口:ménkǒu", "寻物:xúnwù"),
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
        wordChips = listOf("注意:zhùyì", "前:qián", "阅读:yuèdú", "出发:Chūfā", "请:qǐng", "仔细:zǐxì", "事项:shìxiàng"),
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
            PictureOption("u237_s4_p2_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u237_s4_p2_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u237_s4_p2_p1_1", "hal / poin penting", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u237_s4_p2_p1_2", "bandara", "", R.drawable.art_tour_airport, false)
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
            PictureOption("u237_s4_p2_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u237_s4_p2_p2_1", "setelah kejadian", "", R.drawable.art_pos_back, true),
            PictureOption("u237_s4_p2_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u237_s4_p2_p2_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u237_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "集团",
        targetPinyin = "jítuán",
        targetTranslation = "grup perusahaan / korporasi",
        correctAnswer = "grup perusahaan / korporasi",
        audioToSpeak = "集团",
        pictureOptions = listOf(
            PictureOption("u237_s4_p2_q3_pc1_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u237_s4_p2_q3_pc1_opt3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u237_s4_p2_q3_pc1_opt2", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u237_s4_p2_q3_pc1_opt1", "grup perusahaan / korporasi", "", R.drawable.art_work_office, true)
        )
    ),
    Exercise(
        id = "u237_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "合并",
        targetPinyin = "hébìng",
        targetTranslation = "menggabungkan / merger",
        correctAnswer = "menggabungkan / merger",
        audioToSpeak = "合并",
        pictureOptions = listOf(
            PictureOption("u237_s4_p2_q3_pc2_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u237_s4_p2_q3_pc2_opt2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u237_s4_p2_q3_pc2_opt3", "menggabungkan / merger", "", R.drawable.art_biz_merger, true),
            PictureOption("u237_s4_p2_q3_pc2_opt1", "teh", "", R.drawable.art_food_tea, false)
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
        sentenceWithBlank = "Arti dari 「事项」 adalah ________.",
        options = listOf("mengelola", "menggabungkan", "grup perusahaan", "hal"),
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
        wordChips = listOf("自己:zìjǐ", "事后:Shìhòu", "钥匙:yàoshi", "忘带:wàngdài", "才:cái", "他:tā", "了:le", "发现:fāxiàn"),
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
        wordChips = listOf("写清了:xiěqīngle", "事项:shìxiàng", "合同:Hétong", "合作:hézuò", "所有:suǒyǒu", "里:lǐ"),
        correctAnswer = "合同,里,写清了,所有,合作,事项",
        audioToSpeak = "合同里写清了所有合作事项。"
    )
)
