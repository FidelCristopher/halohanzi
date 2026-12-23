package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab148Stage5Part1Exercises = listOf(
    Exercise(
        id = "u148_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "语文",
        targetPinyin = "yǔwén",
        targetTranslation = "bahasa dan sastra",
        correctAnswer = "bahasa dan sastra",
        audioToSpeak = "语文",
        pictureOptions = listOf(
            PictureOption("u148_s5_p1_opt1_1", "bahasa dan sastra", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u148_s5_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u148_s5_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u148_s5_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u148_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pelajaran bahasa dan sastra membantu siswa menumbuhkan kepekaan rasa bahasa.",
        targetHanzi = "语文 课 帮助 学生 培养 良好 语感 。",
        targetPinyin = "Yǔwén kè bāngzhù xuésheng péiyǎng liánghǎo yǔgǎn .",
        wordChips = listOf("语文:Yǔwén", "课:kè", "帮助:bāngzhù", "学生:xuésheng", "培养:péiyǎng", "良好:liánghǎo", "语感:yǔgǎn", "。:."),
        correctAnswer = "语文,课,帮助,学生,培养,良好,语感,。",
        audioToSpeak = "语文课帮助学生培养良好语感。"
    ),

    Exercise(
        id = "u148_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u148_s5_p1_m3_1", "语文", "yǔwén", "bahasa dan sastra"),
            MatchPairItem("u148_s5_p1_m3_2", "语音", "yǔyīn", "fonetik / suara ujaran"),
            MatchPairItem("u148_s5_p1_m3_3", "糟", "zāo", "buruk / kacau"),
            MatchPairItem("u148_s5_p1_m3_4", "阵", "zhèn", "satuan embusan / periode")
        )
    ),

    Exercise(
        id = "u148_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bahasa dan sastra",
        sentenceWithBlank = "语文 (________)",
        targetHanzi = "语文",
        targetPinyin = "yǔwén",
        correctAnswer = "yuwen",
        keyboardKeys = listOf("y", "u", "w", "e", "n", "i", "z", "a", "o", "h", "g", "s"),
        audioToSpeak = "语文"
    ),

    Exercise(
        id = "u148_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Teknologi pengenalan suara pintar kini membuat transkripsi wawancara jauh lebih cepat.",
        targetHanzi = "智能 语音 识别 技术 让 记录 更 高效 。",
        targetPinyin = "Zhìnéng yǔyīn shíbié jìshù ràng jìlù gèng gāoxiào .",
        wordChips = listOf("智能:Zhìnéng", "语音:yǔyīn", "识别:shíbié", "技术:jìshù", "让:ràng", "记录:jìlù", "更:gèng", "高效:gāoxiào", "。:."),
        correctAnswer = "智能,语音,识别,技术,让,记录,更,高效,。",
        illustrationRes = 0,
        audioToSpeak = "智能语音识别技术让记录更高效。"
    ),

    Exercise(
        id = "u148_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 的 语文 老师 讲课 生动 有趣 ， 全 班 都 喜欢 她 。",
        targetPinyin = "Wǒmen de yǔwén lǎoshī jiǎngkè shēngdòng yǒuqù , quán bān dōu xǐhuan tā .",
        targetTranslation = "Guru bahasa dan sastra kami mengajar dengan hidup dan menarik, sekelas menyukainya.",
        correctAnswer = "Wǒmen de yǔwén lǎoshī jiǎngkè shēngdòng yǒuqù , quán bān dōu xǐhuan tā .\n我们 的 语文 老师 讲课 生动 有趣 ， 全 班 都 喜欢 她 。",
        options = listOf(
            "Wǒmen de yǔwén lǎoshī jiǎngkè shēngdòng yǒuqù , quán bān dōu xǐhuan tā .\n我们 的 语文 老师 讲课 生动 有趣 ， 全 班 都 喜欢 她 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "我们的语文老师讲课生动有趣，全班都喜欢她。"
    ),

    Exercise(
        id = "u148_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "语音",
        targetPinyin = "yǔyīn",
        targetTranslation = "fonetik / suara ujaran",
        correctAnswer = "fonetik / suara ujaran",
        audioToSpeak = "语音",
        pictureOptions = listOf(
            PictureOption("u148_s5_p1_opt7_1", "fonetik / suara ujaran", "", R.drawable.art_body_ear, true),
            PictureOption("u148_s5_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u148_s5_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u148_s5_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u148_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "fonetik / suara ujaran",
        sentenceWithBlank = "语音 (________)",
        targetHanzi = "语音",
        targetPinyin = "yǔyīn",
        correctAnswer = "yuyin",
        keyboardKeys = listOf("y", "u", "i", "n", "w", "e", "z", "a", "o", "h", "g", "s"),
        audioToSpeak = "语音"
    ),

    Exercise(
        id = "u148_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat sibuk mengetik, kamu bisa mengirim pesan suara singkat kepada teman.",
        targetHanzi = "忙 时 可以 给 朋友 发 语音 消息 。",
        targetPinyin = "Máng shí kěyǐ gěi péngyou fā yǔyīn xiāoxi .",
        wordChips = listOf("忙:Máng", "时:shí", "可以:kěyǐ", "给:gěi", "朋友:péngyou", "发:fā", "语音:yǔyīn", "消息:xiāoxi", "。:."),
        correctAnswer = "忙,时,可以,给,朋友,发,语音,消息,。",
        audioToSpeak = "忙时可以给朋友发语音消息。"
    ),

    Exercise(
        id = "u148_s5_p1_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "打好 语音 基础 对 以后 的 口语 交流 至关重要 。",
        targetPinyin = "Dǎhǎo yǔyīn jīchǔ duì yǐhòu de kǒuyǔ jiāoliú zhìguānzhòngyào .",
        targetTranslation = "Membangun dasar fonetik yang kuat sangat krusial bagi komunikasi lisan di masa depan.",
        correctAnswer = "Dǎhǎo yǔyīn jīchǔ duì yǐhòu de kǒuyǔ jiāoliú zhìguānzhòngyào .\n打好 语音 基础 对 以后 的 口语 交流 至关重要 。",
        options = listOf(
            "Dǎhǎo yǔyīn jīchǔ duì yǐhòu de kǒuyǔ jiāoliú zhìguānzhòngyào .\n打好 语音 基础 对 以后 的 口语 交流 至关重要 。",
            "Jīntiān tiānqì hěn hǎo ， wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "打好语音基础对以后的口语交流至关重要。"
    )
)

val bab148Stage5Part2Exercises = listOf(
    Exercise(
        id = "u148_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "糟",
        targetPinyin = "zāo",
        targetTranslation = "buruk / kacau",
        correctAnswer = "buruk / kacau",
        audioToSpeak = "糟",
        pictureOptions = listOf(
            PictureOption("u148_s5_p2_opt1_1", "buruk / kacau", "", R.drawable.art_mod_wrong, true),
            PictureOption("u148_s5_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u148_s5_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u148_s5_p2_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u148_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Gawat, saya lupa menyimpan draf terjemahan yang baru saja diketik!",
        targetHanzi = "糟 了 ， 我 忘 了 保存 翻译 稿 ！",
        targetPinyin = "Zāo le , wǒ wàng le bǎocún fānyì gǎo !",
        wordChips = listOf("糟:Zāo", "了:le", "，:,", "我:wǒ", "忘:wàng", "了:le", "保存:bǎocún", "翻译:fānyì", "稿:gǎo", "！:!"),
        correctAnswer = "糟,了,，,我,忘,了,保存,翻译,稿,！",
        audioToSpeak = "糟了，我忘了保存翻译稿！"
    ),

    Exercise(
        id = "u148_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u148_s5_p2_m3_1", "糟", "zāo", "buruk / kacau"),
            MatchPairItem("u148_s5_p2_m3_2", "阵", "zhèn", "satuan embusan / periode"),
            MatchPairItem("u148_s5_p2_m3_3", "语文", "yǔwén", "bahasa dan sastra"),
            MatchPairItem("u148_s5_p2_m3_4", "语音", "yǔyīn", "fonetik / suara")
        )
    ),

    Exercise(
        id = "u148_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "buruk / kacau",
        sentenceWithBlank = "糟 (________)",
        targetHanzi = "糟",
        targetPinyin = "zāo",
        correctAnswer = "zao",
        keyboardKeys = listOf("z", "a", "o", "h", "e", "n", "y", "u", "w", "i", "g", "s"),
        audioToSpeak = "糟"
    ),

    Exercise(
        id = "u148_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Begitu pidato selesai, seluruh aula bergemuruh dengan tepuk tangan meriah.",
        targetHanzi = "演讲 结束 后 ， 全场 响起 一 阵 掌声 。",
        targetPinyin = "Yǎnjiǎng jiéshù hòu , quánchǎng xiǎngqǐ yí zhèn zhǎngshēng .",
        wordChips = listOf("演讲:Yǎnjiǎng", "结束:jiéshù", "后:hòu", "，:,", "全场:quánchǎng", "响起:xiǎngqǐ", "一:yí", "阵:zhèn", "掌声:zhǎngshēng", "。:."),
        correctAnswer = "演讲,结束,后,，,全场,响起,一,阵,掌声,。",
        illustrationRes = 0,
        audioToSpeak = "演讲结束后，全场响起一阵掌声。"
    ),

    Exercise(
        id = "u148_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 的 交通 状况 真 糟 ， 路上 堵 了 一 个 小时 。",
        targetPinyin = "Jīntiān de jiāotōng zhuàngkuàng zhēn zāo , lùshang dǔ le yí ge xiǎoshí .",
        targetTranslation = "Kondisi lalu lintas hari ini sungguh buruk, macet satu jam di jalan.",
        correctAnswer = "Jīntiān de jiāotōng zhuàngkuàng zhēn zāo , lùshang dǔ le yí ge xiǎoshí .\n今天 的 交通 状况 真 糟 ， 路上 堵 了 一 个 小时 。",
        options = listOf(
            "Jīntiān de jiāotōng zhuàngkuàng zhēn zāo , lùshang dǔ le yí ge xiǎoshí .\n今天 的 交通 状况 真 糟 ， 路上 堵 了 一 个 小时 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "今天的交通状况真糟，路上堵了一个小时。"
    ),

    Exercise(
        id = "u148_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "阵",
        targetPinyin = "zhèn",
        targetTranslation = "satuan embusan / periode",
        correctAnswer = "satuan embusan / periode",
        audioToSpeak = "阵",
        pictureOptions = listOf(
            PictureOption("u148_s5_p2_opt7_1", "satuan embusan / periode", "", R.drawable.art_weather_rain, true),
            PictureOption("u148_s5_p2_opt7_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u148_s5_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u148_s5_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u148_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "satuan embusan / periode",
        sentenceWithBlank = "阵 (________)",
        targetHanzi = "阵",
        targetPinyin = "zhèn",
        correctAnswer = "zhen",
        keyboardKeys = listOf("z", "h", "e", "n", "a", "o", "y", "u", "w", "i", "g", "s"),
        audioToSpeak = "阵"
    ),

    Exercise(
        id = "u148_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Embusan angin sejuk bertiup membawa aroma harum bunga musim semi.",
        targetHanzi = "一 阵 清风 吹 来 阵阵 花香 。",
        targetPinyin = "Yí zhèn qīngfēng chuī lái zhènzhèn huāxiāng .",
        wordChips = listOf("一:Yí", "阵:zhèn", "清风:qīngfēng", "吹:chuī", "来:lái", "阵阵:zhènzhèn", "花香:huāxiāng", "。:."),
        correctAnswer = "一,阵,清风,吹,来,阵阵,花香,。",
        audioToSpeak = "一阵清风吹来阵阵花香。"
    ),

    Exercise(
        id = "u148_s5_p2_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "刚才 下 了 一 阵 大雨 ， 现在 天空 已经 放晴 了 。",
        targetPinyin = "Gāngcái xià le yí zhèn dàyǔ , xiànzài tiānkōng yǐjīng fàngqíng le .",
        targetTranslation = "Tadi turun hujan deras sejenak, sekarang langit sudah kembali cerah.",
        correctAnswer = "Gāngcái xià le yí zhèn dàyǔ , xiànzài tiānkōng yǐjīng fàngqíng le .\n刚才 下 了 一 阵 大雨 ， 现在 天空 已经 放晴 了 。",
        options = listOf(
            "Gāngcái xià le yí zhèn dàyǔ , xiànzài tiānkōng yǐjīng fàngqíng le .\n刚才 下 了 一 阵 大雨 ， 现在 天空 已经 放晴 了 。",
            "Wǒmen xīngqītiān qù bó wù guǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "刚才下了一阵大雨，现在天空已经放晴了。"
    )
)
