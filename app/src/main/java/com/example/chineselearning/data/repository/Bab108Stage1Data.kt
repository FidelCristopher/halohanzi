package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 108 (NEW HSK 5) - STAGE 1: Kecemasan, Penyesalan & Duka Mendalam
// =========================================================================

val bab108Stage1Part1Exercises = listOf(
    Exercise(
        id = "u108_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拆",
        targetPinyin = "chāi",
        targetTranslation = "membuka paket / bongkar",
        correctAnswer = "membuka paket / bongkar",
        audioToSpeak = "拆",
        pictureOptions = listOf(
            PictureOption("u108_s1_p1_o1_1", "membuka paket / bongkar", "", R.drawable.art_etq_gift, true),
            PictureOption("u108_s1_p1_o1_2", "kereta cepat", "", R.drawable.art_trans_train, false),
            PictureOption("u108_s1_p1_o1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u108_s1_p1_o1_4", "hujan deras", "", R.drawable.art_weather_rain, false)
        )
    ),

    Exercise(
        id = "u108_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adik tidak sabar membuka kotak hadiah ulang tahunnya.",
        targetHanzi = "妹妹 迫不及待 地 拆 开 了 礼物 盒",
        targetPinyin = "Mèimei pòbùjídài de chāi kāi le lǐwù hé",
        wordChips = listOf("妹妹:Mèimei", "迫不及待:pòbùjídài", "地:de", "拆:chāi", "开:kāi", "了:le", "礼物:lǐwù", "盒:hé"),
        correctAnswer = "妹妹,迫不及待,地,拆,开,了,礼物,盒",
        audioToSpeak = "妹妹迫不及待地拆开了礼物盒。"
    ),

    Exercise(
        id = "u108_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u108_s1_p1_m1_1", "拆", "chāi", "membongkar / membuka"),
            MatchPairItem("u108_s1_p1_m1_2", "超", "chāo", "melampaui / melebihi"),
            MatchPairItem("u108_s1_p1_m1_3", "速度", "sùdù", "kecepatan"),
            MatchPairItem("u108_s1_p1_m1_4", "礼物", "lǐwù", "hadiah")
        )
    ),

    Exercise(
        id = "u108_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membongkar / membuka",
        sentenceWithBlank = "拆 (________)",
        targetHanzi = "拆",
        targetPinyin = "chāi",
        correctAnswer = "chai",
        keyboardKeys = listOf("c", "h", "a", "i", "e", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "拆"
    ),

    Exercise(
        id = "u108_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jumlah pendaftar lomba tahun ini melampaui seribu orang.",
        targetHanzi = "今年 报名 参加 比赛 的 人数 超 了 一千",
        targetPinyin = "Jīnnián bàomíng cānjiā bǐsài de rénshù chāo le yìqiān",
        wordChips = listOf("今年:Jīnnián", "报名:bàomíng", "参加:cānjiā", "比赛:bǐsài", "的:de", "人数:rénshù", "超:chāo", "了:le", "一千:yìqiān"),
        correctAnswer = "今年,报名,参加,比赛,的,人数,超,了,一千",
        illustrationRes = 0,
        audioToSpeak = "今年报名参加比赛的人数超了一千。"
    ),

    Exercise(
        id = "u108_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "高速 公路 开车 绝对 不要 超 速",
        targetPinyin = "Gāosù gōnglù kāichē juéduì búyào chāo sù",
        targetTranslation = "Saat menyetir di jalan tol, jangan pernah melampaui batas kecepatan.",
        correctAnswer = "Gāosù gōnglù kāichē juéduì búyào chāo sù\n高速 公路 开车 绝对 不要 超 速",
        options = listOf(
            "Gāosù gōnglù kāichē juéduì búyào chāo sù\n高速 公路 开车 绝对 不要 超 速",
            "Zhōumò xiàwǔ wǒmen zhǔnbèi qù gōngyuán sànbù\n周末 下午 我们 准备 去 公园 散步",
            "Zuótiān wǎnshang māma zuò le yì zhuō hǎo cài\n昨天 晚上 妈妈 做 了 一 桌 好 菜"
        ),
        audioToSpeak = "高速公路开车绝对不要超速。"
    ),

    Exercise(
        id = "u108_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "超",
        targetPinyin = "chāo",
        targetTranslation = "melampaui batas",
        correctAnswer = "melampaui batas",
        audioToSpeak = "超",
        pictureOptions = listOf(
            PictureOption("u108_s1_p1_o7_1", "melampaui batas", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u108_s1_p1_o7_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u108_s1_p1_o7_3", "teh hangat", "", R.drawable.art_food_tea, false),
            PictureOption("u108_s1_p1_o7_4", "kantor", "", R.drawable.art_work_office, false)
        )
    ),

    Exercise(
        id = "u108_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melampaui",
        sentenceWithBlank = "超 (________)",
        targetHanzi = "超",
        targetPinyin = "chāo",
        correctAnswer = "chao",
        keyboardKeys = listOf("c", "h", "a", "o", "e", "i", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "超"
    ),

    Exercise(
        id = "u108_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bangunan tua di tepi jalan itu sudah dibongkar kemarin.",
        targetHanzi = "路边 那 座 旧 房子 昨天 被 拆 了",
        targetPinyin = "Lùbiān nà zuò jiù fángzi zuótiān bèi chāi le",
        wordChips = listOf("路边:Lùbiān", "那:nà", "座:zuò", "旧:jiù", "房子:fángzi", "昨天:zuótiān", "被:bèi", "拆:chāi", "了:le"),
        correctAnswer = "路边,那,座,旧,房子,昨天,被,拆,了",
        audioToSpeak = "路边那座旧房子昨天被拆了。"
    ),

    Exercise(
        id = "u108_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u108_s1_p1_m2_1", "拆开", "chāikāi", "membuka bungkus"),
            MatchPairItem("u108_s1_p1_m2_2", "超速", "chāosù", "ngebut / lewat batas"),
            MatchPairItem("u108_s1_p1_m2_3", "人数", "rénshù", "jumlah orang"),
            MatchPairItem("u108_s1_p1_m2_4", "旧房", "jiùfáng", "rumah tua")
        )
    )
)

val bab108Stage1Part2Exercises = listOf(
    Exercise(
        id = "u108_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "丢失",
        targetPinyin = "diūshī",
        targetTranslation = "hilang / kehilangan",
        correctAnswer = "hilang / kehilangan",
        audioToSpeak = "丢失",
        pictureOptions = listOf(
            PictureOption("u108_s1_p2_o1_1", "hilang / kehilangan", "", R.drawable.art_cloth_bag, true),
            PictureOption("u108_s1_p2_o1_2", "kue manis", "", R.drawable.art_food_cake, false),
            PictureOption("u108_s1_p2_o1_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u108_s1_p2_o1_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u108_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat bepergian, jaga baik-baik paspor agar tidak hilang.",
        targetHanzi = "出门 旅游 要 保管 好 护照 防止 丢失",
        targetPinyin = "Chūmén lǚyóu yào bǎoguǎn hǎo hùzhào fángzhǐ diūshī",
        wordChips = listOf("出门:Chūmén", "旅游:lǚyóu", "要:yào", "保管:bǎoguǎn", "好:hǎo", "护照:hùzhào", "防止:fángzhǐ", "丢失:diūshī"),
        correctAnswer = "出门,旅游,要,保管,好,护照,防止,丢失",
        audioToSpeak = "出门旅游要保管好护照，防止丢失。"
    ),

    Exercise(
        id = "u108_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u108_s1_p2_m1_1", "丢失", "diūshī", "hilang / kehilangan"),
            MatchPairItem("u108_s1_p2_m1_2", "冻", "dòng", "membeku / kedinginan"),
            MatchPairItem("u108_s1_p2_m1_3", "保管", "bǎoguǎn", "menjaga simpan"),
            MatchPairItem("u108_s1_p2_m1_4", "手套", "shǒutào", "sarung tangan")
        )
    ),

    Exercise(
        id = "u108_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hilang / kehilangan",
        sentenceWithBlank = "丢失 (________)",
        targetHanzi = "丢失",
        targetPinyin = "diūshī",
        correctAnswer = "diushi",
        keyboardKeys = listOf("d", "i", "u", "s", "h", "a", "e", "o", "b", "g", "j", "l"),
        audioToSpeak = "丢失"
    ),

    Exercise(
        id = "u108_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di luar angin sangat kencang, tanganku hampir membeku.",
        targetHanzi = "外面 风 太 大 我 的 手 都 快 冻 僵 了",
        targetPinyin = "Wàimiàn fēng tài dà wǒ de shǒu dōu kuài dòng jiāng le",
        wordChips = listOf("外面:Wàimiàn", "风:fēng", "太:tài", "大:dà", "我:wǒ", "的:de", "手:shǒu", "都:dōu", "快:kuài", "冻:dòng", "僵:jiāng", "了:le"),
        correctAnswer = "外面,风,太,大,我,的,手,都,快,冻,僵,了",
        illustrationRes = 0,
        audioToSpeak = "外面风太大，我的手都快冻僵了。"
    ),

    Exercise(
        id = "u108_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "零下 十 度 让 湖面 彻底 冻 住 了",
        targetPinyin = "Língxià shí dù ràng húmiàn chèdǐ dòng zhù le",
        targetTranslation = "Suhu di bawah nol derajat membuat permukaan danau membeku.",
        correctAnswer = "Língxià shí dù ràng húmiàn chèdǐ dòng zhù le\n零下 十 度 让 湖面 彻底 冻 住 了",
        options = listOf(
            "Língxià shí dù ràng húmiàn chèdǐ dòng zhù le\n零下 十 度 让 湖面 彻底 冻 住 了",
            "Jīntiān zǎoshang yángguāng zhàoyào zhe zhěnggè xiàoyuán\n今天 早上 阳光 照耀 着 整个 校园",
            "Wǒmen míngtiān shàngwǔ yào qù jīchǎng jiē péngyou\n我们 明天 上午 要 去 机场 接 朋友"
        ),
        audioToSpeak = "零下十度让湖面彻底冻住了。"
    ),

    Exercise(
        id = "u108_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "冻",
        targetPinyin = "dòng",
        targetTranslation = "kedinginan / membeku",
        correctAnswer = "kedinginan / membeku",
        audioToSpeak = "冻",
        pictureOptions = listOf(
            PictureOption("u108_s1_p2_o7_1", "kedinginan / membeku", "", R.drawable.art_weather_cold, true),
            PictureOption("u108_s1_p2_o7_2", "tidur malam", "", R.drawable.art_action_sleep, false),
            PictureOption("u108_s1_p2_o7_3", "roti pagi", "", R.drawable.art_food_bread, false),
            PictureOption("u108_s1_p2_o7_4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),

    Exercise(
        id = "u108_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membeku / kedinginan",
        sentenceWithBlank = "冻 (________)",
        targetHanzi = "冻",
        targetPinyin = "dòng",
        correctAnswer = "dong",
        keyboardKeys = listOf("d", "o", "n", "g", "a", "e", "i", "u", "b", "h", "j", "l"),
        audioToSpeak = "冻"
    ),

    Exercise(
        id = "u108_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Polisi berhasil menemukan kembali dompetnya yang hilang.",
        targetHanzi = "警察 帮 他 找回 了 丢失 的 钱包",
        targetPinyin = "Jǐngchá bāng tā zhǎohuí le diūshī de qiánbāo",
        wordChips = listOf("警察:Jǐngchá", "帮:bāng", "他:tā", "找回:zhǎohuí", "了:le", "丢失:diūshī", "的:de", "钱包:qiánbāo"),
        correctAnswer = "警察,帮,他,找回,了,丢失,的,钱包",
        audioToSpeak = "警察帮他找回了丢失的钱包。"
    ),

    Exercise(
        id = "u108_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u108_s1_p2_m2_1", "拆", "chāi", "membongkar"),
            MatchPairItem("u108_s1_p2_m2_2", "超", "chāo", "melampaui"),
            MatchPairItem("u108_s1_p2_m2_3", "丢失", "diūshī", "hilang"),
            MatchPairItem("u108_s1_p2_m2_4", "冻", "dòng", "membeku / dingin")
        )
    )
)
