package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab163Stage3Part1Exercises = listOf(
    Exercise(
        id = "u163_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扩大",
        targetPinyin = "kuòdà",
        targetTranslation = "memperluas",
        correctAnswer = "memperluas",
        audioToSpeak = "扩大",
        pictureOptions = listOf(
            PictureOption("u163_s3_p1_opt1_1", "memperluas", "", R.drawable.art_pos_up, true),
            PictureOption("u163_s3_p1_opt1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u163_s3_p1_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u163_s3_p1_opt1_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u163_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商人",
        targetPinyin = "shāngrén",
        targetTranslation = "pengusaha / pedagang",
        correctAnswer = "pengusaha / pedagang",
        audioToSpeak = "商人",
        pictureOptions = listOf(
            PictureOption("u163_s3_p1_opt2_1", "pengusaha / pedagang", "", R.drawable.art_work_gentleman, true),
            PictureOption("u163_s3_p1_opt2_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u163_s3_p1_opt2_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u163_s3_p1_opt2_4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),

    Exercise(
        id = "u163_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u163_s3_p1_m3_1", "扩大", "kuòdà", "memperluas"),
            MatchPairItem("u163_s3_p1_m3_2", "商人", "shāngrén", "pengusaha / pedagang"),
            MatchPairItem("u163_s3_p1_m3_3", "事业", "shìyè", "karier / usaha"),
            MatchPairItem("u163_s3_p1_m3_4", "随手", "suíshǒu", "sambil lalu / mudah")
        )
    ),

    Exercise(
        id = "u163_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperluas",
        sentenceWithBlank = "扩大 (________)",
        targetHanzi = "扩大",
        targetPinyin = "kuòdà",
        correctAnswer = "kuoda",
        keyboardKeys = listOf("k", "u", "o", "d", "a", "s", "h", "n", "g", "r", "e", "i"),
        audioToSpeak = "扩大"
    ),

    Exercise(
        id = "u163_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pengusaha / pedagang",
        sentenceWithBlank = "商人 (________)",
        targetHanzi = "商人",
        targetPinyin = "shāngrén",
        correctAnswer = "shangren",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "r", "e", "k", "u", "o", "d", "i"),
        audioToSpeak = "商人"
    ),

    Exercise(
        id = "u163_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "随着 订单 增加 ， 工厂 决定 明年 扩大 生产 规模 。",
        targetPinyin = "Suízhe dìngdān zēngjiā , gōngchǎng juédìng míngnián kuòdà shēngchǎn guīmó .",
        targetTranslation = "Seiring bertambahnya pesanan, pabrik memutuskan memperluas skala produksi tahun depan.",
        correctAnswer = "Suízhe dìngdān zēngjiā , gōngchǎng juédìng míngnián kuòdà shēngchǎn guīmó .\n随着 订单 增加 ， 工厂 决定 明年 扩大 生产 规模 。",
        options = listOf(
            "Suízhe dìngdān zēngjiā , gōngchǎng juédìng míngnián kuòdà shēngchǎn guīmó .\n随着 订单 增加 ， 工厂 决定 明年 扩大 生产 规模 。",
            "Wǒmen jīntiān wǎnshang zài jiā chī jiǎozi .\n我们 今天 晚上 在 家 吃 饺子 。",
            "Tā měi zhōu liù dōu qù yóuyǒngguǎn yóuyǒng .\n他 每 周 六 都 去 游泳馆 游泳 。"
        ),
        audioToSpeak = "随着订单增加，工厂决定明年扩大生产规模。"
    ),

    Exercise(
        id = "u163_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "古代 丝绸之路 上 往来 着 许多 来自 各 国 的 商人 。",
        targetPinyin = "Gǔdài Sīchóuzhīlù shàng wǎnglái zhe xǔduō láizì gè guó de shāngrén .",
        targetTranslation = "Di Jalur Sutra kuno lalu-lalang banyak pedagang dari berbagai negara.",
        correctAnswer = "Gǔdài Sīchóuzhīlù shàng wǎnglái zhe xǔduō láizì gè guó de shāngrén .\n古代 丝绸之路 上 往来 着 许多 来自 各 国 的 商人 。",
        options = listOf(
            "Gǔdài Sīchóuzhīlù shàng wǎnglái zhe xǔduō láizì gè guó de shāngrén .\n古代 丝绸之路 上 往来 着 许多 来自 各 国 的 商人 。",
            "Jīntiān wàimiàn de fēng hěn dà , duō chuān yīfu .\n今天 外面 的 风 很 大 ， 多 穿 衣服 。",
            "Wǒ zài lóuxià de shūdiàn mǎi le liǎng běn shū .\n我 在 楼下 的 书店 买 了 两 本 书 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "古代丝绸之路上往来着许多来自各国的商人。"
    ),

    Exercise(
        id = "u163_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pameran dagang ini membantu perusahaan memperluas pengaruh mereknya di luar negeri.",
        targetHanzi = "博览会 帮助 企业 扩大 了 海外 影响力 。",
        targetPinyin = "Bólǎnhuì bāngzhù qǐyè kuòdà le hǎiwài yǐngxiǎnglì .",
        wordChips = listOf("博览会:Bólǎnhuì", "帮助:bāngzhù", "企业:qǐyè", "扩大:kuòdà", "了:le", "海外:hǎiwài", "影响力:yǐngxiǎnglì", "。:."),
        correctAnswer = "博览会,帮助,企业,扩大,了,海外,影响力,。",
        illustrationRes = 0,
        audioToSpeak = "博览会帮助企业扩大了海外影响力。"
    ),

    Exercise(
        id = "u163_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perusahaan berencana memperluas jaringan layanan ke sepuluh kota baru.",
        targetHanzi = "公司 计划 将 服务 网络 扩大 到 十 座 城市 。",
        targetPinyin = "Gōngsī jìhuà jiāng fúwù wǎngluò kuòdà dào shí zuò chéngshì .",
        wordChips = listOf("公司:Gōngsī", "计划:jìhuà", "将:jiāng", "服务:fúwù", "网络:wǎngluò", "扩大:kuòdà", "到:dào", "十:shí", "座:zuò", "城市:chéngshì", "。:."),
        correctAnswer = "公司,计划,将,服务,网络,扩大,到,十,座,城市,。",
        audioToSpeak = "公司计划将服务网络扩大到十座城市。"
    ),

    Exercise(
        id = "u163_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Seorang pengusaha yang sukses selalu menjunjung tinggi kejujuran dan tanggung jawab.",
        targetHanzi = "成功 的 商人 始终 看重 诚信 与 责任 。",
        targetPinyin = "Chénggōng de shāngrén shǐzhōng kànzhòng chéngxìn yǔ zérèn .",
        wordChips = listOf("成功:Chénggōng", "的:de", "商人:shāngrén", "始终:shǐzhōng", "看重:kànzhòng", "诚信:chéngxìn", "与:yǔ", "责任:zérèn", "。:."),
        correctAnswer = "成功,的,商人,始终,看重,诚信,与,责任,。",
        audioToSpeak = "成功的商人始终看重诚信与责任。"
    )
)

val bab163Stage3Part2Exercises = listOf(
    Exercise(
        id = "u163_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "事业",
        targetPinyin = "shìyè",
        targetTranslation = "karier / usaha",
        correctAnswer = "karier / usaha",
        audioToSpeak = "事业",
        pictureOptions = listOf(
            PictureOption("u163_s3_p2_opt1_1", "karier / usaha", "", R.drawable.art_eval_trophy, true),
            PictureOption("u163_s3_p2_opt1_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u163_s3_p2_opt1_3", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u163_s3_p2_opt1_4", "gelas", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u163_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "随手",
        targetPinyin = "suíshǒu",
        targetTranslation = "sambil lalu / mudah",
        correctAnswer = "sambil lalu / mudah",
        audioToSpeak = "随手",
        pictureOptions = listOf(
            PictureOption("u163_s3_p2_opt2_1", "sambil lalu / mudah", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u163_s3_p2_opt2_2", "restoran", "", R.drawable.art_food_restaurant, false),
            PictureOption("u163_s3_p2_opt2_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u163_s3_p2_opt2_4", "matahari pagi", "", R.drawable.art_sun_morning, false)
        )
    ),

    Exercise(
        id = "u163_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u163_s3_p2_m3_1", "事业", "shìyè", "karier / usaha"),
            MatchPairItem("u163_s3_p2_m3_2", "随手", "suíshǒu", "sambil lalu / mudah"),
            MatchPairItem("u163_s3_p2_m3_3", "扩大", "kuòdà", "memperluas"),
            MatchPairItem("u163_s3_p2_m3_4", "商人", "shāngrén", "pengusaha / pedagang")
        )
    ),

    Exercise(
        id = "u163_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "karier / usaha",
        sentenceWithBlank = "事业 (________)",
        targetHanzi = "事业",
        targetPinyin = "shìyè",
        correctAnswer = "shiye",
        keyboardKeys = listOf("s", "h", "i", "y", "e", "u", "o", "k", "d", "a", "n", "g"),
        audioToSpeak = "事业"
    ),

    Exercise(
        id = "u163_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sambil lalu / mudah",
        sentenceWithBlank = "随手 (________)",
        targetHanzi = "随手",
        targetPinyin = "suíshǒu",
        correctAnswer = "suishou",
        keyboardKeys = listOf("s", "u", "i", "h", "o", "y", "e", "k", "d", "a", "n", "g"),
        audioToSpeak = "随手"
    ),

    Exercise(
        id = "u163_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 把 一生 都 奉献 给 了 乡村 教育 事业 。",
        targetPinyin = "Tā bǎ yìshēng dōu fèngxiàn gěi le xiāngcūn jiàoyù shìyè .",
        targetTranslation = "Ia mendedikasikan seluruh hidupnya bagi pengabdian pendidikan pedesaan.",
        correctAnswer = "Tā bǎ yìshēng dōu fèngxiàn gěi le xiāngcūn jiàoyù shìyè .\n她 把 一生 都 奉献 给 了 乡村 教育 事业 。",
        options = listOf(
            "Tā bǎ yìshēng dōu fèngxiàn gěi le xiāngcūn jiàoyù shìyè .\n她 把 一生 都 奉献 给 了 乡村 教育 事业 。",
            "Bàba měitiān zǎoshang dōu hē yì bēi rè chá .\n爸爸 每天 早上 都 喝 一 杯 热 茶 。",
            "Tāmen jìhuà xià ge yuè qù Běijīng lǚyóu .\n他们 计划 下 个 月 去 北京 旅游 。"
        ),
        audioToSpeak = "她把一生都奉献给了乡村教育事业。"
    ),

    Exercise(
        id = "u163_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "离开 办公室 时 请 随手 关闭 照明 灯光 节约 用电 。",
        targetPinyin = "Líkāi bàngōngshì shí qǐng suíshǒu guānbì zhàomíng dēngguāng jiéyuē yòngdiàn .",
        targetTranslation = "Saat meninggalkan kantor harap sekalian matikan lampu untuk menghemat listrik.",
        correctAnswer = "Líkāi bàngōngshì shí qǐng suíshǒu guānbì zhàomíng dēngguāng jiéyuē yòngdiàn .\n离开 办公室 时 请 随手 关闭 照明 灯光 节约 用电 。",
        options = listOf(
            "Líkāi bàngōngshì shí qǐng suíshǒu guānbì zhàomíng dēngguāng jiéyuē yòngdiàn .\n离开 办公室 时 请 随手 关闭 照明 灯光 节约 用电 。",
            "Wǒ zài chāoshì mǎi le píngguǒ hé xiāngjiāo .\n我 在 超市 买 了 苹果 和 香蕉 。",
            "Mèimei zhèngzài fángjiān lǐ liànxí tán gāngqín .\n妹妹 正在 房间 里 练习 弹 钢琴 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "离开办公室时请随手关闭照明灯光节约用电。"
    ),

    Exercise(
        id = "u163_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Harap sekalian tutup pintu ruang rapat agar tidak mengganggu ruangan sebelah.",
        targetHanzi = "进出 会议室 时 请 随手 关门 。",
        targetPinyin = "Jìnchū huìyìshì shí qǐng suíshǒu guānmén .",
        wordChips = listOf("进出:Jìnchū", "会议室:huìyìshì", "时:shí", "请:qǐng", "随手:suíshǒu", "关门:guānmén", "。:."),
        correctAnswer = "进出,会议室,时,请,随手,关门,。",
        illustrationRes = 0,
        audioToSpeak = "进出会议室时请随手关门。"
    ),

    Exercise(
        id = "u163_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah kerja keras bertahun-tahun, usahanya akhirnya berkembang pesat.",
        targetHanzi = "多年 努力 后 他 的 事业 蒸蒸日上 。",
        targetPinyin = "Duōnián nǔlì hòu tā de shìyè zhēngzhēngrìshàng .",
        wordChips = listOf("多年:Duōnián", "努力:nǔlì", "后:hòu", "他:tā", "的:de", "事业:shìyè", "蒸蒸日上:zhēngzhēngrìshàng", "。:."),
        correctAnswer = "多年,努力,后,他,的,事业,蒸蒸日上,。",
        audioToSpeak = "多年努力后他的事业蒸蒸日上。"
    ),

    Exercise(
        id = "u163_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia terbiasa langsung mencatat ide kreatif yang muncul di buku saku.",
        targetHanzi = "她 习惯 随手 记 下 灵感 与 创意 。",
        targetPinyin = "Tā xíguàn suíshǒu jì xià línggǎn yǔ chuàngyì .",
        wordChips = listOf("她:Tā", "习惯:xíguàn", "随手:suíshǒu", "记:jì", "下:xià", "灵感:línggǎn", "与:yǔ", "创意:chuàngyì", "。:."),
        correctAnswer = "她,习惯,随手,记,下,灵感,与,创意,。",
        audioToSpeak = "她习惯随手记下灵感与创意。"
    )
)
