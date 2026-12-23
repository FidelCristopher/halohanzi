package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab151Stage3Part1Exercises = listOf(
    Exercise(
        id = "u151_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "领先",
        targetPinyin = "lǐngxiān",
        targetTranslation = "unggul / memimpin",
        correctAnswer = "unggul / memimpin",
        audioToSpeak = "领先",
        pictureOptions = listOf(
            PictureOption("u151_s3_p1_opt1_1", "unggul / memimpin", "", R.drawable.art_eval_trophy, true),
            PictureOption("u151_s3_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u151_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u151_s3_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u151_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Teknologi energi terbarukan tim ini berada pada posisi unggul di dunia.",
        targetHanzi = "这 项 环保 技术 处于 世界 领先 水平 。",
        targetPinyin = "Zhè xiàng huánbǎo jìshù chǔyú shìjiè lǐngxiān shuǐpíng .",
        wordChips = listOf("这:Zhè", "项:xiàng", "环保:huánbǎo", "技术:jìshù", "处于:chǔyú", "世界:shìjiè", "领先:lǐngxiān", "水平:shuǐpíng", "。:."),
        correctAnswer = "这,项,环保,技术,处于,世界,领先,水平,。",
        audioToSpeak = "这项环保技术处于世界领先水平。"
    ),

    Exercise(
        id = "u151_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u151_s3_p1_m3_1", "领先", "lǐngxiān", "unggul / memimpin"),
            MatchPairItem("u151_s3_p1_m3_2", "领域", "lǐngyù", "bidang / ranah"),
            MatchPairItem("u151_s3_p1_m3_3", "确认", "quèrèn", "mengonfirmasi"),
            MatchPairItem("u151_s3_p1_m3_4", "认", "rèn", "mengenali")
        )
    ),

    Exercise(
        id = "u151_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "unggul / memimpin",
        sentenceWithBlank = "领先 (________)",
        targetHanzi = "领先",
        targetPinyin = "lǐngxiān",
        correctAnswer = "lingxian",
        keyboardKeys = listOf("l", "i", "n", "g", "x", "a", "y", "u", "q", "e", "r", "o"),
        audioToSpeak = "领先"
    ),

    Exercise(
        id = "u151_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia telah meneliti di bidang psikologi kognitif selama lebih dari sepuluh tahun.",
        targetHanzi = "她 在 认知 心理 领域 研究 了 十 余 年 。",
        targetPinyin = "Tā zài rènzhī xīnlǐ lǐngyù yánjiū le shí yú nián .",
        wordChips = listOf("她:Tā", "在:zài", "认知:rènzhī", "心理:xīnlǐ", "领域:lǐngyù", "研究:yánjiū", "了:le", "十:shí", "余:yú", "年:nián", "。:."),
        correctAnswer = "她,在,认知,心理,领域,研究,了,十,余,年,。",
        illustrationRes = 0,
        audioToSpeak = "她在认知心理领域研究了十余年。"
    ),

    Exercise(
        id = "u151_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "虽然 目前 暂时 领先 ， 我们 仍 不 能 放松 警惕 。",
        targetPinyin = "Suīrán mùqián zànshí lǐngxiān , wǒmen réng bù néng fàngsōng jǐngtì .",
        targetTranslation = "Meskipun saat ini unggul sementara, kita tetap tidak boleh lengah.",
        correctAnswer = "Suīrán mùqián zànshí lǐngxiān , wǒmen réng bù néng fàngsōng jǐngtì .\n虽然 目前 暂时 领先 ， 我们 仍 不 能 放松 警惕 。",
        options = listOf(
            "Suīrán mùqián zànshí lǐngxiān , wǒmen réng bù néng fàngsōng jǐngtì .\n虽然 目前 暂时 领先 ， 我们 仍 不 能 放松 警惕 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "虽然目前暂时领先，我们仍不能放松警惕。"
    ),

    Exercise(
        id = "u151_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "领域",
        targetPinyin = "lǐngyù",
        targetTranslation = "bidang / ranah",
        correctAnswer = "bidang / ranah",
        audioToSpeak = "领域",
        pictureOptions = listOf(
            PictureOption("u151_s3_p1_opt7_1", "bidang / ranah", "", R.drawable.art_edu_school, true),
            PictureOption("u151_s3_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u151_s3_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u151_s3_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u151_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bidang / ranah",
        sentenceWithBlank = "领域 (________)",
        targetHanzi = "领域",
        targetPinyin = "lǐngyù",
        correctAnswer = "lingyu",
        keyboardKeys = listOf("l", "i", "n", "g", "y", "u", "x", "a", "q", "e", "r", "o"),
        audioToSpeak = "领域"
    ),

    Exercise(
        id = "u151_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap bidang keilmuan memerlukan pemikiran kritis dan ketekunan belajar.",
        targetHanzi = "每 个 学术 领域 都 需要 专注 钻研 。",
        targetPinyin = "Měi ge xuéshù lǐngyù dōu xūyào zhuānzhù zuānyán .",
        wordChips = listOf("每:Měi", "个:ge", "学术:xuéshù", "领域:lǐngyù", "都:dōu", "需要:xūyào", "专注:zhuānzhù", "钻研:zuānyán", "。:."),
        correctAnswer = "每,个,学术,领域,都,需要,专注,钻研,。",
        audioToSpeak = "每个学术领域都需要专注钻研。"
    ),

    Exercise(
        id = "u151_s3_p1_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "持续 创新 使 该 团队 在 教育 科技 领域 保持 领先 。",
        targetPinyin = "Chíxù chuàngxīn shǐ gāi tuánduì zài jiàoyù kējì lǐngyù bǎochí lǐngxiān .",
        targetTranslation = "Inovasi berkelanjutan membuat tim tersebut tetap unggul di bidang teknologi pendidikan.",
        correctAnswer = "Chíxù chuàngxīn shǐ gāi tuánduì zài jiàoyù kējì lǐngyù bǎochí lǐngxiān .\n持续 创新 使 该 团队 在 教育 科技 领域 保持 领先 。",
        options = listOf(
            "Chíxù chuàngxīn shǐ gāi tuánduì zài jiàoyù kējì lǐngyù bǎochí lǐngxiān .\n持续 创新 使 该 团队 在 教育 科技 领域 保持 领先 。",
            "Jīntiān tiānqì hěn hǎo ， wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "持续创新使该团队在教育科技领域保持领先。"
    )
)

val bab151Stage3Part2Exercises = listOf(
    Exercise(
        id = "u151_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "确认",
        targetPinyin = "quèrèn",
        targetTranslation = "mengonfirmasi",
        correctAnswer = "mengonfirmasi",
        audioToSpeak = "确认",
        pictureOptions = listOf(
            PictureOption("u151_s3_p2_opt1_1", "mengonfirmasi", "", R.drawable.art_work_clipboard, true),
            PictureOption("u151_s3_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u151_s3_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u151_s3_p2_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u151_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum mengumpulkan lembar ujian, periksa kembali untuk mengonfirmasi semua jawaban.",
        targetHanzi = "交 卷 前 请 再三 确认 所有 答案 。",
        targetPinyin = "Jiāo juàn qián qǐng zàisān quèrèn suǒyǒu dá'àn .",
        wordChips = listOf("交:Jiāo", "卷:juàn", "前:qián", "请:qǐng", "再三:zàisān", "确认:quèrèn", "所有:suǒyǒu", "答案:dá'àn", "。:."),
        correctAnswer = "交,卷,前,请,再三,确认,所有,答案,。",
        audioToSpeak = "交卷前请再三确认所有答案。"
    ),

    Exercise(
        id = "u151_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u151_s3_p2_m3_1", "确认", "quèrèn", "mengonfirmasi"),
            MatchPairItem("u151_s3_p2_m3_2", "认", "rèn", "mengenali"),
            MatchPairItem("u151_s3_p2_m3_3", "领先", "lǐngxiān", "unggul / memimpin"),
            MatchPairItem("u151_s3_p2_m3_4", "领域", "lǐngyù", "bidang / ranah")
        )
    ),

    Exercise(
        id = "u151_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengonfirmasi",
        sentenceWithBlank = "确认 (________)",
        targetHanzi = "确认",
        targetPinyin = "quèrèn",
        correctAnswer = "queren",
        keyboardKeys = listOf("q", "u", "e", "r", "n", "l", "i", "g", "x", "a", "y", "o"),
        audioToSpeak = "确认"
    ),

    Exercise(
        id = "u151_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Meskipun sudah bertahun-tahun tidak bertemu, saya langsung mengenali suaranya.",
        targetHanzi = "多年 没 见 ， 我 一 听 就 认 出 她 了 。",
        targetPinyin = "Duōnián méi jiàn , wǒ yì tīng jiù rèn chū tā le .",
        wordChips = listOf("多年:Duōnián", "没:méi", "见:jiàn", "，:,", "我:wǒ", "一:yì", "听:tīng", "就:jiù", "认:rèn", "出:chū", "她:tā", "了:le", "。:."),
        correctAnswer = "多年,没,见,，,我,一,听,就,认,出,她,了,。",
        illustrationRes = 0,
        audioToSpeak = "多年没见，我一听就认出她了。"
    ),

    Exercise(
        id = "u151_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出发 前 请 再次 确认 护照 和 机票 是否 带 齐 。",
        targetPinyin = "Chūfā qián qǐng zàicì quèrèn hùzhào hé jīpiào shìfǒu dài qí .",
        targetTranslation = "Sebelum berangkat tolong konfirmasi lagi apakah paspor dan tiket pesawat sudah terbawa lengkap.",
        correctAnswer = "Chūfā qián qǐng zàicì quèrèn hùzhào hé jīpiào shìfǒu dài qí .\n出发 前 请 再次 确认 护照 和 机票 是否 带 齐 。",
        options = listOf(
            "Chūfā qián qǐng zàicì quèrèn hùzhào hé jīpiào shìfǒu dài qí .\n出发 前 请 再次 确认 护照 和 机票 是否 带 齐 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "出发前请再次确认护照和机票是否带齐。"
    ),

    Exercise(
        id = "u151_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "认",
        targetPinyin = "rèn",
        targetTranslation = "mengenali",
        correctAnswer = "mengenali",
        audioToSpeak = "认",
        pictureOptions = listOf(
            PictureOption("u151_s3_p2_opt7_1", "mengenali", "", R.drawable.art_two_friends, true),
            PictureOption("u151_s3_p2_opt7_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u151_s3_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u151_s3_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u151_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengenali",
        sentenceWithBlank = "认 (________)",
        targetHanzi = "认",
        targetPinyin = "rèn",
        correctAnswer = "ren",
        keyboardKeys = listOf("r", "e", "n", "q", "u", "l", "i", "g", "x", "a", "y", "o"),
        audioToSpeak = "认"
    ),

    Exercise(
        id = "u151_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah belajar HSK 5, saya dapat mengenali semakin banyak aksara Mandarin.",
        targetHanzi = "学 了 汉语 后 我 认 得 更多 汉字 了 。",
        targetPinyin = "Xué le Hànyǔ hòu wǒ rèn de gèngduō Hànzì le .",
        wordChips = listOf("学:Xué", "了:le", "汉语:Hànyǔ", "后:hòu", "我:wǒ", "认:rèn", "得:de", "更多:gèngduō", "汉字:Hànzì", "了:le", "。:."),
        correctAnswer = "学,了,汉语,后,我,认,得,更多,汉字,了,。",
        audioToSpeak = "学了汉语后我认得更多汉字了。"
    ),

    Exercise(
        id = "u151_s3_p2_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "仔细 辨认 之后 ， 我 确认 这 正是 去年 丢失 的 笔记 。",
        targetPinyin = "Zǐxì biànrèn zhīhòu , wǒ quèrèn zhè zhèngshì qùnián diūshī de bǐjì .",
        targetTranslation = "Setelah mengenali dengan teliti, saya memastikan ini memang catatan yang hilang tahun lalu.",
        correctAnswer = "Zǐxì biànrèn zhīhòu , wǒ quèrèn zhè zhèngshì qùnián diūshī de bǐjì .\n仔细 辨认 之后 ， 我 确认 这 正是 去年 丢失 的 笔记 。",
        options = listOf(
            "Zǐxì biànrèn zhīhòu , wǒ quèrèn zhè zhèngshì qùnián diūshī de bǐjì .\n仔细 辨认 之后 ， 我 确认 这 正是 去年 丢失 的 笔记 。",
            "Wǒmen xīngqītiān qù bó wù guǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "仔细辨认之后，我确认这正是去年丢失的笔记。"
    )
)
