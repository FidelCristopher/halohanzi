package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 76: Internet, Aplikasi & Komunikasi Digital - STAGE 1
// =========================================================================

val bab76Stage1Part1Exercises = listOf(
    Exercise(
        id = "u76_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "点名",
        targetPinyin = "diǎnmíng",
        targetTranslation = "memanggil absen",
        correctAnswer = "memanggil absen",
        audioToSpeak = "点名",
        pictureOptions = listOf(
            PictureOption("u76_s1_p1_opt1_1", "memanggil absen", "", R.drawable.art_edu_classroom, true),
            PictureOption("u76_s1_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u76_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u76_s1_p1_opt1_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u76_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum kelas daring dimulai guru memanggil absen terlebih dahulu.",
        targetHanzi = "线上 课程 开始 前 老师 会 先 点名",
        targetPinyin = "Xiànshàng kèchéng kāishǐ qián lǎoshī huì xiān diǎnmíng",
        wordChips = listOf("线上:Xiànshàng", "课程:kèchéng", "开始:kāishǐ", "前:qián", "老师:lǎoshī", "会:huì", "先:xiān", "点名:diǎnmíng"),
        correctAnswer = "线上,课程,开始,前,老师,会,先,点名",
        audioToSpeak = "线上课程开始前老师会先点名。"
    ),

    Exercise(
        id = "u76_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u76_s1_p1_m3_1", "点名", "diǎnmíng", "memanggil absen"),
            MatchPairItem("u76_s1_p1_m3_2", "短信", "duǎnxìn", "pesan singkat / SMS"),
            MatchPairItem("u76_s1_p1_m3_3", "通知", "tōngzhī", "pemberitahuan"),
            MatchPairItem("u76_s1_p1_m3_4", "手机", "shǒujī", "ponsel")
        )
    ),

    Exercise(
        id = "u76_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memanggil absen",
        sentenceWithBlank = "点名 (________)",
        targetHanzi = "点名",
        targetPinyin = "diǎnmíng",
        correctAnswer = "dianming",
        keyboardKeys = listOf("d", "i", "a", "n", "m", "g", "e", "o", "u", "b", "h", "j"),
        audioToSpeak = "点名"
    ),

    Exercise(
        id = "u76_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya menerima pesan singkat pemberitahuan paket kurir sudah tiba.",
        targetHanzi = "我 收到 了 一条 快递 到达 的 手机 短信",
        targetPinyin = "Wǒ shōudào le yìtiáo kuàidì dàodá de shǒujī duǎnxìn",
        wordChips = listOf("我:Wǒ", "收到:shōudào", "了:le", "一条:yìtiáo", "快递:kuàidì", "到达:dàodá", "的:de", "手机:shǒujī", "短信:duǎnxìn"),
        correctAnswer = "我,收到,了,一条,快递,到达,的,手机,短信",
        illustrationRes = 0,
        audioToSpeak = "我收到了一条快递到达的手机短信。"
    ),

    Exercise(
        id = "u76_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "如果 没 接 电话 ， 请 给 我 发 短信 。",
        targetPinyin = "Rúguǒ méi jiē diànhuà , qǐng gěi wǒ fā duǎnxìn .",
        targetTranslation = "Jika nanti tidak sempat menjawab telepon, silakan kirim pesan singkat.",
        correctAnswer = "Rúguǒ méi jiē diànhuà , qǐng gěi wǒ fā duǎnxìn .\n如果 没 接 电话 ， 请 给 我 发 短信 。",
        options = listOf(
            "Rúguǒ méi jiē diànhuà , qǐng gěi wǒ fā duǎnxìn .\n如果 没 接 电话 ， 请 给 我 发 短信 。",
            "Rúguǒ míngtiān xià yǔ , qǐng jìde dài yǔsǎn .\n如果 明天 下 雨 ， 请 记得 带 雨伞 。",
            "Rúguǒ dùzi è le , qǐng xiān chī diǎn miànbāo .\n如果 肚子 饿 了 ， 请 先 吃 点 面包 。"
        ),
        audioToSpeak = "如果没接电话，请给我发短信。"
    ),

    Exercise(
        id = "u76_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "短信",
        targetPinyin = "duǎnxìn",
        targetTranslation = "pesan singkat",
        correctAnswer = "pesan singkat",
        audioToSpeak = "短信",
        pictureOptions = listOf(
            PictureOption("u76_s1_p1_opt7_1", "pesan singkat", "", R.drawable.art_edu_notebook, true),
            PictureOption("u76_s1_p1_opt7_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u76_s1_p1_opt7_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u76_s1_p1_opt7_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u76_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pesan singkat / SMS",
        sentenceWithBlank = "短信 (________)",
        targetHanzi = "短信",
        targetPinyin = "duǎnxìn",
        correctAnswer = "duanxin",
        keyboardKeys = listOf("d", "u", "a", "n", "x", "i", "e", "o", "b", "g", "h", "j"),
        audioToSpeak = "短信"
    ),

    Exercise(
        id = "u76_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pimpinan menyebut nama memuji rekan yang paling berprestasi.",
        targetHanzi = "经理 在 会上 点名 表扬 了 优秀 的 员工",
        targetPinyin = "Jīnglǐ zài huìshàng diǎnmíng biǎoyáng le yōuxiù de yuángōng",
        wordChips = listOf("经理:Jīnglǐ", "在:zài", "会上:huìshàng", "点名:diǎnmíng", "表扬:biǎoyáng", "了:le", "优秀:yōuxiù", "的:de", "员工:yuángōng"),
        correctAnswer = "经理,在,会上,点名,表扬,了,优秀,的,员工",
        audioToSpeak = "经理在会上点名表扬了优秀的员工。"
    ),

    Exercise(
        id = "u76_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u76_s1_p1_m10_1", "点名", "diǎnmíng", "memanggil absen"),
            MatchPairItem("u76_s1_p1_m10_2", "短信", "duǎnxìn", "pesan singkat"),
            MatchPairItem("u76_s1_p1_m10_3", "表扬", "biǎoyáng", "memuji"),
            MatchPairItem("u76_s1_p1_m10_4", "收到", "shōudào", "menerima")
        )
    )
)

val bab76Stage1Part2Exercises = listOf(
    Exercise(
        id = "u76_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "互联网",
        targetPinyin = "hùliánwǎng",
        targetTranslation = "internet",
        correctAnswer = "internet",
        audioToSpeak = "互联网",
        pictureOptions = listOf(
            PictureOption("u76_s1_p2_opt1_1", "internet", "", R.drawable.art_work_office, true),
            PictureOption("u76_s1_p2_opt1_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u76_s1_p2_opt1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u76_s1_p2_opt1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u76_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Internet membuat komunikasi antarnegara menjadi makin cepat dan praktis.",
        targetHanzi = "互联网 让 世界各地 的 交流 变得 更加 便捷",
        targetPinyin = "Hùliánwǎng ràng shìjiègèdì de jiāoliú biànde gèngjiā biànjié",
        wordChips = listOf("互联网:Hùliánwǎng", "让:ràng", "世界各地:shìjiègèdì", "的:de", "交流:jiāoliú", "变得:biànde", "更加:gèngjiā", "便捷:biànjié"),
        correctAnswer = "互联网,让,世界各地,的,交流,变得,更加,便捷",
        audioToSpeak = "互联网让世界各地的交流变得更加便捷。"
    ),

    Exercise(
        id = "u76_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u76_s1_p2_m3_1", "互联网", "hùliánwǎng", "internet"),
            MatchPairItem("u76_s1_p2_m3_2", "接着", "jiēzhe", "lalu / melanjutkan"),
            MatchPairItem("u76_s1_p2_m3_3", "便捷", "biànjié", "praktis / cepat"),
            MatchPairItem("u76_s1_p2_m3_4", "讨论", "tǎolùn", "berdiskusi")
        )
    ),

    Exercise(
        id = "u76_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "internet",
        sentenceWithBlank = "互联网 (________)",
        targetHanzi = "互联网",
        targetPinyin = "hùliánwǎng",
        correctAnswer = "hulianwang",
        keyboardKeys = listOf("h", "u", "l", "i", "a", "n", "w", "g", "e", "o", "b", "d"),
        audioToSpeak = "互联网"
    ),

    Exercise(
        id = "u76_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah istirahat sebentar mari kita melanjutkan pembahasan topik berikutnya.",
        targetHanzi = "休息 十分钟 后 我们 接着 讨论 下一个 话题",
        targetPinyin = "Xiūxi shífēnzhōng hòu wǒmen jiēzhe tǎolùn xiàyíge huàtí",
        wordChips = listOf("休息:Xiūxi", "十分钟:shífēnzhōng", "后:hòu", "我们:wǒmen", "接着:jiēzhe", "讨论:tǎolùn", "下一个:xiàyíge", "话题:huàtí"),
        correctAnswer = "休息,十分钟,后,我们,接着,讨论,下一个,话题",
        illustrationRes = 0,
        audioToSpeak = "休息十分钟后，我们接着讨论下一个话题。"
    ),

    Exercise(
        id = "u76_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 看完 消息 ， 接着 就 回复 了 邮件 。",
        targetPinyin = "Tā kànwán xiāoxi , jiēzhe jiù huífù le yóujiàn .",
        targetTranslation = "Dia selesai membaca pesan lalu segera membalas surat elektronik.",
        correctAnswer = "Tā kànwán xiāoxi , jiēzhe jiù huífù le yóujiàn .\n她 看完 消息 ， 接着 就 回复 了 邮件 。",
        options = listOf(
            "Tā kànwán xiāoxi , jiēzhe jiù huífù le yóujiàn .\n她 看完 消息 ， 接着 就 回复 了 邮件 。",
            "Tā zǒujìn chúfáng , zhǔnbèi zuò yídùn fēngshèng wǎncān .\n她 走进 厨房 ， 准备 做 一顿 丰盛 晚餐 。",
            "Tā dǎkāi chuānghu , xīnshǎng wàimiàn měilì qiūtiān jǐngsè .\n她 打开 窗户 ， 欣赏 外面 美丽 秋天 景色 。"
        ),
        audioToSpeak = "她看完消息，接着就回复了邮件。"
    ),

    Exercise(
        id = "u76_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "接着",
        targetPinyin = "jiēzhe",
        targetTranslation = "lalu / melanjutkan",
        correctAnswer = "lalu / melanjutkan",
        audioToSpeak = "接着",
        pictureOptions = listOf(
            PictureOption("u76_s1_p2_opt7_1", "lalu / melanjutkan", "", R.drawable.art_pos_front, true),
            PictureOption("u76_s1_p2_opt7_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u76_s1_p2_opt7_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u76_s1_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u76_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lalu / melanjutkan",
        sentenceWithBlank = "接着 (________)",
        targetHanzi = "接着",
        targetPinyin = "jiēzhe",
        correctAnswer = "jiezhe",
        keyboardKeys = listOf("j", "i", "e", "z", "h", "a", "o", "u", "b", "d", "g", "l"),
        audioToSpeak = "接着"
    ),

    Exercise(
        id = "u76_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Melalui internet kita bisa mencari berbagai materi belajar secara bebas.",
        targetHanzi = "通过 互联网 我们 可以 随时 查找 学习 资料",
        targetPinyin = "Tōngguò hùliánwǎng wǒmen kěyǐ suíshí cházhǎo xuéxí zīliào",
        wordChips = listOf("通过:Tōngguò", "互联网:hùliánwǎng", "我们:wǒmen", "可以:kěyǐ", "随时:suíshí", "查找:cházhǎo", "学习:xuéxí", "资料:zīliào"),
        correctAnswer = "通过,互联网,我们,可以,随时,查找,学习,资料",
        audioToSpeak = "通过互联网我们可以随时查找学习资料。"
    ),

    Exercise(
        id = "u76_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u76_s1_p2_m10_1", "点名", "diǎnmíng", "memanggil absen"),
            MatchPairItem("u76_s1_p2_m10_2", "短信", "duǎnxìn", "pesan singkat"),
            MatchPairItem("u76_s1_p2_m10_3", "互联网", "hùliánwǎng", "internet"),
            MatchPairItem("u76_s1_p2_m10_4", "接着", "jiēzhe", "lalu / melanjutkan")
        )
    )
)
