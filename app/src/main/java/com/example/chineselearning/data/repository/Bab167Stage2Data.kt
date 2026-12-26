package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab167Stage2Part1Exercises = listOf(
    Exercise(
        id = "u167_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "飞行员",
        targetPinyin = "fēixíngyuán",
        targetTranslation = "pilot",
        correctAnswer = "pilot",
        audioToSpeak = "飞行员",
        pictureOptions = listOf(
            PictureOption("u167_s2_p1_opt1_1", "pilot", "", R.drawable.art_tour_flight_ticket, true),
            PictureOption("u167_s2_p1_opt1_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u167_s2_p1_opt1_3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u167_s2_p1_opt1_4", "tetangga", "", R.drawable.art_rel_neighbor, false)
        )
    ),

    Exercise(
        id = "u167_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "驾驶",
        targetPinyin = "jiàshǐ",
        targetTranslation = "mengemudi",
        correctAnswer = "mengemudi",
        audioToSpeak = "驾驶",
        pictureOptions = listOf(
            PictureOption("u167_s2_p1_opt2_1", "mengemudi", "", R.drawable.art_trans_car, true),
            PictureOption("u167_s2_p1_opt2_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u167_s2_p1_opt2_3", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u167_s2_p1_opt2_4", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),

    Exercise(
        id = "u167_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u167_s2_p1_m3_1", "飞行员", "fēixíngyuán", "pilot"),
            MatchPairItem("u167_s2_p1_m3_2", "驾驶", "jiàshǐ", "mengemudi"),
            MatchPairItem("u167_s2_p1_m3_3", "进一步", "jìnyíbù", "lebih lanjut"),
            MatchPairItem("u167_s2_p1_m3_4", "列车", "lièchē", "kereta api")
        )
    ),

    Exercise(
        id = "u167_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pilot",
        sentenceWithBlank = "飞行员 (________)",
        targetHanzi = "飞行员",
        targetPinyin = "fēixíngyuán",
        correctAnswer = "feixingyuan",
        keyboardKeys = listOf("f", "e", "i", "x", "n", "g", "y", "u", "a", "j", "s", "h"),
        audioToSpeak = "飞行员"
    ),

    Exercise(
        id = "u167_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengemudi",
        sentenceWithBlank = "驾驶 (________)",
        targetHanzi = "驾驶",
        targetPinyin = "jiàshǐ",
        correctAnswer = "jiashi",
        keyboardKeys = listOf("j", "i", "a", "s", "h", "f", "e", "x", "n", "g", "l", "c"),
        audioToSpeak = "驾驶"
    ),

    Exercise(
        id = "u167_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 从小 的 梦想 就是 成为 一 名 优秀 的 飞行员 。",
        targetPinyin = "Tā cóngxiǎo de mèngxiǎng jiùshì chéngwéi yì míng yōuxiù de fēixíngyuán .",
        targetTranslation = "Impiannya sejak kecil adalah menjadi seorang pilot yang hebat.",
        correctAnswer = "Impiannya sejak kecil adalah menjadi seorang pilot yang hebat.",
        audioToSpeak = "他从小的梦想就是成为一名优秀的飞行员。",
        options = listOf(
            "Impiannya sejak kecil adalah menjadi seorang pilot yang hebat.",
            "Ia baru saja lulus ujian mengemudi mobil minggu lalu.",
            "Kereta cepat itu menghubungkan dua ibu kota provinsi.",
            "Penerbangan malam itu tiba lebih awal dari jadwal semula."
        )
    ),

    Exercise(
        id = "u167_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "疲劳 驾驶 是 非常 危险 的 行为 ， 必须 严禁 。",
        targetPinyin = "Píláo jiàshǐ shì fēicháng wēixiǎn de xíngwéi , bìxū yánjìn .",
        targetTranslation = "Mengemudi dalam keadaan lelah adalah perilaku yang sangat berbahaya dan harus dilarang keras.",
        correctAnswer = "Mengemudi dalam keadaan lelah adalah perilaku yang sangat berbahaya dan harus dilarang keras.",
        illustrationRes = 0,
        audioToSpeak = "疲劳驾驶是非常危险的行为，必须严禁。",
        options = listOf(
            "Mengemudi dalam keadaan lelah adalah perilaku yang sangat berbahaya dan harus dilarang keras.",
            "Pilot yang berpengalaman tetap tenang menghadapi cuaca buruk.",
            "Kami perlu membahas rencana perjalanan ini lebih lanjut besok.",
            "Kereta api malam itu berhenti di lima stasiun besar."
        )
    ),

    Exercise(
        id = "u167_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Seorang pilot harus menjalani pemeriksaan kesehatan yang ketat setiap tahun.",
        targetHanzi = "飞行员 每年 都 要 接受 严格 的 体检 。",
        targetPinyin = "Fēixíngyuán měinián dōu yào jiēshòu yángé de tǐjiǎn .",
        wordChips = listOf("飞行员:Fēixíngyuán", "每年:měinián", "都:dōu", "要:yào", "接受:jiēshòu", "严格:yángé", "的:de", "体检:tǐjiǎn", "。:."),
        correctAnswer = "飞行员,每年,都,要,接受,严格,的,体检,。",
        illustrationRes = 0,
        audioToSpeak = "飞行员每年都要接受严格的体检。"
    ),

    Exercise(
        id = "u167_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat mengemudi di hari hujan, harap kurangi kecepatan dan jaga jarak aman.",
        targetHanzi = "雨天 驾驶 请 减速 慢行 ， 保持 安全 距离 。",
        targetPinyin = "Yǔtiān jiàshǐ qǐng jiǎnsù mànxíng , bǎochí ānquán jùlí .",
        wordChips = listOf("雨天:Yǔtiān", "驾驶:jiàshǐ", "请:qǐng", "减速:jiǎnsù", "慢行:mànxíng", "，:,", "保持:bǎochí", "安全:ānquán", "距离:jùlí", "。:."),
        correctAnswer = "雨天,驾驶,请,减速,慢行,，,保持,安全,距离,。",
        audioToSpeak = "雨天驾驶请减速慢行，保持安全距离。"
    ),

    Exercise(
        id = "u167_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia memiliki pengalaman mengemudi selama sepuluh tahun dan tidak pernah melanggar aturan.",
        targetHanzi = "他 有 十年 的 驾驶 经验 ， 从未 违章 。",
        targetPinyin = "Tā yǒu shínián de jiàshǐ jīngyàn , cóngwèi wéizhāng .",
        wordChips = listOf("他:Tā", "有:yǒu", "十年:shínián", "的:de", "驾驶:jiàshǐ", "经验:jīngyàn", "，:,", "从未:cóngwèi", "违章:wéizhāng", "。:."),
        correctAnswer = "他,有,十年,的,驾驶,经验,，,从未,违章,。",
        audioToSpeak = "他有十年的驾驶经验，从未违章。"
    )
)

val bab167Stage2Part2Exercises = listOf(
    Exercise(
        id = "u167_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进一步",
        targetPinyin = "jìnyíbù",
        targetTranslation = "lebih lanjut",
        correctAnswer = "lebih lanjut",
        audioToSpeak = "进一步",
        pictureOptions = listOf(
            PictureOption("u167_s2_p2_opt1_1", "lebih lanjut", "", R.drawable.art_gram_future, true),
            PictureOption("u167_s2_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u167_s2_p2_opt1_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u167_s2_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u167_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "列车",
        targetPinyin = "lièchē",
        targetTranslation = "kereta api",
        correctAnswer = "kereta api",
        audioToSpeak = "列车",
        pictureOptions = listOf(
            PictureOption("u167_s2_p2_opt2_1", "kereta api", "", R.drawable.art_trans_train, true),
            PictureOption("u167_s2_p2_opt2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u167_s2_p2_opt2_3", "restoran", "", R.drawable.art_food_restaurant, false),
            PictureOption("u167_s2_p2_opt2_4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u167_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u167_s2_p2_m3_1", "进一步", "jìnyíbù", "lebih lanjut"),
            MatchPairItem("u167_s2_p2_m3_2", "列车", "lièchē", "kereta api"),
            MatchPairItem("u167_s2_p2_m3_3", "飞行员", "fēixíngyuán", "pilot"),
            MatchPairItem("u167_s2_p2_m3_4", "驾驶", "jiàshǐ", "mengemudi")
        )
    ),

    Exercise(
        id = "u167_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lebih lanjut",
        sentenceWithBlank = "进一步 (________)",
        targetHanzi = "进一步",
        targetPinyin = "jìnyíbù",
        correctAnswer = "jinyibu",
        keyboardKeys = listOf("j", "i", "n", "y", "b", "u", "l", "e", "c", "h", "s", "a"),
        audioToSpeak = "进一步"
    ),

    Exercise(
        id = "u167_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kereta api",
        sentenceWithBlank = "列车 (________)",
        targetHanzi = "列车",
        targetPinyin = "lièchē",
        correctAnswer = "lieche",
        keyboardKeys = listOf("l", "i", "e", "c", "h", "j", "n", "y", "b", "u", "s", "a"),
        audioToSpeak = "列车"
    ),

    Exercise(
        id = "u167_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 需要 进一步 完善 城市 的 交通 网络 。",
        targetPinyin = "Wǒmen xūyào jìnyíbù wánshàn chéngshì de jiāotōng wǎngluò .",
        targetTranslation = "Kita perlu menyempurnakan jaringan transportasi kota lebih lanjut.",
        correctAnswer = "Kita perlu menyempurnakan jaringan transportasi kota lebih lanjut.",
        audioToSpeak = "我们需要进一步完善城市的交通网络。",
        options = listOf(
            "Kita perlu menyempurnakan jaringan transportasi kota lebih lanjut.",
            "Kereta api cepat itu melaju dengan sangat tenang dan stabil.",
            "Pilot mengumumkan bahwa pesawat akan segera mendarat.",
            "Para pengemudi diminta mematuhi rambu lalu lintas baru."
        )
    ),

    Exercise(
        id = "u167_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "开往 上海 的 高速 列车 马上 就 要 发车 了 。",
        targetPinyin = "Kāiwǎng Shànghǎi de gāosù lièchē mǎshàng jiù yào fāchē le .",
        targetTranslation = "Kereta api cepat tujuan Shanghai akan segera berangkat.",
        correctAnswer = "Kereta api cepat tujuan Shanghai akan segera berangkat.",
        illustrationRes = 0,
        audioToSpeak = "开往上海的高速列车马上就要发车了。",
        options = listOf(
            "Kereta api cepat tujuan Shanghai akan segera berangkat.",
            "Tiket kereta api untuk libur akhir tahun sudah habis terjual.",
            "Kami ingin mengetahui informasi lebih lanjut tentang rute baru itu.",
            "Pengemudi bus menurunkan penumpang tepat di depan terminal."
        )
    ),

    Exercise(
        id = "u167_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kerja sama ini akan semakin meningkatkan efisiensi transportasi kedua daerah.",
        targetHanzi = "这 次 合作 将 进一步 提高 运输 效率 。",
        targetPinyin = "Zhè cì hézuò jiāng jìnyíbù tígāo yùnshū xiàolǜ .",
        wordChips = listOf("这:Zhè", "次:cì", "合作:hézuò", "将:jiāng", "进一步:jìnyíbù", "提高:tígāo", "运输:yùnshū", "效率:xiàolǜ", "。:."),
        correctAnswer = "这,次,合作,将,进一步,提高,运输,效率,。",
        illustrationRes = 0,
        audioToSpeak = "这次合作将进一步提高运输效率。"
    ),

    Exercise(
        id = "u167_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Para penumpang harap berdiri di belakang garis kuning sambil menunggu kereta masuk stasiun.",
        targetHanzi = "请 旅客 在 黄线 外 等待 列车 进站 。",
        targetPinyin = "Qǐng lǚkè zài huángxiàn wài děngdài lièchē jìnzhàn .",
        wordChips = listOf("请:Qǐng", "旅客:lǚkè", "在:zài", "黄线:huángxiàn", "外:wài", "等待:děngdài", "列车:lièchē", "进站:jìnzhàn", "。:."),
        correctAnswer = "请,旅客,在,黄线,外,等待,列车,进站,。",
        audioToSpeak = "请旅客在黄线外等待列车进站。"
    ),

    Exercise(
        id = "u167_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah diskusi lebih lanjut, tim akhirnya menyetujui rencana perjalanan tersebut.",
        targetHanzi = "经过 进一步 讨论 ， 大家 同意 了 这 个 方案 。",
        targetPinyin = "Jīngguò jìnyíbù tǎolùn , dàjiā tóngyì le zhè gè fāng'àn .",
        wordChips = listOf("经过:Jīngguò", "进一步:jìnyíbù", "讨论:tǎolùn", "，:,", "大家:dàjiā", "同意:tóngyì", "了:le", "这:zhè", "个:gè", "方案:fāng'àn", "。:."),
        correctAnswer = "经过,进一步,讨论,，,大家,同意,了,这,个,方案,。",
        audioToSpeak = "经过进一步讨论，大家同意了这个方案。"
    )
)
