package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab83Stage3Part1Exercises = listOf(
    Exercise(
        id = "u83_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "假日",
        targetPinyin = "jiàrì",
        targetTranslation = "hari libur",
        correctAnswer = "hari libur",
        audioToSpeak = "假日",
        pictureOptions = listOf(
            PictureOption("u83_s3_p1_opt1_1", "hari libur", "", R.drawable.art_calendar_clock, true),
            PictureOption("u83_s3_p1_opt1_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u83_s3_p1_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u83_s3_p1_opt1_4", "murid", "", R.drawable.art_person_murid, false)
        )
    ),

    Exercise(
        id = "u83_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pada hari libur panjang, jumlah wisatawan di berbagai kota meningkat pesat.",
        targetHanzi = "假日 期间 ， 各地 旅游 的 人 特别 多 。",
        targetPinyin = "Jiàrì qījiān , gèdì lǚyóu de rén tèbié duō .",
        wordChips = listOf("假日:Jiàrì", "期间:qījiān", "，:,", "各地:gèdì", "旅游:lǚyóu", "的:de", "人:rén", "特别:tèbié", "多:duō", "。:."),
        correctAnswer = "假日,期间,，,各地,旅游,的,人,特别,多,。",
        audioToSpeak = "假日期间，各地旅游的人特别多。"
    ),

    Exercise(
        id = "u83_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u83_s3_p1_m3_1", "假日", "jiàrì", "hari libur"),
            MatchPairItem("u83_s3_p1_m3_2", "景点", "jǐngdiǎn", "objek wisata"),
            MatchPairItem("u83_s3_p1_m3_3", "独特", "dútè", "unik / khas"),
            MatchPairItem("u83_s3_p1_m3_4", "门票", "ménpiào", "tiket masuk")
        )
    ),

    Exercise(
        id = "u83_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hari libur",
        sentenceWithBlank = "假日 (________)",
        targetHanzi = "假日",
        targetPinyin = "jiàrì",
        correctAnswer = "jiari",
        keyboardKeys = listOf("j", "i", "a", "r", "e", "o", "u", "n", "g", "b", "c", "h"),
        audioToSpeak = "假日"
    ),

    Exercise(
        id = "u83_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Objek wisata unik ini menarik jutaan pengunjung setiap tahunnya.",
        targetHanzi = "这个 独特 的 景点 每年 吸引 很多 游客 。",
        targetPinyin = "Zhège dútè de jǐngdiǎn měinián xīyǐn hěnduō yóukè .",
        wordChips = listOf("这个:Zhège", "独特:dútè", "的:de", "景点:jǐngdiǎn", "每年:měinián", "吸引:xīyǐn", "很多:hěnduō", "游客:yóukè", "。:."),
        correctAnswer = "这个,独特,的,景点,每年,吸引,很多,游客,。",
        illustrationRes = 0,
        audioToSpeak = "这个独特的景点每年吸引很多游客。"
    ),

    Exercise(
        id = "u83_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "去 热门 景点 之前 ， 最好 在 网上 预约 门票 。",
        targetPinyin = "Qù rèmén jǐngdiǎn zhīqián , zuìhǎo zài wǎngshàng yùyuē ménpiào .",
        targetTranslation = "Sebelum pergi ke objek wisata populer, sebaiknya pesan tiket masuk secara online.",
        correctAnswer = "Qù rèmén jǐngdiǎn zhīqián , zuìhǎo zài wǎngshàng yùyuē ménpiào .\n去 热门 景点 之前 ， 最好 在 网上 预约 门票 。",
        options = listOf(
            "Qù rèmén jǐngdiǎn zhīqián , zuìhǎo zài wǎngshàng yùyuē ménpiào .\n去 热门 景点 之前 ， 最好 在 网上 预约 门票 。",
            "Gēge měi gè xīngqītiān dōu qù yóuyǒngguǎn duànliàn shēntǐ .\n哥哥 每 个 星期天 都 去 游泳馆 锻炼 身体 。",
            "Zhè jiàn chènshān de miànliào fēicháng shūfu érqiě tòuqì .\n这 件 衬衫 的 面料 非常 舒服 而且 透气 。"
        ),
        audioToSpeak = "去热门景点之前，最好在网上预约门票。"
    ),

    Exercise(
        id = "u83_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "景点",
        targetPinyin = "jǐngdiǎn",
        targetTranslation = "objek wisata",
        correctAnswer = "objek wisata",
        audioToSpeak = "景点",
        pictureOptions = listOf(
            PictureOption("u83_s3_p1_opt7_1", "objek wisata", "", R.drawable.art_weather_sunny, true),
            PictureOption("u83_s3_p1_opt7_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u83_s3_p1_opt7_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u83_s3_p1_opt7_4", "belajar", "", R.drawable.art_edu_study, false)
        )
    ),

    Exercise(
        id = "u83_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "objek wisata",
        sentenceWithBlank = "景点 (________)",
        targetHanzi = "景点",
        targetPinyin = "jǐngdiǎn",
        correctAnswer = "jingdian",
        keyboardKeys = listOf("j", "i", "n", "g", "d", "a", "e", "o", "u", "b", "c", "h"),
        audioToSpeak = "景点"
    ),

    Exercise(
        id = "u83_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semoga Anda menikmati hari libur yang santai dan menyenangkan.",
        targetHanzi = "祝 你 度过 一个 轻松 愉快 的 假日 。",
        targetPinyin = "Zhù nǐ dùguò yígè qīngsōng yúkuài de jiàrì .",
        wordChips = listOf("祝:Zhù", "你:nǐ", "度过:dùguò", "一个:yígè", "轻松:qīngsōng", "愉快:yúkuài", "的:de", "假日:jiàrì", "。:."),
        correctAnswer = "祝,你,度过,一个,轻松,愉快,的,假日,。",
        audioToSpeak = "祝你度过一个轻松愉快的假日。"
    ),

    Exercise(
        id = "u83_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u83_s3_p1_m10_1", "假日", "jiàrì", "liburan"),
            MatchPairItem("u83_s3_p1_m10_2", "景点", "jǐngdiǎn", "destinasi wisata"),
            MatchPairItem("u83_s3_p1_m10_3", "预约", "yùyuē", "reservasi"),
            MatchPairItem("u83_s3_p1_m10_4", "吸引", "xīyǐn", "menarik minat")
        )
    )
)

val bab83Stage3Part2Exercises = listOf(
    Exercise(
        id = "u83_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "景区",
        targetPinyin = "jǐngqū",
        targetTranslation = "kawasan wisata",
        correctAnswer = "kawasan wisata",
        audioToSpeak = "景区",
        pictureOptions = listOf(
            PictureOption("u83_s3_p2_opt1_1", "kawasan wisata", "", R.drawable.art_nature_flower, true),
            PictureOption("u83_s3_p2_opt1_2", "kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u83_s3_p2_opt1_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u83_s3_p2_opt1_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u83_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam kawasan wisata ini disediakan bus ramah lingkungan gratis.",
        targetHanzi = "这个 景区 里面 提供 免费 观光车 服务 。",
        targetPinyin = "Zhège jǐngqū lǐmiàn tígōng miǎnfèi guānguāngchē fúwù .",
        wordChips = listOf("这个:Zhège", "景区:jǐngqū", "里面:lǐmiàn", "提供:tígōng", "免费:miǎnfèi", "观光车:guānguāngchē", "服务:fúwù", "。:."),
        correctAnswer = "这个,景区,里面,提供,免费,观光车,服务,。",
        audioToSpeak = "这个景区里面提供免费观光车服务。"
    ),

    Exercise(
        id = "u83_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u83_s3_p2_m3_1", "景区", "jǐngqū", "kawasan wisata"),
            MatchPairItem("u83_s3_p2_m3_2", "景色", "jǐngsè", "pemandangan / panorama"),
            MatchPairItem("u83_s3_p2_m3_3", "保护", "bǎohù", "melindungi"),
            MatchPairItem("u83_s3_p2_m3_4", "环境", "huánjìng", "lingkungan")
        )
    ),

    Exercise(
        id = "u83_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kawasan wisata",
        sentenceWithBlank = "景区 (________)",
        targetHanzi = "景区",
        targetPinyin = "jǐngqū",
        correctAnswer = "jingqu",
        keyboardKeys = listOf("j", "i", "n", "g", "q", "u", "a", "e", "o", "b", "c", "h"),
        audioToSpeak = "景区"
    ),

    Exercise(
        id = "u83_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemandangan Danau Barat pada musim semi dan gugur sama indahnya.",
        targetHanzi = "西湖 的 春天 和 秋天 景色 都 非常 迷人 。",
        targetPinyin = "Xīhú de chūntiān hé qiūtiān jǐngsè dōu fēicháng mírén .",
        wordChips = listOf("西湖:Xīhú", "的:de", "春天:chūntiān", "和:hé", "秋天:qiūtiān", "景色:jǐngsè", "都:dōu", "非常:fēicháng", "迷人:mírén", "。:."),
        correctAnswer = "西湖,的,春天,和,秋天,景色,都,非常,迷人,。",
        illustrationRes = 0,
        audioToSpeak = "西湖的春天和秋天景色都非常迷人。"
    ),

    Exercise(
        id = "u83_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 大家 爱护 景区 环境 ， 不要 乱 扔 垃圾 。",
        targetPinyin = "Qǐng dàjiā àihù jǐngqū huánjìng , búyào luàn rēng lājī .",
        targetTranslation = "Harap semua menjaga lingkungan kawasan wisata dan jangan membuang sampah sembarangan.",
        correctAnswer = "Qǐng dàjiā àihù jǐngqū huánjìng , búyào luàn rēng lājī .\n请 大家 爱护 景区 环境 ， 不要 乱 扔 垃圾 。",
        options = listOf(
            "Qǐng dàjiā àihù jǐngqū huánjìng , búyào luàn rēng lājī .\n请 大家 爱护 景区 环境 ， 不要 乱 扔 垃圾 。",
            "Māma zài chúfáng lǐ zuò le yì guō rèhūhū de jītāng .\n妈妈 在 厨房 里 做 了 一 锅 热乎乎 的 鸡汤 。",
            "Zuótiān xiàwǔ wǒ hé péngyou qù shūdiàn mǎi le xīn shū .\n昨天 下午 我 和 朋友 去 书店 买 了 新 书 。"
        ),
        audioToSpeak = "请大家爱护景区环境，不要乱扔垃圾。"
    ),

    Exercise(
        id = "u83_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "景色",
        targetPinyin = "jǐngsè",
        targetTranslation = "panorama",
        correctAnswer = "panorama",
        audioToSpeak = "景色",
        pictureOptions = listOf(
            PictureOption("u83_s3_p2_opt7_1", "panorama", "", R.drawable.art_weather_sunny, true),
            PictureOption("u83_s3_p2_opt7_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u83_s3_p2_opt7_3", "ujian", "", R.drawable.art_edu_exam_test, false),
            PictureOption("u83_s3_p2_opt7_4", "bibi", "", R.drawable.art_rel_aunt, false)
        )
    ),

    Exercise(
        id = "u83_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "panorama / pemandangan",
        sentenceWithBlank = "景色 (________)",
        targetHanzi = "景色",
        targetPinyin = "jǐngsè",
        correctAnswer = "jingse",
        keyboardKeys = listOf("j", "i", "n", "g", "s", "e", "a", "o", "u", "b", "c", "h"),
        audioToSpeak = "景色"
    ),

    Exercise(
        id = "u83_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dari jendela hotel bisa langsung melihat pemandangan laut yang indah.",
        targetHanzi = "从 酒店 窗户 可以 看到 迷人 的 海边 景色 。",
        targetPinyin = "Cóng jiǔdiàn chuānghu kěyǐ kàndào mírén de hǎibiān jǐngsè .",
        wordChips = listOf("从:Cóng", "酒店:jiǔdiàn", "窗户:chuānghu", "可以:kěyǐ", "看到:kàndào", "迷人:mírén", "的:de", "海边:hǎibiān", "景色:jǐngsè", "。:."),
        correctAnswer = "从,酒店,窗户,可以,看到,迷人,的,海边,景色,。",
        audioToSpeak = "从酒店窗户可以看到迷人的海边景色。"
    ),

    Exercise(
        id = "u83_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u83_s3_p2_m10_1", "景区", "jǐngqū", "zona wisata"),
            MatchPairItem("u83_s3_p2_m10_2", "景色", "jǐngsè", "pemandangan"),
            MatchPairItem("u83_s3_p2_m10_3", "爱护", "àihù", "menjaga baik"),
            MatchPairItem("u83_s3_p2_m10_4", "窗户", "chuānghu", "jendela")
        )
    )
)
