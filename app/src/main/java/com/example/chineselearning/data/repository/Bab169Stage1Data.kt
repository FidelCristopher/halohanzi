package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab169Stage1Part1Exercises = listOf(
    Exercise(
        id = "u169_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大众",
        targetPinyin = "dàzhòng",
        targetTranslation = "masyarakat umum / publik",
        correctAnswer = "masyarakat umum / publik",
        audioToSpeak = "大众",
        pictureOptions = listOf(
            PictureOption("u169_s1_p1_opt1_1", "masyarakat umum / publik", "", R.drawable.art_two_friends, true),
            PictureOption("u169_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u169_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u169_s1_p1_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u169_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "番茄",
        targetPinyin = "fānqié",
        targetTranslation = "tomat",
        correctAnswer = "tomat",
        audioToSpeak = "番茄",
        pictureOptions = listOf(
            PictureOption("u169_s1_p1_opt2_1", "tomat", "", R.drawable.art_food_restaurant, true),
            PictureOption("u169_s1_p1_opt2_2", "kantor", "", R.drawable.art_work_office, false),
            PictureOption("u169_s1_p1_opt2_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u169_s1_p1_opt2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u169_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u169_s1_p1_m3_1", "大众", "dàzhòng", "masyarakat umum / publik"),
            MatchPairItem("u169_s1_p1_m3_2", "番茄", "fānqié", "tomat"),
            MatchPairItem("u169_s1_p1_m3_3", "福", "fú", "berkah / keberuntungan"),
            MatchPairItem("u169_s1_p1_m3_4", "改革", "gǎigé", "reformasi / pembaruan")
        )
    ),

    Exercise(
        id = "u169_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masyarakat umum / publik",
        sentenceWithBlank = "大众 (________)",
        targetHanzi = "大众",
        targetPinyin = "dàzhòng",
        correctAnswer = "dazhong",
        keyboardKeys = listOf("d", "a", "z", "h", "o", "n", "g", "f", "q", "i", "e", "u"),
        audioToSpeak = "大众"
    ),

    Exercise(
        id = "u169_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tomat",
        sentenceWithBlank = "番茄 (________)",
        targetHanzi = "番茄",
        targetPinyin = "fānqié",
        correctAnswer = "fanqie",
        keyboardKeys = listOf("f", "a", "n", "q", "i", "e", "d", "z", "h", "o", "g", "u"),
        audioToSpeak = "番茄"
    ),

    Exercise(
        id = "u169_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 项 便民 服务 受到 了 社会 大众 的 普遍 欢迎 。",
        targetPinyin = "Zhè xiàng biànmín fúwù shòudào le shèhuì dàzhòng de pǔbiàn huānyíng .",
        targetTranslation = "Layanan publik yang praktis ini mendapat sambutan luas dari masyarakat umum.",
        correctAnswer = "Layanan publik yang praktis ini mendapat sambutan luas dari masyarakat umum.",
        audioToSpeak = "这项便民服务受到了社会大众的普遍欢迎。",
        options = listOf(
            "Layanan publik yang praktis ini mendapat sambutan luas dari masyarakat umum.",
            "Sup telur tomat hangat ini sangat disukai seluruh anggota keluarga.",
            "Pada malam Imlek, setiap rumah menempelkan huruf berkah di pintu.",
            "Reformasi sistem layanan administrasi membuat proses jauh lebih cepat."
        )
    ),

    Exercise(
        id = "u169_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "市场 上 的 新鲜 番茄 富含 维生素 ， 非常 营养 。",
        targetPinyin = "Shìchǎng shàng de xīnxiān fānqié fùhán wéishēngsù , fēicháng yíngyǎng .",
        targetTranslation = "Tomat segar di pasar kaya akan vitamin dan sangat bergizi.",
        correctAnswer = "Tomat segar di pasar kaya akan vitamin dan sangat bergizi.",
        illustrationRes = 0,
        audioToSpeak = "市场上的新鲜番茄富含维生素，非常营养。",
        options = listOf(
            "Tomat segar di pasar kaya akan vitamin dan sangat bergizi.",
            "Media massa berperan penting menyebarkan informasi kebijakan publik.",
            "Semoga keluarga Anda selalu dilimpahi berkah dan kesehatan.",
            "Kebijakan reformasi pendidikan telah diterapkan secara bertahap."
        )
    ),

    Exercise(
        id = "u169_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemerintah selalu memperhatikan kebutuhan dasar dan aspirasi masyarakat umum.",
        targetHanzi = "政府 始终 关注 社会 大众 的 基本 需求 。",
        targetPinyin = "Zhèngfǔ shǐzhōng guānzhù shèhuì dàzhòng de jīběn xūqiú .",
        wordChips = listOf("政府:Zhèngfǔ", "始终:shǐzhōng", "关注:guānzhù", "社会:shèhuì", "大众:dàzhòng", "的:de", "基本:jīběn", "需求:xūqiú", "。:."),
        correctAnswer = "政府,始终,关注,社会,大众,的,基本,需求,。",
        illustrationRes = 0,
        audioToSpeak = "政府始终关注社会大众的基本需求。"
    ),

    Exercise(
        id = "u169_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ibu memasak tumis telur tomat yang sangat lezat untuk makan siang.",
        targetHanzi = "妈妈 午餐 做 了 美味 的 番茄 炒蛋 。",
        targetPinyin = "Māma wǔcān zuò le měiwèi de fānqié chǎodàn .",
        wordChips = listOf("妈妈:Māma", "午餐:wǔcān", "做:zuò", "了:le", "美味:měiwèi", "的:de", "番茄:fānqié", "炒蛋:chǎodàn", "。:."),
        correctAnswer = "妈妈,午餐,做,了,美味,的,番茄,炒蛋,。",
        audioToSpeak = "妈妈午餐做了美味的番茄炒蛋。"
    ),

    Exercise(
        id = "u169_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Taman olahraga baru ini terbuka gratis bagi masyarakat umum sepanjang minggu.",
        targetHanzi = "这 座 体育 公园 免费 向 大众 开放 。",
        targetPinyin = "Zhè zuò tǐyù gōngyuán miǎnfèi xiàng dàzhòng kāifàng .",
        wordChips = listOf("这:Zhè", "座:zuò", "体育:tǐyù", "公园:gōngyuán", "免费:miǎnfèi", "向:xiàng", "大众:dàzhòng", "开放:kāifàng", "。:."),
        correctAnswer = "这,座,体育,公园,免费,向,大众,开放,。",
        audioToSpeak = "这座体育公园免费向大众开放。"
    )
)

val bab169Stage1Part2Exercises = listOf(
    Exercise(
        id = "u169_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "福",
        targetPinyin = "fú",
        targetTranslation = "berkah / keberuntungan",
        correctAnswer = "berkah / keberuntungan",
        audioToSpeak = "福",
        pictureOptions = listOf(
            PictureOption("u169_s1_p2_opt1_1", "berkah / keberuntungan", "", R.drawable.art_etq_gift, true),
            PictureOption("u169_s1_p2_opt1_2", "kereta api", "", R.drawable.art_trans_train, false),
            PictureOption("u169_s1_p2_opt1_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u169_s1_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u169_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "改革",
        targetPinyin = "gǎigé",
        targetTranslation = "reformasi / pembaruan",
        correctAnswer = "reformasi / pembaruan",
        audioToSpeak = "改革",
        pictureOptions = listOf(
            PictureOption("u169_s1_p2_opt2_1", "reformasi / pembaruan", "", R.drawable.art_gram_future, true),
            PictureOption("u169_s1_p2_opt2_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u169_s1_p2_opt2_3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u169_s1_p2_opt2_4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u169_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u169_s1_p2_m3_1", "福", "fú", "berkah / keberuntungan"),
            MatchPairItem("u169_s1_p2_m3_2", "改革", "gǎigé", "reformasi / pembaruan"),
            MatchPairItem("u169_s1_p2_m3_3", "大众", "dàzhòng", "masyarakat umum / publik"),
            MatchPairItem("u169_s1_p2_m3_4", "番茄", "fānqié", "tomat")
        )
    ),

    Exercise(
        id = "u169_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berkah / keberuntungan",
        sentenceWithBlank = "福 (________)",
        targetHanzi = "福",
        targetPinyin = "fú",
        correctAnswer = "fu",
        keyboardKeys = listOf("f", "u", "g", "a", "i", "e", "d", "z", "h", "o", "n", "q"),
        audioToSpeak = "福"
    ),

    Exercise(
        id = "u169_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "reformasi / pembaruan",
        sentenceWithBlank = "改革 (________)",
        targetHanzi = "改革",
        targetPinyin = "gǎigé",
        correctAnswer = "gaige",
        keyboardKeys = listOf("g", "a", "i", "e", "f", "u", "d", "z", "h", "o", "n", "q"),
        audioToSpeak = "改革"
    ),

    Exercise(
        id = "u169_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "春节 时 家家户户 都 会 在 门 上 贴 福 字 。",
        targetPinyin = "Chūnjié shí jiājiāhùhù dōu huì zài mén shàng tiē fú zì .",
        targetTranslation = "Saat Tahun Baru Imlek, setiap rumah akan menempelkan aksara berkah di pintu.",
        correctAnswer = "Saat Tahun Baru Imlek, setiap rumah akan menempelkan aksara berkah di pintu.",
        audioToSpeak = "春节时家家户户都会在门上贴福字。",
        options = listOf(
            "Saat Tahun Baru Imlek, setiap rumah akan menempelkan aksara berkah di pintu.",
            "Reformasi ekonomi membawa banyak peluang kerja baru bagi anak muda.",
            "Produk ini dirancang sesuai selera masyarakat umum.",
            "Petani memanen tomat merah segar sejak pagi hari."
        )
    ),

    Exercise(
        id = "u169_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "持续 推进 制度 改革 激发 了 社会 的 创新 活力 。",
        targetPinyin = "Chíxù tuījìn zhìdù gǎigé jīfā le shèhuì de chuàngxīn huólì .",
        targetTranslation = "Terus mendorong reformasi sistem telah membangkitkan semangat inovasi masyarakat.",
        correctAnswer = "Terus mendorong reformasi sistem telah membangkitkan semangat inovasi masyarakat.",
        illustrationRes = 0,
        audioToSpeak = "持续推进制度改革激发了社会的创新活力。",
        options = listOf(
            "Terus mendorong reformasi sistem telah membangkitkan semangat inovasi masyarakat.",
            "Memiliki keluarga yang sehat dan rukun adalah berkah terbesar.",
            "Kebijakan baru ini mendapat dukungan penuh dari masyarakat umum.",
            "Jus tomat segar baik diminum setelah berolahraga."
        )
    ),

    Exercise(
        id = "u169_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hidup dalam keluarga yang harmonis dan sehat adalah berkah yang besar.",
        targetHanzi = "家庭 和睦 、 身体 健康 就是 最大 的 福 。",
        targetPinyin = "Jiātíng hémù 、 shēntǐ jiànkāng jiùshì zuìdà de fú .",
        wordChips = listOf("家庭:Jiātíng", "和睦:hémù", "、:、", "身体:shēntǐ", "健康:jiànkāng", "就是:jiùshì", "最大:zuìdà", "的:de", "福:fú", "。:."),
        correctAnswer = "家庭,和睦,、,身体,健康,就是,最大,的,福,。",
        illustrationRes = 0,
        audioToSpeak = "家庭和睦、身体健康就是最大的福。"
    ),

    Exercise(
        id = "u169_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Reformasi layanan publik memudahkan warga mengurus dokumen secara daring.",
        targetHanzi = "政务 改革 让 群众 可以 在线 办理 各类 证件 。",
        targetPinyin = "Zhèngwù gǎigé ràng qúnzhòng kěyǐ zàixiàn bànlǐ gèlèi zhèngjiàn .",
        wordChips = listOf("政务:Zhèngwù", "改革:gǎigé", "让:ràng", "群众:qúnzhòng", "可以:kěyǐ", "在线:zàixiàn", "办理:bànlǐ", "各类:gèlèi", "证件:zhèngjiàn", "。:."),
        correctAnswer = "政务,改革,让,群众,可以,在线,办理,各类,证件,。",
        audioToSpeak = "政务改革让群众可以在线办理各类证件。"
    ),

    Exercise(
        id = "u169_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Reformasi dan keterbukaan telah membawa kemajuan pesat bagi kehidupan rakyat.",
        targetHanzi = "改革 开放 为 人们 的 生活 带来 了 巨大 进步 。",
        targetPinyin = "Gǎigé kāifàng wèi rénmen de shēnghuó dàilái le jùdà jìnbù .",
        wordChips = listOf("改革:Gǎigé", "开放:kāifàng", "为:wèi", "人们:rénmen", "的:de", "生活:shēnghuó", "带来:dàilái", "了:le", "巨大:jùdà", "进步:jìnbù", "。:."),
        correctAnswer = "改革,开放,为,人们,的,生活,带来,了,巨大,进步,。",
        audioToSpeak = "改革开放为人们的生活带来了巨大进步。"
    )
)
