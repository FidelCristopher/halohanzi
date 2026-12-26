package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab160Stage3Part1Exercises = listOf(
    Exercise(
        id = "u160_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "品牌",
        targetPinyin = "pǐnpái",
        targetTranslation = "merek",
        correctAnswer = "merek",
        audioToSpeak = "品牌",
        pictureOptions = listOf(
            PictureOption("u160_s3_p1_opt1_1", "merek", "", R.drawable.art_shop_mall, true),
            PictureOption("u160_s3_p1_opt1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u160_s3_p1_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u160_s3_p1_opt1_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u160_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前进",
        targetPinyin = "qiánjìn",
        targetTranslation = "maju ke depan",
        correctAnswer = "maju ke depan",
        audioToSpeak = "前进",
        pictureOptions = listOf(
            PictureOption("u160_s3_p1_opt2_1", "maju ke depan", "", R.drawable.art_pos_front, true),
            PictureOption("u160_s3_p1_opt2_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u160_s3_p1_opt2_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u160_s3_p1_opt2_4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),

    Exercise(
        id = "u160_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u160_s3_p1_m3_1", "品牌", "pǐnpái", "merek"),
            MatchPairItem("u160_s3_p1_m3_2", "前进", "qiánjìn", "maju ke depan"),
            MatchPairItem("u160_s3_p1_m3_3", "商家", "shāngjiā", "pedagang / pelaku usaha"),
            MatchPairItem("u160_s3_p1_m3_4", "商业", "shāngyè", "perdagangan / bisnis")
        )
    ),

    Exercise(
        id = "u160_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merek",
        sentenceWithBlank = "品牌 (________)",
        targetHanzi = "品牌",
        targetPinyin = "pǐnpái",
        correctAnswer = "pinpai",
        keyboardKeys = listOf("p", "i", "n", "a", "q", "j", "s", "h", "g", "y", "e", "o"),
        audioToSpeak = "品牌"
    ),

    Exercise(
        id = "u160_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "maju ke depan",
        sentenceWithBlank = "前进 (________)",
        targetHanzi = "前进",
        targetPinyin = "qiánjìn",
        correctAnswer = "qianjin",
        keyboardKeys = listOf("q", "i", "a", "n", "j", "p", "s", "h", "g", "y", "e", "o"),
        audioToSpeak = "前进"
    ),

    Exercise(
        id = "u160_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "打造 良好 的 品牌 形象 需要 长期 的 诚信 积累 。",
        targetPinyin = "Dǎzào liánghǎo de pǐnpái xíngxiàng xūyào chángqī de chéngxìn jīlěi .",
        targetTranslation = "Membangun citra merek yang baik memerlukan akumulasi kejujuran jangka panjang.",
        correctAnswer = "Dǎzào liánghǎo de pǐnpái xíngxiàng xūyào chángqī de chéngxìn jīlěi .\n打造 良好 的 品牌 形象 需要 长期 的 诚信 积累 。",
        options = listOf(
            "Dǎzào liánghǎo de pǐnpái xíngxiàng xūyào chángqī de chéngxìn jīlěi .\n打造 良好 的 品牌 形象 需要 长期 的 诚信 积累 。",
            "Wǒmen jīntiān wǎnshang zài jiā chī jiǎozi .\n我们 今天 晚上 在 家 吃 饺子 。",
            "Tā měi zhōu liù dōu qù yóuyǒngguǎn yóuyǒng .\n他 每 周 六 都 去 游泳馆 游泳 。"
        ),
        audioToSpeak = "打造良好的品牌形象需要长期的诚信积累。"
    ),

    Exercise(
        id = "u160_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "面对 挑战 ， 我们 应当 坚定 信心 继续 向前 前进 。",
        targetPinyin = "Miànduì tiǎozhàn , wǒmen yīngdāng jiāndìng xìnxīn jìxù xiàngqián qiánjìn .",
        targetTranslation = "Menghadapi tantangan, kita hendaknya meneguhkan keyakinan dan terus maju ke depan.",
        correctAnswer = "Miànduì tiǎozhàn , wǒmen yīngdāng jiāndìng xìnxīn jìxù xiàngqián qiánjìn .\n面对 挑战 ， 我们 应当 坚定 信心 继续 向前 前进 。",
        options = listOf(
            "Miànduì tiǎozhàn , wǒmen yīngdāng jiāndìng xìnxīn jìxù xiàngqián qiánjìn .\n面对 挑战 ， 我们 应当 坚定 信心 继续 向前 前进 。",
            "Jīntiān wàimiàn de fēng hěn dà , duō chuān yīfu .\n今天 外面 的 风 很 大 ， 多 穿 衣服 。",
            "Wǒ zài lóuxià de shūdiàn mǎi le liǎng běn shū .\n我 在 楼下 的 书店 买 了 两 本 书 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "面对挑战，我们应当坚定信心继续向前前进。"
    ),

    Exercise(
        id = "u160_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Merek lokal ini semakin populer di kalangan konsumen muda.",
        targetHanzi = "这 个 本土 品牌 深受 年轻人 欢迎 。",
        targetPinyin = "Zhè ge běntǔ pǐnpái shēnshòu niánqīngrén huānyíng .",
        wordChips = listOf("这:Zhè", "个:ge", "本土:běntǔ", "品牌:pǐnpái", "深受:shēnshòu", "年轻人:niánqīngrén", "欢迎:huānyíng", "。:."),
        correctAnswer = "这,个,本土,品牌,深受,年轻人,欢迎,。",
        illustrationRes = 0,
        audioToSpeak = "这个本土品牌深受年轻人欢迎。"
    ),

    Exercise(
        id = "u160_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perusahaan terus meningkatkan daya saing mereknya melalui inovasi desain.",
        targetHanzi = "公司 通过 设计 创新 提升 品牌 价值 。",
        targetPinyin = "Gōngsī tōngguò shèjì chuàngxīn tíshēng pǐnpái jiàzhí .",
        wordChips = listOf("公司:Gōngsī", "通过:tōngguò", "设计:shèjì", "创新:chuàngxīn", "提升:tíshēng", "品牌:pǐnpái", "价值:jiàzhí", "。:."),
        correctAnswer = "公司,通过,设计,创新,提升,品牌,价值,。",
        audioToSpeak = "公司通过设计创新提升品牌价值。"
    ),

    Exercise(
        id = "u160_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Masyarakat melangkah maju terus menuju masa depan yang lebih hijau.",
        targetHanzi = "社会 正 朝着 绿色 方向 稳步 前进 。",
        targetPinyin = "Shèhuì zhèng cháozhe lǜsè fāngxiàng wěnbù qiánjìn .",
        wordChips = listOf("社会:Shèhuì", "正:zhèng", "朝着:cháozhe", "绿色:lǜsè", "方向:fāngxiàng", "稳步:wěnbù", "前进:qiánjìn", "。:."),
        correctAnswer = "社会,正,朝着,绿色,方向,稳步,前进,。",
        audioToSpeak = "社会正朝着绿色方向稳步前进。"
    )
)

val bab160Stage3Part2Exercises = listOf(
    Exercise(
        id = "u160_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商家",
        targetPinyin = "shāngjiā",
        targetTranslation = "pedagang / pelaku usaha",
        correctAnswer = "pedagang / pelaku usaha",
        audioToSpeak = "商家",
        pictureOptions = listOf(
            PictureOption("u160_s3_p2_opt1_1", "pedagang / pelaku usaha", "", R.drawable.art_shop_mall, true),
            PictureOption("u160_s3_p2_opt1_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u160_s3_p2_opt1_3", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u160_s3_p2_opt1_4", "gelas", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u160_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商业",
        targetPinyin = "shāngyè",
        targetTranslation = "perdagangan / bisnis",
        correctAnswer = "perdagangan / bisnis",
        audioToSpeak = "商业",
        pictureOptions = listOf(
            PictureOption("u160_s3_p2_opt2_1", "perdagangan / bisnis", "", R.drawable.art_work_office, true),
            PictureOption("u160_s3_p2_opt2_2", "restoran", "", R.drawable.art_food_restaurant, false),
            PictureOption("u160_s3_p2_opt2_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u160_s3_p2_opt2_4", "matahari pagi", "", R.drawable.art_sun_morning, false)
        )
    ),

    Exercise(
        id = "u160_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u160_s3_p2_m3_1", "商家", "shāngjiā", "pedagang / pelaku usaha"),
            MatchPairItem("u160_s3_p2_m3_2", "商业", "shāngyè", "perdagangan / bisnis"),
            MatchPairItem("u160_s3_p2_m3_3", "品牌", "pǐnpái", "merek"),
            MatchPairItem("u160_s3_p2_m3_4", "前进", "qiánjìn", "maju ke depan")
        )
    ),

    Exercise(
        id = "u160_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pedagang / pelaku usaha",
        sentenceWithBlank = "商家 (________)",
        targetHanzi = "商家",
        targetPinyin = "shāngjiā",
        correctAnswer = "shangjia",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "j", "i", "y", "e", "p", "q", "o"),
        audioToSpeak = "商家"
    ),

    Exercise(
        id = "u160_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perdagangan / bisnis",
        sentenceWithBlank = "商业 (________)",
        targetHanzi = "商业",
        targetPinyin = "shāngyè",
        correctAnswer = "shangye",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "y", "e", "j", "i", "p", "q", "o"),
        audioToSpeak = "商业"
    ),

    Exercise(
        id = "u160_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "诚信 经营 的 商家 才能 赢得 顾客 的 长期 信赖 。",
        targetPinyin = "Chéngxìn jīngyíng de shāngjiā cáinéng yíngdé gùkè de chángqī xìnlài .",
        targetTranslation = "Pelaku usaha yang berbisnis jujur barulah mampu meraih kepercayaan pelanggan jangka panjang.",
        correctAnswer = "Chéngxìn jīngyíng de shāngjiā cáinéng yíngdé gùkè de chángqī xìnlài .\n诚信 经营 的 商家 才能 赢得 顾客 的 长期 信赖 。",
        options = listOf(
            "Chéngxìn jīngyíng de shāngjiā cáinéng yíngdé gùkè de chángqī xìnlài .\n诚信 经营 的 商家 才能 赢得 顾客 的 长期 信赖 。",
            "Bàba měitiān zǎoshang dōu hē yì bēi rè chá .\n爸爸 每天 早上 都 喝 一 杯 热 茶 。",
            "Tāmen jìhuà xià ge yuè qù Běijīng lǚyóu .\n他们 计划 下 个 月 去 北京 旅游 。"
        ),
        audioToSpeak = "诚信经营的商家才能赢得顾客的长期信赖。"
    ),

    Exercise(
        id = "u160_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 座 城市 的 商业 中心 交通 便利 ， 十分 繁华 。",
        targetPinyin = "Zhè zuò chéngshì de shāngyè zhōngxīn jiāotōng biànlì , shífēn fánhuá .",
        targetTranslation = "Pusat bisnis kota ini transportasinya mudah dan sangat ramai.",
        correctAnswer = "Zhè zuò chéngshì de shāngyè zhōngxīn jiāotōng biànlì , shífēn fánhuá .\n这 座 城市 的 商业 中心 交通 便利 ， 十分 繁华 。",
        options = listOf(
            "Zhè zuò chéngshì de shāngyè zhōngxīn jiāotōng biànlì , shífēn fánhuá .\n这 座 城市 的 商业 中心 交通 便利 ， 十分 繁华 。",
            "Wǒ zài chāoshì mǎi le píngguǒ hé xiāngjiāo .\n我 在 超市 买 了 苹果 和 香蕉 。",
            "Mèimei zhèngzài fángjiān lǐ liànxí tán gāngqín .\n妹妹 正在 房间 里 练习 弹 钢琴 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "这座城市的商业中心交通便利，十分繁华。"
    ),

    Exercise(
        id = "u160_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pelaku usaha ini menyediakan layanan pengembalian barang yang sangat mudah.",
        targetHanzi = "这 家 商家 提供 便捷 的 退换 服务 。",
        targetPinyin = "Zhè jiā shāngjiā tígōng biànjié de tuìhuàn fúwù .",
        wordChips = listOf("这:Zhè", "家:jiā", "商家:shāngjiā", "提供:tígōng", "便捷:biànjié", "的:de", "退换:tuìhuàn", "服务:fúwù", "。:."),
        correctAnswer = "这,家,商家,提供,便捷,的,退换,服务,。",
        illustrationRes = 0,
        audioToSpeak = "这家商家提供便捷的退换服务。"
    ),

    Exercise(
        id = "u160_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak pedagang lokal ikut berpartisipasi dalam festival kuliner akhir pekan.",
        targetHanzi = "许多 本地 商家 参加 了 美食 节 活动 。",
        targetPinyin = "Xǔduō běndì shāngjiā cānjiā le měishí jié huódòng .",
        wordChips = listOf("许多:Xǔduō", "本地:běndì", "商家:shāngjiā", "参加:cānjiā", "了:le", "美食:měishí", "节:jié", "活动:huódòng", "。:."),
        correctAnswer = "许多,本地,商家,参加,了,美食,节,活动,。",
        audioToSpeak = "许多本地商家参加了美食节活动。"
    ),

    Exercise(
        id = "u160_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Model bisnis kreatif ini membuka peluang kerja sama lintas wilayah.",
        targetHanzi = "这 种 创新 商业 模式 带来 了 新 机遇 。",
        targetPinyin = "Zhè zhǒng chuàngxīn shāngyè móshì dàilái le xīn jīyù .",
        wordChips = listOf("这:Zhè", "种:zhǒng", "创新:chuàngxīn", "商业:shāngyè", "模式:móshì", "带来:dàilái", "了:le", "新:xīn", "机遇:jīyù", "。:."),
        correctAnswer = "这,种,创新,商业,模式,带来,了,新,机遇,。",
        audioToSpeak = "这种创新商业模式带来了新机遇。"
    )
)
