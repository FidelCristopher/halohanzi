package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab60Stage2Part1Exercises = listOf(
    Exercise(
        id = "u60_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "答案",
        targetPinyin = "dá’àn",
        targetTranslation = "jawaban",
        correctAnswer = "jawaban",
        audioToSpeak = "答案",
        pictureOptions = listOf(
            PictureOption("u60_s2_p1_opt1_1", "jawaban", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u60_s2_p1_opt1_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u60_s2_p1_opt1_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u60_s2_p1_opt1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u60_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan periksa kembali apakah jawaban soal ini sudah tepat.",
        targetHanzi = "请 检查 这道 题 的 答案 是否 正确",
        targetPinyin = "Qǐng jiǎnchá zhèdào tí de dá’àn shìfǒu zhèngquè",
        wordChips = listOf("请:Qǐng", "检查:jiǎnchá", "这道:zhèdào", "题:tí", "的:de", "答案:dá’àn", "是否:shìfǒu", "正确:zhèngquè"),
        correctAnswer = "请,检查,这道,题,的,答案,是否,正确",
        audioToSpeak = "请检查这道题的答案是否正确。"
    ),

    Exercise(
        id = "u60_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u60_s2_p1_m3_1", "答案", "dá’àn", "jawaban / solusi"),
            MatchPairItem("u60_s2_p1_m3_2", "回复", "huífù", "membalas pesan"),
            MatchPairItem("u60_s2_p1_m3_3", "邮件", "yóujiàn", "surel / email"),
            MatchPairItem("u60_s2_p1_m3_4", "及时", "jíshí", "tepat waktu")
        )
    ),

    Exercise(
        id = "u60_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jawaban / solusi",
        sentenceWithBlank = "答案 (________)",
        targetHanzi = "答案",
        targetPinyin = "dá’àn",
        correctAnswer = "daan",
        keyboardKeys = listOf("d", "a", "n", "e", "i", "o", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "答案"
    ),

    Exercise(
        id = "u60_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah menerima surel itu, saya langsung membalasnya tepat waktu.",
        targetHanzi = "收到 邮件 后 我 及时 回复 了 对方",
        targetPinyin = "Shōudào yóujiàn hòu wǒ jíshí huífù le duìfāng",
        wordChips = listOf("收到:Shōudào", "邮件:yóujiàn", "后:hòu", "我:wǒ", "及时:jíshí", "回复:huífù", "了:le", "对方:duìfāng"),
        correctAnswer = "收到,邮件,后,我,及时,回复,了,对方",
        illustrationRes = 0,
        audioToSpeak = "收到邮件后，我及时回复了对方。"
    ),

    Exercise(
        id = "u60_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经过 认真 讨论 我们 找到 了 最佳 答案",
        targetPinyin = "Jīngguò rènzhēn tǎolùn wǒmen zhǎodào le zuìjiā dá’àn",
        targetTranslation = "Setelah berdiskusi panjang, akhirnya kami menemukan jawaban terbaik.",
        correctAnswer = "Jīngguò rènzhēn tǎolùn wǒmen zhǎodào le zuìjiā dá’àn\n经过 认真 讨论 我们 找到 了 最佳 答案",
        options = listOf(
            "Jīngguò rènzhēn tǎolùn wǒmen zhǎodào le zuìjiā dá’àn\n经过 认真 讨论 我们 找到 了 最佳 答案",
            "Chéngzuò gāosù lièchē dàjiā dàodá le měilì hǎibiān\n乘坐 高速 列车 大家 到达 了 美丽 海边",
            "Zhōumò xiàwǔ háizi men qù gōngyuán fàng fēngzheng\n周末 下午 孩子 们 去 公园 放 风筝"
        ),
        audioToSpeak = "经过认真讨论，我们找到了最佳答案。"
    ),

    Exercise(
        id = "u60_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "回复",
        targetPinyin = "huífù",
        targetTranslation = "membalas",
        correctAnswer = "membalas",
        audioToSpeak = "回复",
        pictureOptions = listOf(
            PictureOption("u60_s2_p1_opt7_1", "membalas", "", R.drawable.art_work_office, true),
            PictureOption("u60_s2_p1_opt7_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u60_s2_p1_opt7_3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u60_s2_p1_opt7_4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),

    Exercise(
        id = "u60_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membalas",
        sentenceWithBlank = "回复 (________)",
        targetHanzi = "回复",
        targetPinyin = "huífù",
        correctAnswer = "huifu",
        keyboardKeys = listOf("h", "u", "i", "f", "a", "e", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "回复"
    ),

    Exercise(
        id = "u60_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong balas pesan singkat saya begitu kamu melihatnya.",
        targetHanzi = "看到 短信 后 请 尽快 回复 我",
        targetPinyin = "Kàndào duǎnxìn hòu qǐng jǐnkuài huífù wǒ",
        wordChips = listOf("看到:Kàndào", "短信:duǎnxìn", "后:hòu", "请:qǐng", "尽快:jǐnkuài", "回复:huífù", "我:wǒ"),
        correctAnswer = "看到,短信,后,请,尽快,回复,我",
        audioToSpeak = "看到短信后请尽快回复我。"
    ),

    Exercise(
        id = "u60_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u60_s2_p1_m10_1", "答案", "dá’àn", "jawaban"),
            MatchPairItem("u60_s2_p1_m10_2", "回复", "huífù", "membalas"),
            MatchPairItem("u60_s2_p1_m10_3", "短信", "duǎnxìn", "pesan singkat"),
            MatchPairItem("u60_s2_p1_m10_4", "正确", "zhèngquè", "benar tepat")
        )
    )
)

val bab60Stage2Part2Exercises = listOf(
    Exercise(
        id = "u60_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "建议",
        targetPinyin = "jiànyì",
        targetTranslation = "menyarankan",
        correctAnswer = "menyarankan",
        audioToSpeak = "建议",
        pictureOptions = listOf(
            PictureOption("u60_s2_p2_opt1_1", "menyarankan", "", R.drawable.art_person_guru, true),
            PictureOption("u60_s2_p2_opt1_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u60_s2_p2_opt1_3", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u60_s2_p2_opt1_4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u60_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya menyarankan kita berangkat lebih awal agar tidak macet.",
        targetHanzi = "我 建议 大家 提前 出发 避免 堵车",
        targetPinyin = "Wǒ jiànyì dàjiā tíqián chūfā bìmiǎn dǔchē",
        wordChips = listOf("我:Wǒ", "建议:jiànyì", "大家:dàjiā", "提前:tíqián", "出发:chūfā", "避免:bìmiǎn", "堵车:dǔchē"),
        correctAnswer = "我,建议,大家,提前,出发,避免,堵车",
        audioToSpeak = "我建议大家提前出发，避免堵车。"
    ),

    Exercise(
        id = "u60_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u60_s2_p2_m3_1", "建议", "jiànyì", "saran / menyarankan"),
            MatchPairItem("u60_s2_p2_m3_2", "接受", "jiēshòu", "menerima"),
            MatchPairItem("u60_s2_p2_m3_3", "宝贵", "bǎoguì", "sangat berharga"),
            MatchPairItem("u60_s2_p2_m3_4", "邀请", "yāoqǐng", "undangan")
        )
    ),

    Exercise(
        id = "u60_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "saran / menyarankan",
        sentenceWithBlank = "建议 (________)",
        targetHanzi = "建议",
        targetPinyin = "jiànyì",
        correctAnswer = "jianyi",
        keyboardKeys = listOf("j", "i", "a", "n", "y", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "建议"
    ),

    Exercise(
        id = "u60_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dengan rendah hati dia menerima saran berharga dari rekan-rekannya.",
        targetHanzi = "他 虚心 接受 了 同事 的 宝贵 建议",
        targetPinyin = "Tā xūxīn jiēshòu le tóngshì de bǎoguì jiànyì",
        wordChips = listOf("他:Tā", "虚心:xūxīn", "接受:jiēshòu", "了:le", "同事:tóngshì", "的:de", "宝贵:bǎoguì", "建议:jiànyì"),
        correctAnswer = "他,虚心,接受,了,同事,的,宝贵,建议",
        illustrationRes = 0,
        audioToSpeak = "他虚心接受了同事的宝贵建议。"
    ),

    Exercise(
        id = "u60_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 在 会上 提出 的 建议 非常 实用",
        targetPinyin = "Nǐ zài huìshàng tíchū de jiànyì fēicháng shíyòng",
        targetTranslation = "Saran yang kamu ajukan dalam rapat tadi sangat bermanfaat.",
        correctAnswer = "Nǐ zài huìshàng tíchū de jiànyì fēicháng shíyòng\n你 在 会上 提出 的 建议 非常 实用",
        options = listOf(
            "Nǐ zài huìshàng tíchū de jiànyì fēicháng shíyòng\n你 在 会上 提出 的 建议 非常 实用",
            "Tā zài shūdiàn mǎilái de huàcè fēicháng jīngměi\n她 在 书店 买来 的 画册 非常 精美",
            "Tā zài sàichǎng biǎoxiàn de jìshù fēicháng shúliàn\n他 在 赛场 表现 的 技术 非常 熟练"
        ),
        audioToSpeak = "你在会上提出的建议非常实用。"
    ),

    Exercise(
        id = "u60_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "接受",
        targetPinyin = "jiēshòu",
        targetTranslation = "menerima",
        correctAnswer = "menerima",
        audioToSpeak = "接受",
        pictureOptions = listOf(
            PictureOption("u60_s2_p2_opt7_1", "menerima", "", R.drawable.art_two_friends, true),
            PictureOption("u60_s2_p2_opt7_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u60_s2_p2_opt7_3", "tiket", "", R.drawable.art_tour_flight_ticket, false),
            PictureOption("u60_s2_p2_opt7_4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),

    Exercise(
        id = "u60_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menerima",
        sentenceWithBlank = "接受 (________)",
        targetHanzi = "接受",
        targetPinyin = "jiēshòu",
        correctAnswer = "jieshou",
        keyboardKeys = listOf("j", "i", "e", "s", "h", "o", "u", "a", "b", "d", "g", "l"),
        audioToSpeak = "接受"
    ),

    Exercise(
        id = "u60_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia dengan gembira menerima undangan wawancara dari perusahaan itu.",
        targetHanzi = "她 欣然 接受 了 公司 的 面试 邀请",
        targetPinyin = "Tā xīnrán jiēshòu le gōngsī de miànshì yāoqǐng",
        wordChips = listOf("她:Tā", "欣然:xīnrán", "接受:jiēshòu", "了:le", "公司:gōngsī", "的:de", "面试:miànshì", "邀请:yāoqǐng"),
        correctAnswer = "她,欣然,接受,了,公司,的,面试,邀请",
        audioToSpeak = "她欣然接受了公司的面试邀请。"
    ),

    Exercise(
        id = "u60_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u60_s2_p2_m10_1", "答案", "dá’àn", "jawaban"),
            MatchPairItem("u60_s2_p2_m10_2", "回复", "huífù", "membalas"),
            MatchPairItem("u60_s2_p2_m10_3", "建议", "jiànyì", "menyarankan"),
            MatchPairItem("u60_s2_p2_m10_4", "接受", "jiēshòu", "menerima")
        )
    )
)
