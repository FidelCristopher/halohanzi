package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab43Stage2Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (新闻 -> berita)
    Exercise(
        id = "u43_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新闻",
        targetPinyin = "xīnwén",
        targetTranslation = "berita",
        correctAnswer = "berita",
        audioToSpeak = "新闻",
        pictureOptions = listOf(
            PictureOption("u43_s2_p1_opt1", "berita", "", R.drawable.ic_hobby_tv, true),
            PictureOption("u43_s2_p1_opt2", "surat", "", R.drawable.art_edu_notebook, false),
            PictureOption("u43_s2_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u43_s2_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Tiap malam sekeluarga menonton berita TV.)
    Exercise(
        id = "u43_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tiap malam sekeluarga menonton siaran berita TV.",
        targetHanzi = "每天 晚上 一家 人 收看 电视 新闻 。",
        targetPinyin = "Měitiān wǎnshang yìjiā rén shōukàn diànshì xīnwén .",
        wordChips = listOf("每天:měitiān", "晚上:wǎnshang", "一家:yìjiā", "人:rén", "收看:shōukàn", "电视:diànshì", "新闻:xīnwén", "。:."),
        correctAnswer = "每天,晚上,一家,人,收看,电视,新闻,。",
        audioToSpeak = "每天晚上七点全家人都会收看全国电视新闻。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Berita & Surat)
    Exercise(
        id = "u43_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s2_p1_m1", "新闻", "xīnwén", "berita / warta"),
            MatchPairItem("u43_s2_p1_m2", "信", "xìn", "surat pos"),
            MatchPairItem("u43_s2_p1_m3", "电视", "diànshì", "televisi"),
            MatchPairItem("u43_s2_p1_m4", "手写", "shǒuxiě", "tulisan tangan")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (berita -> xīnwén)
    Exercise(
        id = "u43_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berita",
        sentenceWithBlank = "新闻 (________)",
        targetHanzi = "新闻",
        targetPinyin = "xīnwén",
        correctAnswer = "xinwen",
        keyboardKeys = listOf("x", "i", "n", "w", "e", "a", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "新闻"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u43_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia menerima surat yang dikirim dari sahabatnya.",
        targetHanzi = "他 收到 了 好友 寄 来 的 信 。",
        targetPinyin = "Tā shōudào le hǎoyǒu jì lái de xìn .",
        wordChips = listOf("他:tā", "收到:shōudào", "了:le", "好友:hǎoyǒu", "寄:jì", "来:lái", "的:de", "信:xìn", "。:."),
        correctAnswer = "他,收到,了,好友,寄,来,的,信,。",
        illustrationRes = 0,
        audioToSpeak = "他收到了一封从远方好友那里寄来的手写信。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u43_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "广播 新闻 播报 了 今天 的 天气 。",
        targetPinyin = "Guǎngbō xīnwén bōbào le jīntiān de tiānqì .",
        targetTranslation = "Berita radio menyiarkan cuaca hari ini.",
        correctAnswer = "Guǎngbō xīnwén bōbào le jīntiān de tiānqì .\n广播 新闻 播报 了 今天 的 天气 。",
        options = listOf(
            "Guǎngbō xīnwén bōbào le jīntiān de tiānqì .\n广播 新闻 播报 了 今天 的 天气 。",
            "Diànshì bàodào bōfā le zuóyè de zhànkuàng .\n电视 报道 播发 了 昨夜 的 战况 。",
            "Wǎngluò méitǐ tuīsòng le tūfā de xiāoxi .\n网络 媒体 推送 了 突发 的 消息 。"
        ),
        audioToSpeak = "广播新闻播报了今天的天气。"
    ),

    // 7. Soal 7: Pilihan Gambar (信 -> surat)
    Exercise(
        id = "u43_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "信",
        targetPinyin = "xìn",
        targetTranslation = "surat pos",
        correctAnswer = "surat pos",
        audioToSpeak = "信",
        pictureOptions = listOf(
            PictureOption("u43_s2_p1_opt7_1", "surat pos", "", R.drawable.art_edu_notebook, true),
            PictureOption("u43_s2_p1_opt7_2", "telepon", "", R.drawable.ic_comm_phone, false),
            PictureOption("u43_s2_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u43_s2_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (surat -> xìn)
    Exercise(
        id = "u43_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "surat pos",
        sentenceWithBlank = "信 (________)",
        targetHanzi = "信",
        targetPinyin = "xìn",
        correctAnswer = "xin",
        keyboardKeys = listOf("x", "i", "n", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "信"
    ),

    // 9. Soal 9: Susun Kalimat (Saya ingin membalas sepucuk surat untuk guru.)
    Exercise(
        id = "u43_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya ingin menulis sepucuk surat balasan untuk guru.",
        targetHanzi = "我 想 给 老师 写 一 封 回信 。",
        targetPinyin = "Wǒ xiǎng gěi lǎoshī xiě yì fēng huíxìn .",
        wordChips = listOf("我:wǒ", "想:xiǎng", "给:gěi", "老师:lǎoshī", "写:xiě", "一:yì", "封:fēng", "回信:huíxìn", "。:."),
        correctAnswer = "我,想,给,老师,写,一,封,回信,。",
        audioToSpeak = "我想给老师写一封回信。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Berita & Surat)
    Exercise(
        id = "u43_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s2_p1_m10_1", "新闻", "xīnwén", "berita"),
            MatchPairItem("u43_s2_p1_m10_2", "信", "xìn", "surat"),
            MatchPairItem("u43_s2_p1_m3", "收看", "shōukàn", "menonton"),
            MatchPairItem("u43_s2_p1_m4", "回信", "huíxìn", "surat balasan")
        )
    )
)

val bab43Stage2Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (邮件 -> email)
    Exercise(
        id = "u43_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "邮件",
        targetPinyin = "yóujiàn",
        targetTranslation = "email",
        correctAnswer = "email",
        audioToSpeak = "邮件",
        pictureOptions = listOf(
            PictureOption("u43_s2_p2_opt1", "email", "", R.drawable.art_work_computer, true),
            PictureOption("u43_s2_p2_opt2", "surat", "", R.drawable.art_edu_notebook, false),
            PictureOption("u43_s2_p2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u43_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Kemarin saya menulis sepucuk surat untuk guru.)
    Exercise(
        id = "u43_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kemarin saya menulis sepucuk surat untuk guru.",
        targetHanzi = "昨天 我 给 老师 写 了 一 封 信 。",
        targetPinyin = "Zuótiān wǒ gěi lǎoshī xiě le yì fēng xìn .",
        wordChips = listOf("昨天:zuótiān", "我:wǒ", "给:gěi", "老师:lǎoshī", "写:xiě", "了:le", "一:yì", "封:fēng", "信:xìn", "。:."),
        correctAnswer = "昨天,我,给,老师,写,了,一,封,信,。",
        audioToSpeak = "我昨天给以前的老师写了一封信。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Satuan Surat & Surel)
    Exercise(
        id = "u43_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s2_p2_m1", "封", "fēng", "pucuk (satuan)"),
            MatchPairItem("u43_s2_p2_m2", "邮件", "yóujiàn", "email / surel"),
            MatchPairItem("u43_s2_p2_m3", "附件", "fùjiàn", "lampiran berkas"),
            MatchPairItem("u43_s2_p2_m4", "发送", "fāsòng", "mengirim")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (pucuk surat -> fēng)
    Exercise(
        id = "u43_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pucuk (satuan surat)",
        sentenceWithBlank = "封 (________)",
        targetHanzi = "封",
        targetPinyin = "fēng",
        correctAnswer = "feng",
        keyboardKeys = listOf("f", "e", "n", "g", "a", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "封"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u43_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Data penting tolong kirimkan lewat email kepada saya.",
        targetHanzi = "重要 资料 请 发 电子 邮件 给我 。",
        targetPinyin = "Zhòngyào zīliào qǐng fā diànzǐ yóujiàn gěiwǒ .",
        wordChips = listOf("重要:zhòngyào", "资料:zīliào", "请:qǐng", "发:fā", "电子:diànzǐ", "邮件:yóujiàn", "给我:gěiwǒ", "。:."),
        correctAnswer = "重要,资料,请,发,电子,邮件,给我,。",
        illustrationRes = 0,
        audioToSpeak = "重要的数据资料请发电子邮件给我。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u43_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 刚 给 经理 发 了 一 封 邮件 。",
        targetPinyin = "Wǒ gāng gěi jīnglǐ fā le yì fēng yóujiàn .",
        targetTranslation = "Saya baru saja mengirim sepucuk email ke manajer.",
        correctAnswer = "Wǒ gāng gěi jīnglǐ fā le yì fēng yóujiàn .\n我 刚 给 经理 发 了 一 封 邮件 。",
        options = listOf(
            "Wǒ gāng gěi jīnglǐ fā le yì fēng yóujiàn .\n我 刚 给 经理 发 了 一 封 邮件 。",
            "Tā gāng gěi kèhù jì le yí fèn bàojià .\n他 刚 给 客户 寄 了 一 份 报价 。",
            "Tā gāng gěi zhǔguǎn bào le yì zhāng zhàngmù .\n她 刚 给 主管 报 了 一 张 账目 。"
        ),
        audioToSpeak = "我刚给经理发了一封邮件。"
    ),

    // 7. Soal 7: Pilihan Gambar (封 -> sepucuk surat)
    Exercise(
        id = "u43_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "封",
        targetPinyin = "fēng",
        targetTranslation = "pucuk surat",
        correctAnswer = "pucuk surat",
        audioToSpeak = "封",
        pictureOptions = listOf(
            PictureOption("u43_s2_p2_opt7_1", "pucuk surat", "", R.drawable.art_edu_notebook, true),
            PictureOption("u43_s2_p2_opt7_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u43_s2_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u43_s2_p2_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (email -> yóujiàn)
    Exercise(
        id = "u43_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "email / surel",
        sentenceWithBlank = "邮件 (________)",
        targetHanzi = "邮件",
        targetPinyin = "yóujiàn",
        correctAnswer = "youjian",
        keyboardKeys = listOf("y", "o", "u", "j", "i", "a", "n", "e", "b", "d", "g", "h"),
        audioToSpeak = "邮件"
    ),

    // 9. Soal 9: Susun Kalimat (Tolong periksa email yang saya kirim.)
    Exercise(
        id = "u43_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong periksa email yang saya kirimkan.",
        targetHanzi = "请 查收 我 发 的 电子 邮件 。",
        targetPinyin = "Qǐng cháshōu wǒ fā de diànzǐ yóujiàn .",
        wordChips = listOf("请:qǐng", "查收:cháshōu", "我:wǒ", "发:fā", "的:de", "电子:diànzǐ", "邮件:yóujiàn", "。:."),
        correctAnswer = "请,查收,我,发,的,电子,邮件,。",
        audioToSpeak = "请查收我发的电子邮件。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Pucuk Surat & Surel)
    Exercise(
        id = "u43_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s2_p2_m10_1", "封", "fēng", "pucuk surat"),
            MatchPairItem("u43_s2_p2_m10_2", "邮件", "yóujiàn", "email"),
            MatchPairItem("u43_s2_p2_m3", "资料", "zīliào", "berkas data"),
            MatchPairItem("u43_s2_p2_m4", "查收", "cháshōu", "periksa terima")
        )
    )
)
