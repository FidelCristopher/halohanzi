package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab154Stage3Part1Exercises = listOf(
    Exercise(
        id = "u154_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "级",
        targetPinyin = "jí",
        targetTranslation = "tingkat / level",
        correctAnswer = "tingkat / level",
        audioToSpeak = "级",
        pictureOptions = listOf(
            PictureOption("u154_s3_p1_opt1_1", "tingkat / level", "", R.drawable.art_pos_up, true),
            PictureOption("u154_s3_p1_opt1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u154_s3_p1_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u154_s3_p1_opt1_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u154_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "及格",
        targetPinyin = "jígé",
        targetTranslation = "lulus ujian",
        correctAnswer = "lulus ujian",
        audioToSpeak = "及格",
        pictureOptions = listOf(
            PictureOption("u154_s3_p1_opt2_1", "lulus ujian", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u154_s3_p1_opt2_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u154_s3_p1_opt2_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u154_s3_p1_opt2_4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),

    Exercise(
        id = "u154_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u154_s3_p1_m3_1", "级", "jí", "tingkat / level"),
            MatchPairItem("u154_s3_p1_m3_2", "及格", "jígé", "lulus ujian"),
            MatchPairItem("u154_s3_p1_m3_3", "纪录", "jìlù", "rekor prestasi"),
            MatchPairItem("u154_s3_p1_m3_4", "升级", "shēngjí", "naik tingkat / upgrade")
        )
    ),

    Exercise(
        id = "u154_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tingkat / level",
        sentenceWithBlank = "级 (________)",
        targetHanzi = "级",
        targetPinyin = "jí",
        correctAnswer = "ji",
        keyboardKeys = listOf("j", "i", "g", "e", "l", "u", "s", "h", "n", "a", "o", "c"),
        audioToSpeak = "级"
    ),

    Exercise(
        id = "u154_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lulus ujian",
        sentenceWithBlank = "及格 (________)",
        targetHanzi = "及格",
        targetPinyin = "jígé",
        correctAnswer = "jige",
        keyboardKeys = listOf("j", "i", "g", "e", "l", "u", "s", "h", "n", "a", "o", "c"),
        audioToSpeak = "及格"
    ),

    Exercise(
        id = "u154_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 已经 通过 了 汉语 水平 五 级 考试 。",
        targetPinyin = "Tā yǐjīng tōngguò le Hànyǔ shuǐpíng wǔ jí kǎoshì .",
        targetTranslation = "Ia sudah lulus ujian kemahiran bahasa Mandarin tingkat lima.",
        correctAnswer = "Tā yǐjīng tōngguò le Hànyǔ shuǐpíng wǔ jí kǎoshì .\n她 已经 通过 了 汉语 水平 五 级 考试 。",
        options = listOf(
            "Tā yǐjīng tōngguò le Hànyǔ shuǐpíng wǔ jí kǎoshì .\n她 已经 通过 了 汉语 水平 五 级 考试 。",
            "Wǒmen jīntiān wǎnshang zài jiā chī jiǎozi .\n我们 今天 晚上 在 家 吃 饺子 。",
            "Tā měi zhōu liù dōu qù yóuyǒngguǎn yóuyǒng .\n他 每 周 六 都 去 游泳馆 游泳 。"
        ),
        audioToSpeak = "她已经通过了汉语水平五级考试。"
    ),

    Exercise(
        id = "u154_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "只要 认真 复习 ， 这 次 期末 考试 一定 能 及格 。",
        targetPinyin = "Zhǐyào rènzhēn fùxí , zhè cì qīmò kǎoshì yídìng néng jígé .",
        targetTranslation = "Asalkan giat mengulang pelajaran, ujian akhir kali ini pasti bisa lulus.",
        correctAnswer = "Zhǐyào rènzhēn fùxí , zhè cì qīmò kǎoshì yídìng néng jígé .\n只要 认真 复习 ， 这 次 期末 考试 一定 能 及格 。",
        options = listOf(
            "Zhǐyào rènzhēn fùxí , zhè cì qīmò kǎoshì yídìng néng jígé .\n只要 认真 复习 ， 这 次 期末 考试 一定 能 及格 。",
            "Jīntiān wàimiàn de fēng hěn dà , duō chuān yīfu .\n今天 外面 的 风 很 大 ， 多 穿 衣服 。",
            "Wǒ zài lóuxià de shūdiàn mǎi le liǎng běn shū .\n我 在 楼下 的 书店 买 了 两 本 书 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "只要认真复习，这次期末考试一定能及格。"
    ),

    Exercise(
        id = "u154_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Batas nilai kelulusan ujian profesional ini adalah enam puluh poin.",
        targetHanzi = "这 项 专业 考试 的 及格 线 是 六十 分 。",
        targetPinyin = "Zhè xiàng zhuānyè kǎoshì de jígé xiàn shì liùshí fēn .",
        wordChips = listOf("这:Zhè", "项:xiàng", "专业:zhuānyè", "考试:kǎoshì", "的:de", "及格:jígé", "线:xiàn", "是:shì", "六十:liùshí", "分:fēn", "。:."),
        correctAnswer = "这,项,专业,考试,的,及格,线,是,六十,分,。",
        illustrationRes = 0,
        audioToSpeak = "这项专业考试的及格线是六十分。"
    ),

    Exercise(
        id = "u154_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pelatihan bahasa Mandarin di sekolah ini dibagi menjadi enam tingkatan.",
        targetHanzi = "这 所 学校 的 汉语 课程 分 为 六 级 。",
        targetPinyin = "Zhè suǒ xuéxiào de Hànyǔ kèchéng fēn wéi liù jí .",
        wordChips = listOf("这:Zhè", "所:suǒ", "学校:xuéxiào", "的:de", "汉语:Hànyǔ", "课程:kèchéng", "分:fēn", "为:wéi", "六:liù", "级:jí", "。:."),
        correctAnswer = "这,所,学校,的,汉语,课程,分,为,六,级,。",
        audioToSpeak = "这所学校的汉语课程分为六级。"
    ),

    Exercise(
        id = "u154_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua mahasiswa di kelas kami berhasil lulus ujian matematika ini.",
        targetHanzi = "我们 班 所有 同学 这次 数学 都 及格 了 。",
        targetPinyin = "Wǒmen bān suǒyǒu tóngxué zhècì shùxué dōu jígé le .",
        wordChips = listOf("我们:Wǒmen", "班:bān", "所有:suǒyǒu", "同学:tóngxué", "这次:zhècì", "数学:shùxué", "都:dōu", "及格:jígé", "了:le", "。:."),
        correctAnswer = "我们,班,所有,同学,这次,数学,都,及格,了,。",
        audioToSpeak = "我们班所有同学这次数学都及格了。"
    )
)

val bab154Stage3Part2Exercises = listOf(
    Exercise(
        id = "u154_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "纪录",
        targetPinyin = "jìlù",
        targetTranslation = "rekor prestasi",
        correctAnswer = "rekor prestasi",
        audioToSpeak = "纪录",
        pictureOptions = listOf(
            PictureOption("u154_s3_p2_opt1_1", "rekor prestasi", "", R.drawable.art_eval_trophy, true),
            PictureOption("u154_s3_p2_opt1_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u154_s3_p2_opt1_3", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u154_s3_p2_opt1_4", "gelas", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u154_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "升级",
        targetPinyin = "shēngjí",
        targetTranslation = "naik tingkat / upgrade",
        correctAnswer = "naik tingkat / upgrade",
        audioToSpeak = "升级",
        pictureOptions = listOf(
            PictureOption("u154_s3_p2_opt2_1", "naik tingkat / upgrade", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u154_s3_p2_opt2_2", "restoran", "", R.drawable.art_food_restaurant, false),
            PictureOption("u154_s3_p2_opt2_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u154_s3_p2_opt2_4", "matahari pagi", "", R.drawable.art_sun_morning, false)
        )
    ),

    Exercise(
        id = "u154_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u154_s3_p2_m3_1", "纪录", "jìlù", "rekor prestasi"),
            MatchPairItem("u154_s3_p2_m3_2", "升级", "shēngjí", "naik tingkat / upgrade"),
            MatchPairItem("u154_s3_p2_m3_3", "级", "jí", "tingkat / level"),
            MatchPairItem("u154_s3_p2_m3_4", "及格", "jígé", "lulus ujian")
        )
    ),

    Exercise(
        id = "u154_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rekor prestasi",
        sentenceWithBlank = "纪录 (________)",
        targetHanzi = "纪录",
        targetPinyin = "jìlù",
        correctAnswer = "jilu",
        keyboardKeys = listOf("j", "i", "l", "u", "s", "h", "e", "n", "g", "a", "o", "c"),
        audioToSpeak = "纪录"
    ),

    Exercise(
        id = "u154_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "naik tingkat / upgrade",
        sentenceWithBlank = "升级 (________)",
        targetHanzi = "升级",
        targetPinyin = "shēngjí",
        correctAnswer = "shengji",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "j", "i", "l", "u", "a", "o", "c"),
        audioToSpeak = "升级"
    ),

    Exercise(
        id = "u154_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这位 运动员 在 决赛 中 打破 了 校 纪录 。",
        targetPinyin = "Zhèwèi yùndòngyuán zài juésài zhōng dǎpò le xiào jìlù .",
        targetTranslation = "Atlet ini memecahkan rekor sekolah pada babak final.",
        correctAnswer = "Zhèwèi yùndòngyuán zài juésài zhōng dǎpò le xiào jìlù .\n这位 运动员 在 决赛 中 打破 了 校 纪录 。",
        options = listOf(
            "Zhèwèi yùndòngyuán zài juésài zhōng dǎpò le xiào jìlù .\n这位 运动员 在 决赛 中 打破 了 校 纪录 。",
            "Bàba měitiān zǎoshang dōu hē yì bēi rè chá .\n爸爸 每天 早上 都 喝 一 杯 热 茶 。",
            "Tāmen jìhuà xià gè yuè qù Běijīng lǚyóu .\n他们 计划 下 个 月 去 北京 旅游 。"
        ),
        audioToSpeak = "这位运动员在决赛中打破了校纪录。"
    ),

    Exercise(
        id = "u154_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "为了 提高 效率 ， 公司 决定 全面 升级 办公 系统 。",
        targetPinyin = "Wèile tígāo xiàolǜ , gōngsī juédìng quánmiàn shēngjí bàngōng xìtǒng .",
        targetTranslation = "Demi meningkatkan efisiensi, perusahaan memutuskan memutakhirkan sistem kantor secara menyeluruh.",
        correctAnswer = "Wèile tígāo xiàolǜ , gōngsī juédìng quánmiàn shēngjí bàngōng xìtǒng .\n为了 提高 效率 ， 公司 决定 全面 升级 办公 系统 。",
        options = listOf(
            "Wèile tígāo xiàolǜ , gōngsī juédìng quánmiàn shēngjí bàngōng xìtǒng .\n为了 提高 效率 ， 公司 决定 全面 升级 办公 系统 。",
            "Wǒ zài chāoshì mǎi le píngguǒ hé xiāngjiāo .\n我 在 超市 买 了 苹果 和 香蕉 。",
            "Mèimei zhèngzài fángjiān lǐ liànxí tán gāngqín .\n妹妹 正在 房间 里 练习 弹 钢琴 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "为了提高效率，公司决定全面升级办公系统。"
    ),

    Exercise(
        id = "u154_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah aplikasi dimutakhirkan, kecepatan muatnya menjadi jauh lebih lancar.",
        targetHanzi = "软件 升级 之后 ， 运行 速度 明显 变 快 了 。",
        targetPinyin = "Ruǎnjiàn shēngjí zhīhòu , yùnxíng sùdù míngxiǎn biàn kuài le .",
        wordChips = listOf("软件:Ruǎnjiàn", "升级:shēngjí", "之后:zhīhòu", "，:,", "运行:yùnxíng", "速度:sùdù", "明显:míngxiǎn", "变:biàn", "快:kuài", "了:le", "。:."),
        correctAnswer = "软件,升级,之后,，,运行,速度,明显,变,快,了,。",
        illustrationRes = 0,
        audioToSpeak = "软件升级之后，运行速度明显变快了。"
    ),

    Exercise(
        id = "u154_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia berhasil menciptakan rekor nilai tertinggi baru dalam sejarah lomba ini.",
        targetHanzi = "她 创造 了 这 项 比赛 的 最高 纪录 。",
        targetPinyin = "Tā chuàngzào le zhè xiàng bǐsài de zuìgāo jìlù .",
        wordChips = listOf("她:Tā", "创造:chuàngzào", "了:le", "这:zhè", "项:xiàng", "比赛:bǐsài", "的:de", "最高:zuìgāo", "纪录:jìlù", "。:."),
        correctAnswer = "她,创造,了,这,项,比赛,的,最高,纪录,。",
        audioToSpeak = "她创造了这项比赛的最高纪录。"
    ),

    Exercise(
        id = "u154_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Peralatan laboratorium universitas baru saja ditingkatkan bulan lalu.",
        targetHanzi = "大学 实验室 的 设备 上 个 月 刚 升级 。",
        targetPinyin = "Dàxué shíyànshì de shèbèi shàng ge yuè gāng shēngjí .",
        wordChips = listOf("大学:Dàxué", "实验室:shíyànshì", "的:de", "设备:shèbèi", "上:shàng", "个:ge", "月:yuè", "刚:gāng", "升级:shēngjí", "。:."),
        correctAnswer = "大学,实验室,的,设备,上,个,月,刚,升级,。",
        audioToSpeak = "大学实验室的设备上个月刚升级。"
    )
)
