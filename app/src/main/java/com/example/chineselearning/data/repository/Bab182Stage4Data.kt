package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab182Stage4Part1Exercises = listOf(
    Exercise(
        id = "u182_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "派",
        targetPinyin = "pài",
        targetTranslation = "mengutus / aliran",
        correctAnswer = "mengutus / aliran",
        audioToSpeak = "派",
        pictureOptions = listOf(
            PictureOption("u182_s4_p1_opt1_1", "mengutus / aliran", "", R.drawable.art_person_murid, true),
            PictureOption("u182_s4_p1_opt1_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u182_s4_p1_opt1_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u182_s4_p1_opt1_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u182_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同",
        targetPinyin = "tóng",
        targetTranslation = "sama / bersama",
        correctAnswer = "sama / bersama",
        audioToSpeak = "同",
        pictureOptions = listOf(
            PictureOption("u182_s4_p1_opt2_1", "sama / bersama", "", R.drawable.art_rel_couple, true),
            PictureOption("u182_s4_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u182_s4_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u182_s4_p1_opt2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u182_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u182_s4_p1_m3_1", "派", "pài", "mengutus / aliran"),
            MatchPairItem("u182_s4_p1_m3_2", "同", "tóng", "sama / bersama"),
            MatchPairItem("u182_s4_p1_m3_3", "无奈", "wúnài", "tak berdaya / pasrah"),
            MatchPairItem("u182_s4_p1_m3_4", "眼", "yǎn", "mata / sekilas")
        )
    ),

    Exercise(
        id = "u182_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengutus / aliran",
        sentenceWithBlank = "派 (________)",
        targetHanzi = "派",
        targetPinyin = "pài",
        correctAnswer = "pai",
        keyboardKeys = listOf("p", "a", "i", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "派"
    ),

    Exercise(
        id = "u182_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sama / bersama",
        sentenceWithBlank = "同 (________)",
        targetHanzi = "同",
        targetPinyin = "tóng",
        correctAnswer = "tong",
        keyboardKeys = listOf("t", "o", "n", "g", "a", "e", "i", "u", "h", "s", "l", "m"),
        audioToSpeak = "同"
    ),

    Exercise(
        id = "u182_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公司 决定 派 小张 去 参加 这 次 行业 交流会 。",
        targetPinyin = "Gōngsī juédìng pài Xiǎozhāng qù cānjiā zhè cì hángyè jiāoliúhuì .",
        targetTranslation = "Perusahaan memutuskan mengutus Xiao Zhang menghadiri forum industri ini.",
        correctAnswer = "Perusahaan memutuskan mengutus Xiao Zhang menghadiri forum industri ini.",
        audioToSpeak = "公司决定派小张去参加这次行业交流会。",
        options = listOf(
            "Perusahaan memutuskan mengutus Xiao Zhang menghadiri forum industri ini.",
            "Kami berdua tinggal di gedung apartemen yang sama.",
            "Karena hujan deras, kami terpaksa membatalkan piknik dengan pasrah.",
            "Coba lihat sekilas laporan ini sebelum dikirim."
        )
    ),

    Exercise(
        id = "u182_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "虽然 观点 不同 ， 但 我们 仍 是 好 朋友 。",
        targetPinyin = "Suīrán guāndiǎn bùtóng , dàn wǒmen réng shì hǎo péngyou .",
        targetTranslation = "Meskipun sudut pandang tidak sama, kami tetap teman baik.",
        correctAnswer = "Meskipun sudut pandang tidak sama, kami tetap teman baik.",
        illustrationRes = 0,
        audioToSpeak = "虽然观点不同，但我们仍是好朋友。",
        options = listOf(
            "Meskipun sudut pandang tidak sama, kami tetap teman baik.",
            "Sekolah mengutus tiga guru mengikuti pelatihan nasional.",
            "Ia tersenyum pasrah melihat jadwal kereta yang tertunda.",
            "Rumah itu langsung terlihat begitu keluar dari stasiun."
        )
    ),

    Exercise(
        id = "u182_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pengelola gedung sudah mengutus teknisi datang ke rumah untuk memeriksa.",
        targetHanzi = "物业 已经 派 维修 师傅 上门 检查 了 。",
        targetPinyin = "Wùyè yǐjīng pài wéixiū shīfu shàngmén jiǎnchá le .",
        wordChips = listOf("物业:Wùyè", "已经:yǐjīng", "派:pài", "维修:wéixiū", "师傅:shīfu", "上门:shàngmén", "检查:jiǎnchá", "了:le", "。:."),
        correctAnswer = "物业,已经,派,维修,师傅,上门,检查,了,。",
        illustrationRes = 0,
        audioToSpeak = "物业已经派维修师傅上门检查了。"
    ),

    Exercise(
        id = "u182_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia dan saya masuk perusahaan pada tahun yang sama.",
        targetHanzi = "他 和 我 是 同 一 年 进 公司 的 。",
        targetPinyin = "Tā hé wǒ shì tóng yì nián jìn gōngsī de .",
        wordChips = listOf("他:Tā", "和:hé", "我:wǒ", "是:shì", "同:tóng", "一:yì", "年:nián", "进:jìn", "公司:gōngsī", "的:de", "。:."),
        correctAnswer = "他,和,我,是,同,一,年,进,公司,的,。",
        audioToSpeak = "他和我是同一年进公司的。"
    ),

    Exercise(
        id = "u182_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami naik pesawat dengan jadwal penerbangan yang sama kembali ke Jakarta.",
        targetHanzi = "我们 乘 同 一 班 航班 飞 回 雅加达 。",
        targetPinyin = "Wǒmen chéng tóng yì bān hángbān fēi huí Yǎjiādá .",
        wordChips = listOf("我们:Wǒmen", "乘:chéng", "同:tóng", "一:yì", "班:bān", "航班:hángbān", "飞:fēi", "回:huí", "雅加达:Yǎjiādá", "。:."),
        correctAnswer = "我们,乘,同,一,班,航班,飞,回,雅加达,。",
        audioToSpeak = "我们乘同一班航班飞回雅加达。"
    )
)

val bab182Stage4Part2Exercises = listOf(
    Exercise(
        id = "u182_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "无奈",
        targetPinyin = "wúnài",
        targetTranslation = "tak berdaya / pasrah",
        correctAnswer = "tak berdaya / pasrah",
        audioToSpeak = "无奈",
        pictureOptions = listOf(
            PictureOption("u182_s4_p2_opt1_1", "tak berdaya / pasrah", "", R.drawable.art_body_face, true),
            PictureOption("u182_s4_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u182_s4_p2_opt1_3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u182_s4_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u182_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "眼",
        targetPinyin = "yǎn",
        targetTranslation = "mata / sekilas",
        correctAnswer = "mata / sekilas",
        audioToSpeak = "眼",
        pictureOptions = listOf(
            PictureOption("u182_s4_p2_opt2_1", "mata / sekilas", "", R.drawable.art_body_ear, true),
            PictureOption("u182_s4_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u182_s4_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u182_s4_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u182_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u182_s4_p2_m3_1", "派", "pài", "mengutus / aliran"),
            MatchPairItem("u182_s4_p2_m3_2", "同", "tóng", "sama / bersama"),
            MatchPairItem("u182_s4_p2_m3_3", "无奈", "wúnài", "tak berdaya / pasrah"),
            MatchPairItem("u182_s4_p2_m3_4", "眼", "yǎn", "mata / sekilas")
        )
    ),

    Exercise(
        id = "u182_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tak berdaya / pasrah",
        sentenceWithBlank = "无奈 (________)",
        targetHanzi = "无奈",
        targetPinyin = "wúnài",
        correctAnswer = "wunai",
        keyboardKeys = listOf("w", "u", "n", "a", "i", "e", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "无奈"
    ),

    Exercise(
        id = "u182_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mata / sekilas",
        sentenceWithBlank = "眼 (________)",
        targetHanzi = "眼",
        targetPinyin = "yǎn",
        correctAnswer = "yan",
        keyboardKeys = listOf("y", "a", "n", "e", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "眼"
    ),

    Exercise(
        id = "u182_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "车票 卖 完 了 ， 他 只好 无奈 地 改 坐 明天 的 车 。",
        targetPinyin = "Chēpiào mài wán le , tā zhǐhǎo wúnài de gǎi zuò míngtiān de chē .",
        targetTranslation = "Tiket kereta habis terjual, ia terpaksa pasrah mengganti naik kereta besok.",
        correctAnswer = "Tiket kereta habis terjual, ia terpaksa pasrah mengganti naik kereta besok.",
        audioToSpeak = "车票卖完了，他只好无奈地改坐明天的车。",
        options = listOf(
            "Tiket kereta habis terjual, ia terpaksa pasrah mengganti naik kereta besok.",
            "Ia melirik jam tangan sekilas lalu bergegas berangkat.",
            "Kantor pusat mengutus tim ahli membantu proyek ini.",
            "Kedua kota ini memiliki iklim tropis yang sama."
        )
    ),

    Exercise(
        id = "u182_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "麻烦 你 帮 我 看 一 眼 这 份 表格 对不对 。",
        targetPinyin = "Máfan nǐ bāng wǒ kàn yì yǎn zhè fèn biǎogé duìbuduì .",
        targetTranslation = "Boleh minta tolong lihat sekilas apakah formulir ini sudah benar?",
        correctAnswer = "Boleh minta tolong lihat sekilas apakah formulir ini sudah benar?",
        illustrationRes = 0,
        audioToSpeak = "麻烦你帮我看一眼这份表格对不对。",
        options = listOf(
            "Boleh minta tolong lihat sekilas apakah formulir ini sudah benar?",
            "Menghadapi kemacetan parah, para pengemudi hanya bisa pasrah.",
            "Mereka mengutus perwakilan untuk berdiskusi.",
            "Kami berasal dari kampung halaman yang sama."
        )
    ),

    Exercise(
        id = "u182_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menghadapi hujan deras yang mendadak, semua orang merasa tak berdaya.",
        targetHanzi = "面对 突如其来 的 大雨 ， 大家 都 感到 很 无奈 。",
        targetPinyin = "Miànduì tūrúqílái de dàyǔ , dàjiā dōu gǎndào hěn wúnài .",
        wordChips = listOf("面对:Miànduì", "突如其来:tūrúqílái", "的:de", "大雨:dàyǔ", "，:,", "大家:dàjiā", "都:dōu", "感到:gǎndào", "很:hěn", "无奈:wúnài", "。:."),
        correctAnswer = "面对,突如其来,的,大雨,，,大家,都,感到,很,无奈,。",
        illustrationRes = 0,
        audioToSpeak = "面对突如其来的大雨，大家都感到很无奈。"
    ),

    Exercise(
        id = "u182_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekali lihat saya langsung mengenali teman lama di tengah keramaian.",
        targetHanzi = "我 一 眼 就 在 人群 中 认出 了 老 朋友 。",
        targetPinyin = "Wǒ yì yǎn jiù zài rénqún zhōng rènchū le lǎo péngyou .",
        wordChips = listOf("我:Wǒ", "一:yì", "眼:yǎn", "就:jiù", "在:zài", "人群:rénqún", "中:zhōng", "认出:rènchū", "了:le", "老:lǎo", "朋友:péngyou", "。:."),
        correctAnswer = "我,一,眼,就,在,人群,中,认出,了,老,朋友,。",
        audioToSpeak = "我一眼就在人群中认出了老朋友。"
    ),

    Exercise(
        id = "u182_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Waktu berlalu cepat sekali, sekejap mata sudah akhir tahun lagi.",
        targetHanzi = "时间 过 得 真 快 ， 转 眼 又 到 年底 了 。",
        targetPinyin = "Shíjiān guò de zhēn kuài , zhuǎn yǎn yòu dào niándǐ le .",
        wordChips = listOf("时间:Shíjiān", "过:guò", "得:de", "真:zhēn", "快:kuài", "，:,", "转:zhuǎn", "眼:yǎn", "又:yòu", "到:dào", "年底:niándǐ", "了:le", "。:."),
        correctAnswer = "时间,过,得,真,快,，,转,眼,又,到,年底,了,。",
        audioToSpeak = "时间过得真快，转眼又到年底了。"
    )
)
