package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 245 - Stage 4: Urusan, Jabatan & Membangun Citra
 * Kosakata: 事务 (shìwù), 职务 (zhíwù), 树立 (shùlì)
 */

val bab245Stage4Part1Exercises = listOf(
    Exercise(
        id = "u245_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他每天要处理很多日常行政事务",
        targetPinyin = "Tā měitiān yào chǔlǐ hěnduō rìcháng xíngzhèng shìwù",
        targetTranslation = "Dia setiap hari harus menangani banyak urusan administrasi harian.",
        dialogueSpeakerText = "无论担任什么职务都要认真负责",
        dialogueSpeakerPinyin = "Wúlùn dānrèn shénme zhíwù dōu yào rènzhēn fùzé",
        dialogueBlankIsFirst = true,
        wordChips = listOf("行政:xíngzhèng", "日常:rìcháng", "事务:shìwù", "他:Tā", "要:yào", "处理:chǔlǐ", "每天:měitiān", "很多:hěnduō"),
        correctAnswer = "他,每天,要,处理,很多,日常,行政,事务",
        audioToSpeak = "他每天要处理很多日常行政事务。"
    ),
    Exercise(
        id = "u245_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "无论担任什么职务都要认真负责",
        targetPinyin = "Wúlùn dānrèn shénme zhíwù dōu yào rènzhēn fùzé",
        targetTranslation = "Apa pun jabatan yang diemban, harus dikerjakan dengan sungguh-sungguh.",
        dialogueSpeakerText = "他每天要处理很多日常行政事务",
        dialogueSpeakerPinyin = "Tā měitiān yào chǔlǐ hěnduō rìcháng xíngzhèng shìwù",
        dialogueBlankIsFirst = false,
        wordChips = listOf("职务:zhíwù", "认真:rènzhēn", "都:dōu", "无论:Wúlùn", "担任:dānrèn", "负责:fùzé", "要:yào", "什么:shénme"),
        correctAnswer = "无论,担任,什么,职务,都,要,认真,负责",
        audioToSpeak = "无论担任什么职务都要认真负责。"
    ),
    Exercise(
        id = "u245_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他每天要处理很多日常行政事务",
        targetPinyin = "Tā měitiān yào chǔlǐ hěnduō rìcháng xíngzhèng shìwù",
        targetTranslation = "Dia setiap hari harus menangani banyak urusan administrasi harian.",
        sentenceWithBlank = "____ 每天 要 处理 很多 日常 行政 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "事务:shìwù", "行政:xíngzhèng", "日常:rìcháng"),
        correctAnswer = "他,事务",
        audioToSpeak = "他每天要处理很多日常行政事务。"
    ),
    Exercise(
        id = "u245_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "无论担任什么职务都要认真负责",
        targetPinyin = "Wúlùn dānrèn shénme zhíwù dōu yào rènzhēn fùzé",
        targetTranslation = "Apa pun jabatan yang diemban, harus dikerjakan dengan sungguh-sungguh.",
        sentenceWithBlank = "____ 担任 什么 职务 都 要 认真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("无论:Wúlùn", "负责:fùzé", "职务:zhíwù", "认真:rènzhēn"),
        correctAnswer = "无论,负责",
        audioToSpeak = "无论担任什么职务都要认真负责。"
    ),
    Exercise(
        id = "u245_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "事务",
        targetPinyin = "shìwù",
        targetTranslation = "urusan / administrasi",
        correctAnswer = "urusan / administrasi",
        audioToSpeak = "事务",
        pictureOptions = listOf(
            PictureOption("u245_s4_p1_p1_2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u245_s4_p1_p1_1", "urusan / administrasi", "", R.drawable.art_food_noodles, true),
            PictureOption("u245_s4_p1_p1_4", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u245_s4_p1_p1_3", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u245_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "职务",
        targetPinyin = "zhíwù",
        targetTranslation = "jabatan / tugas",
        correctAnswer = "jabatan / tugas",
        audioToSpeak = "职务",
        pictureOptions = listOf(
            PictureOption("u245_s4_p1_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u245_s4_p1_p2_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u245_s4_p1_p2_4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u245_s4_p1_p2_1", "jabatan / tugas", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u245_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "仓库",
        targetPinyin = "cāngkù",
        targetTranslation = "gudang",
        correctAnswer = "gudang",
        audioToSpeak = "仓库",
        pictureOptions = listOf(
            PictureOption("u245_s4_p1_q3_pc1_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u245_s4_p1_q3_pc1_opt2", "gudang", "", R.drawable.art_work_clipboard, true),
            PictureOption("u245_s4_p1_q3_pc1_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u245_s4_p1_q3_pc1_opt3", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u245_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "储存",
        targetPinyin = "chǔcún",
        targetTranslation = "menyimpan persediaan",
        correctAnswer = "menyimpan persediaan",
        audioToSpeak = "储存",
        pictureOptions = listOf(
            PictureOption("u245_s4_p1_q3_pc2_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u245_s4_p1_q3_pc2_opt2", "menyimpan persediaan", "", R.drawable.art_work_materials, true),
            PictureOption("u245_s4_p1_q3_pc2_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u245_s4_p1_q3_pc2_opt3", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u245_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u245_s4_p1_q3_1", "事务", "shìwù", "urusan / administrasi"),
            MatchPairItem("u245_s4_p1_q3_2", "职务", "zhíwù", "jabatan / tugas"),
            MatchPairItem("u245_s4_p1_q3_3", "仓库", "cāngkù", "gudang"),
            MatchPairItem("u245_s4_p1_q3_4", "储存", "chǔcún", "menyimpan persediaan")
        )
    ),
    Exercise(
        id = "u245_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "urusan / administrasi",
        sentenceWithBlank = "事务 (________)",
        targetHanzi = "事务",
        targetPinyin = "shìwù",
        correctAnswer = "shiwu",
        keyboardKeys = listOf("s", "h", "i", "w", "u", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "事务"
    ),
    Exercise(
        id = "u245_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jabatan / tugas",
        sentenceWithBlank = "职务 (________)",
        targetHanzi = "职务",
        targetPinyin = "zhíwù",
        correctAnswer = "zhiwu",
        keyboardKeys = listOf("z", "h", "i", "w", "u", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "职务"
    ),
    Exercise(
        id = "u245_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 每天 要 处理 很多 日常 行政 事务",
        targetPinyin = "Tā měitiān yào chǔlǐ hěnduō rìcháng xíngzhèng shìwù",
        targetTranslation = "Dia setiap hari harus menangani banyak urusan administrasi harian.",
        options = listOf(
            "Dia setiap hari harus menangani banyak urusan administrasi harian.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia setiap hari harus menangani banyak urusan administrasi harian.",
        audioToSpeak = "他每天要处理很多日常行政事务。"
    ),
    Exercise(
        id = "u245_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "无论 担任 什么 职务 都 要 认真 负责",
        targetPinyin = "Wúlùn dānrèn shénme zhíwù dōu yào rènzhēn fùzé",
        targetTranslation = "Apa pun jabatan yang diemban, harus dikerjakan dengan sungguh-sungguh.",
        options = listOf(
            "Apa pun jabatan yang diemban, harus dikerjakan dengan sungguh-sungguh.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Apa pun jabatan yang diemban, harus dikerjakan dengan sungguh-sungguh.",
        audioToSpeak = "无论担任什么职务都要认真负责。"
    ),
    Exercise(
        id = "u245_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他 每天 要 处理 很多 日常 行政 事务",
        targetPinyin = "Tā měitiān yào chǔlǐ hěnduō rìcháng xíngzhèng shìwù",
        targetTranslation = "Dia setiap hari harus menangani banyak urusan administrasi harian.",
        sentenceWithBlank = "Dia setiap hari harus menangani banyak ________ administrasi harian.",
        options = listOf("urusan", "menyimpan data", "gudang", "menyimpan persediaan"),
        correctAnswer = "urusan",
        audioToSpeak = "他每天要处理很多日常行政事务。"
    ),
    Exercise(
        id = "u245_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia setiap hari harus menangani banyak urusan administrasi harian.",
        targetHanzi = "他 每天 要 处理 很多 日常 行政 事务",
        targetPinyin = "Tā měitiān yào chǔlǐ hěnduō rìcháng xíngzhèng shìwù",
        wordChips = listOf("行政:xíngzhèng", "日常:rìcháng", "事务:shìwù", "他:Tā", "要:yào", "处理:chǔlǐ", "每天:měitiān", "很多:hěnduō"),
        correctAnswer = "他,每天,要,处理,很多,日常,行政,事务",
        illustrationRes = 0,
        audioToSpeak = "他每天要处理很多日常行政事务。"
    ),
    Exercise(
        id = "u245_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Apa pun jabatan yang diemban, harus dikerjakan dengan sungguh-sungguh.",
        targetHanzi = "无论 担任 什么 职务 都 要 认真 负责",
        targetPinyin = "Wúlùn dānrèn shénme zhíwù dōu yào rènzhēn fùzé",
        wordChips = listOf("职务:zhíwù", "认真:rènzhēn", "都:dōu", "无论:Wúlùn", "担任:dānrèn", "负责:fùzé", "要:yào", "什么:shénme"),
        correctAnswer = "无论,担任,什么,职务,都,要,认真,负责",
        audioToSpeak = "无论担任什么职务都要认真负责。"
    )
)

val bab245Stage4Part2Exercises = listOf(
    Exercise(
        id = "u245_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "职务",
        targetPinyin = "zhíwù",
        targetTranslation = "jabatan / tugas",
        correctAnswer = "jabatan / tugas",
        audioToSpeak = "职务",
        pictureOptions = listOf(
            PictureOption("u245_s4_p2_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u245_s4_p2_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u245_s4_p2_p1_4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u245_s4_p2_p1_1", "jabatan / tugas", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u245_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "树立",
        targetPinyin = "shùlì",
        targetTranslation = "membangun / menegakkan",
        correctAnswer = "membangun / menegakkan",
        audioToSpeak = "树立",
        pictureOptions = listOf(
            PictureOption("u245_s4_p2_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u245_s4_p2_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u245_s4_p2_p2_1", "membangun / menegakkan", "", R.drawable.art_city_construction, true),
            PictureOption("u245_s4_p2_p2_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u245_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "仓库",
        targetPinyin = "cāngkù",
        targetTranslation = "gudang",
        correctAnswer = "gudang",
        audioToSpeak = "仓库",
        pictureOptions = listOf(
            PictureOption("u245_s4_p2_q3_pc1_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u245_s4_p2_q3_pc1_opt4", "gudang", "", R.drawable.art_work_clipboard, true),
            PictureOption("u245_s4_p2_q3_pc1_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u245_s4_p2_q3_pc1_opt3", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u245_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "储存",
        targetPinyin = "chǔcún",
        targetTranslation = "menyimpan persediaan",
        correctAnswer = "menyimpan persediaan",
        audioToSpeak = "储存",
        pictureOptions = listOf(
            PictureOption("u245_s4_p2_q3_pc2_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u245_s4_p2_q3_pc2_opt2", "menyimpan persediaan", "", R.drawable.art_work_materials, true),
            PictureOption("u245_s4_p2_q3_pc2_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u245_s4_p2_q3_pc2_opt4", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u245_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u245_s4_p2_q3_1", "职务", "zhíwù", "jabatan / tugas"),
            MatchPairItem("u245_s4_p2_q3_2", "树立", "shùlì", "membangun / menegakkan"),
            MatchPairItem("u245_s4_p2_q3_3", "仓库", "cāngkù", "gudang"),
            MatchPairItem("u245_s4_p2_q3_4", "储存", "chǔcún", "menyimpan persediaan")
        )
    ),
    Exercise(
        id = "u245_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jabatan / tugas",
        sentenceWithBlank = "职务 (________)",
        targetHanzi = "职务",
        targetPinyin = "zhíwù",
        correctAnswer = "zhiwu",
        keyboardKeys = listOf("z", "h", "i", "w", "u", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "职务"
    ),
    Exercise(
        id = "u245_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membangun / menegakkan",
        sentenceWithBlank = "树立 (________)",
        targetHanzi = "树立",
        targetPinyin = "shùlì",
        correctAnswer = "shuli",
        keyboardKeys = listOf("s", "h", "u", "l", "i", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "树立"
    ),
    Exercise(
        id = "u245_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "父母 要 为 孩子 树立 良好的 榜样",
        targetPinyin = "Fùmǔ yào wèi háizi shùlì liánghǎode bǎngyàng",
        targetTranslation = "Orang tua harus memberikan teladan yang baik bagi anak-anak.",
        options = listOf(
            "Orang tua harus memberikan teladan yang baik bagi anak-anak.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Orang tua harus memberikan teladan yang baik bagi anak-anak.",
        audioToSpeak = "父母要为孩子树立良好的榜样。"
    ),
    Exercise(
        id = "u245_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "优质的 服务 帮 品牌 树立 了 好 口碑",
        targetPinyin = "Yōuzhìde fúwù bāng pǐnpái shùlì le hǎo kǒubēi",
        targetTranslation = "Layanan berkualitas membantu merek membangun reputasi baik.",
        options = listOf(
            "Layanan berkualitas membantu merek membangun reputasi baik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Layanan berkualitas membantu merek membangun reputasi baik.",
        audioToSpeak = "优质的服务帮品牌树立了好口碑。"
    ),
    Exercise(
        id = "u245_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "父母 要 为 孩子 树立 良好的 榜样",
        targetPinyin = "Fùmǔ yào wèi háizi shùlì liánghǎode bǎngyàng",
        targetTranslation = "Orang tua harus memberikan teladan yang baik bagi anak-anak.",
        sentenceWithBlank = "Arti dari 「职务」 adalah ________.",
        options = listOf("gudang", "jabatan", "menyimpan persediaan", "menyimpan data"),
        correctAnswer = "jabatan",
        audioToSpeak = "父母要为孩子树立良好的榜样。"
    ),
    Exercise(
        id = "u245_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Orang tua harus memberikan teladan yang baik bagi anak-anak.",
        targetHanzi = "父母 要 为 孩子 树立 良好的 榜样",
        targetPinyin = "Fùmǔ yào wèi háizi shùlì liánghǎode bǎngyàng",
        wordChips = listOf("良好的:liánghǎode", "要:yào", "榜样:bǎngyàng", "孩子:háizi", "树立:shùlì", "为:wèi", "父母:Fùmǔ"),
        correctAnswer = "父母,要,为,孩子,树立,良好的,榜样",
        illustrationRes = 0,
        audioToSpeak = "父母要为孩子树立良好的榜样。"
    ),
    Exercise(
        id = "u245_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Layanan berkualitas membantu merek membangun reputasi baik.",
        targetHanzi = "优质的 服务 帮 品牌 树立 了 好 口碑",
        targetPinyin = "Yōuzhìde fúwù bāng pǐnpái shùlì le hǎo kǒubēi",
        wordChips = listOf("帮:bāng", "好:hǎo", "品牌:pǐnpái", "树立:shùlì", "优质的:Yōuzhìde", "服务:fúwù", "了:le", "口碑:kǒubēi"),
        correctAnswer = "优质的,服务,帮,品牌,树立,了,好,口碑",
        audioToSpeak = "优质的服务帮品牌树立了好口碑。"
    )
)
