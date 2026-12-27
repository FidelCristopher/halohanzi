package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab179Stage5Part1Exercises = listOf(
    Exercise(
        id = "u179_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相当",
        targetPinyin = "xiāngdāng",
        targetTranslation = "cukup / lumayan / setara",
        correctAnswer = "cukup / lumayan / setara",
        audioToSpeak = "相当",
        pictureOptions = listOf(
            PictureOption("u179_s5_p1_opt1_1", "cukup / lumayan / setara", "", R.drawable.art_eval_trophy, true),
            PictureOption("u179_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u179_s5_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u179_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u179_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相对",
        targetPinyin = "xiāngduì",
        targetTranslation = "relatif / berhadapan",
        correctAnswer = "relatif / berhadapan",
        audioToSpeak = "相对",
        pictureOptions = listOf(
            PictureOption("u179_s5_p1_opt2_1", "relatif / berhadapan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u179_s5_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u179_s5_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u179_s5_p1_opt2_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u179_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u179_s5_p1_m3_1", "相当", "xiāngdāng", "cukup / lumayan / setara"),
            MatchPairItem("u179_s5_p1_m3_2", "相对", "xiāngduì", "relatif / berhadapan"),
            MatchPairItem("u179_s5_p1_m3_3", "相似", "xiāngsì", "mirip / serupa"),
            MatchPairItem("u179_s5_p1_m3_4", "增强", "zēngqiáng", "memperkuat / meningkatkan")
        )
    ),

    Exercise(
        id = "u179_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cukup / lumayan / setara",
        sentenceWithBlank = "相当 (________)",
        targetHanzi = "相当",
        targetPinyin = "xiāngdāng",
        correctAnswer = "xiangdang",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "d", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "相当"
    ),

    Exercise(
        id = "u179_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "relatif / berhadapan",
        sentenceWithBlank = "相对 (________)",
        targetHanzi = "相对",
        targetPinyin = "xiāngduì",
        correctAnswer = "xiangdui",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "d", "u", "e", "o", "h", "s", "t"),
        audioToSpeak = "相对"
    ),

    Exercise(
        id = "u179_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 家 新 开 的 面馆 味道 相当 不错 。",
        targetPinyin = "Zhè jiā xīn kāi de miànguǎn wèidào xiāngdāng búcuò .",
        targetTranslation = "Rasa kedai mi yang baru buka ini cukup enak.",
        correctAnswer = "Rasa kedai mi yang baru buka ini cukup enak.",
        audioToSpeak = "这家新开的面馆味道相当不错。",
        options = listOf(
            "Rasa kedai mi yang baru buka ini cukup enak.",
            "Dibanding pusat kota, harga sewa di sini relatif murah.",
            "Kedua saudara kembar itu wajahnya sangat mirip.",
            "Olahraga teratur dapat meningkatkan daya tahan tubuh."
        )
    ),

    Exercise(
        id = "u179_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "与 市中心 相比 ， 郊区 的 生活 节奏 相对 慢 一些 。",
        targetPinyin = "Yǔ shìzhōngxīn xiāngbǐ , jiāoqū de shēnghuó jiézòu xiāngduì màn yìxiē .",
        targetTranslation = "Dibanding pusat kota, ritme hidup di pinggiran kota relatif lebih santai.",
        correctAnswer = "Dibanding pusat kota, ritme hidup di pinggiran kota relatif lebih santai.",
        illustrationRes = 0,
        audioToSpeak = "与市中心相比，郊区的生活节奏相对慢一些。",
        options = listOf(
            "Dibanding pusat kota, ritme hidup di pinggiran kota relatif lebih santai.",
            "Persiapan mereka untuk presentasi ini cukup matang.",
            "Pengalaman hidup mereka berdua sangat mirip.",
            "Kerja sama tim membantu memperkuat rasa percaya diri."
        )
    ),

    Exercise(
        id = "u179_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia bermain piano dengan cukup profesional.",
        targetHanzi = "她 钢琴 弹 得 相当 专业 。",
        targetPinyin = "Tā gāngqín tán de xiāngdāng zhuānyè .",
        wordChips = listOf("她:Tā", "钢琴:gāngqín", "弹:tán", "得:de", "相当:xiāngdāng", "专业:zhuānyè", "。:."),
        correctAnswer = "她,钢琴,弹,得,相当,专业,。",
        illustrationRes = 0,
        audioToSpeak = "她钢琴弹得相当专业。"
    ),

    Exercise(
        id = "u179_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pada musim ini harga tiket pesawat relatif jauh lebih murah.",
        targetHanzi = "这个 季节 机票 价格 相对 便宜 很多 。",
        targetPinyin = "Zhège jìjié jīpiào jiàgé xiāngduì piányi hěnduō .",
        wordChips = listOf("这个:Zhège", "季节:jìjié", "机票:jīpiào", "价格:jiàgé", "相对:xiāngduì", "便宜:piányi", "很多:hěnduō", "。:."),
        correctAnswer = "这个,季节,机票,价格,相对,便宜,很多,。",
        audioToSpeak = "这个季节机票价格相对便宜很多。"
    ),

    Exercise(
        id = "u179_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pekerjaan ini membutuhkan pengalaman yang cukup kaya.",
        targetHanzi = "这 项 工作 需要 相当 丰富 的 经验 。",
        targetPinyin = "Zhè xiàng gōngzuò xūyào xiāngdāng fēngfù de jīngyàn .",
        wordChips = listOf("这:Zhè", "项:xiàng", "工作:gōngzuò", "需要:xūyào", "相当:xiāngdāng", "丰富:fēngfù", "的:de", "经验:jīngyàn", "。:."),
        correctAnswer = "这,项,工作,需要,相当,丰富,的,经验,。",
        audioToSpeak = "这项工作需要相当丰富的经验。"
    )
)

val bab179Stage5Part2Exercises = listOf(
    Exercise(
        id = "u179_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相似",
        targetPinyin = "xiāngsì",
        targetTranslation = "mirip / serupa",
        correctAnswer = "mirip / serupa",
        audioToSpeak = "相似",
        pictureOptions = listOf(
            PictureOption("u179_s5_p2_opt1_1", "mirip / serupa", "", R.drawable.art_rel_couple, true),
            PictureOption("u179_s5_p2_opt1_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u179_s5_p2_opt1_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u179_s5_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u179_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "增强",
        targetPinyin = "zēngqiáng",
        targetTranslation = "memperkuat / meningkatkan",
        correctAnswer = "memperkuat / meningkatkan",
        audioToSpeak = "增强",
        pictureOptions = listOf(
            PictureOption("u179_s5_p2_opt2_1", "memperkuat / meningkatkan", "", R.drawable.art_pos_up, true),
            PictureOption("u179_s5_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u179_s5_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u179_s5_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u179_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u179_s5_p2_m3_1", "相当", "xiāngdāng", "cukup / lumayan / setara"),
            MatchPairItem("u179_s5_p2_m3_2", "相对", "xiāngduì", "relatif / berhadapan"),
            MatchPairItem("u179_s5_p2_m3_3", "相似", "xiāngsì", "mirip / serupa"),
            MatchPairItem("u179_s5_p2_m3_4", "增强", "zēngqiáng", "memperkuat / meningkatkan")
        )
    ),

    Exercise(
        id = "u179_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mirip / serupa",
        sentenceWithBlank = "相似 (________)",
        targetHanzi = "相似",
        targetPinyin = "xiāngsì",
        correctAnswer = "xiangsi",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "s", "e", "o", "u", "h", "t", "l"),
        audioToSpeak = "相似"
    ),

    Exercise(
        id = "u179_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperkuat / meningkatkan",
        sentenceWithBlank = "增强 (________)",
        targetHanzi = "增强",
        targetPinyin = "zēngqiáng",
        correctAnswer = "zengqiang",
        keyboardKeys = listOf("z", "e", "n", "g", "q", "i", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "增强"
    ),

    Exercise(
        id = "u179_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 两 座 城市 的 气候 和 风景 非常 相似 。",
        targetPinyin = "Zhè liǎng zuò chéngshì de qìhòu hé fēngjǐng fēicháng xiāngsì .",
        targetTranslation = "Iklim dan pemandangan kedua kota ini sangat mirip.",
        correctAnswer = "Iklim dan pemandangan kedua kota ini sangat mirip.",
        audioToSpeak = "这两座城市的气候和风景非常相似。",
        options = listOf(
            "Iklim dan pemandangan kedua kota ini sangat mirip.",
            "Kegiatan outbound ini bertujuan memperkuat kekompakan tim.",
            "Kualitas pelayanan hotel ini cukup memuaskan.",
            "Jalan di daerah ini relatif lebar dan tidak macet."
        )
    ),

    Exercise(
        id = "u179_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "坚持 每天 锻炼 可以 有效 增强 体质 。",
        targetPinyin = "Jiānchí měitiān duànliàn kěyǐ yǒuxiào zēngqiáng tǐzhì .",
        targetTranslation = "Rutin berolahraga setiap hari dapat meningkatkan kebugaran tubuh secara efektif.",
        correctAnswer = "Rutin berolahraga setiap hari dapat meningkatkan kebugaran tubuh secara efektif.",
        illustrationRes = 0,
        audioToSpeak = "坚持每天锻炼可以有效增强体质。",
        options = listOf(
            "Rutin berolahraga setiap hari dapat meningkatkan kebugaran tubuh secara efektif.",
            "Gaya penulisan kedua penulis itu agak mirip.",
            "Ia memiliki kemampuan analisis yang cukup tajam.",
            "Proses pendaftarannya relatif sederhana dan cepat."
        )
    ),

    Exercise(
        id = "u179_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Minat dan hobi kami berdua sangat mirip.",
        targetHanzi = "我们 俩 的 兴趣 爱好 很 相似 。",
        targetPinyin = "Wǒmen liǎ de xìngqù àihào hěn xiāngsì .",
        wordChips = listOf("我们:Wǒmen", "俩:liǎ", "的:de", "兴趣:xìngqù", "爱好:àihào", "很:hěn", "相似:xiāngsì", "。:."),
        correctAnswer = "我们,俩,的,兴趣,爱好,很,相似,。",
        illustrationRes = 0,
        audioToSpeak = "我们俩的兴趣爱好很相似。"
    ),

    Exercise(
        id = "u179_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Keberhasilan kali ini sangat memperkuat rasa percaya diri kami.",
        targetHanzi = "这 次 成功 极大地 增强 了 我们 的 信心 。",
        targetPinyin = "Zhè cì chénggōng jídàde zēngqiáng le wǒmen de xìnxīn .",
        wordChips = listOf("这:Zhè", "次:cì", "成功:chénggōng", "极大地:jídàde", "增强:zēngqiáng", "了:le", "我们:wǒmen", "的:de", "信心:xìnxīn", "。:."),
        correctAnswer = "这,次,成功,极大地,增强,了,我们,的,信心,。",
        audioToSpeak = "这次成功极大地增强了我们的信心。"
    ),

    Exercise(
        id = "u179_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak berkomunikasi membantu meningkatkan saling pengertian.",
        targetHanzi = "多 交流 有助于 增强 彼此 之间 的 了解 。",
        targetPinyin = "Duō jiāoliú yǒuzhùyú zēngqiáng bǐcǐ zhījiān de liǎojiě .",
        wordChips = listOf("多:Duō", "交流:jiāoliú", "有助于:yǒuzhùyú", "增强:zēngqiáng", "彼此:bǐcǐ", "之间:zhījiān", "的:de", "了解:liǎojiě", "。:."),
        correctAnswer = "多,交流,有助于,增强,彼此,之间,的,了解,。",
        audioToSpeak = "多交流有助于增强彼此之间的了解。"
    )
)
