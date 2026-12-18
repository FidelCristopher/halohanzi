package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab54Stage1Part1Exercises = listOf(
    Exercise(
        id = "u54_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "必须",
        targetPinyin = "bìxū",
        targetTranslation = "harus wajib",
        correctAnswer = "harus wajib",
        audioToSpeak = "必须",
        pictureOptions = listOf(
            PictureOption("u54_s1_p1_opt1_1", "harus wajib", "", R.drawable.ic_mod_must, true),
            PictureOption("u54_s1_p1_opt1_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u54_s1_p1_opt1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u54_s1_p1_opt1_4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),

    Exercise(
        id = "u54_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Masuk laboratorium kimia harus memakai kacamata pelindung.",
        targetHanzi = "进入 化学 实验室 必须 佩戴 防护 眼镜 。",
        targetPinyin = "Jìnrù huàxué shíyànshì bìxū pèidài fánghù yǎnjìng .",
        wordChips = listOf("进入:Jìnrù", "化学:huàxué", "实验室:shíyànshì", "必须:bìxū", "佩戴:pèidài", "防护:fánghù", "眼镜:yǎnjìng", "。:."),
        correctAnswer = "进入,化学,实验室,必须,佩戴,防护,眼镜,。",
        audioToSpeak = "进入化学实验重地必须严格佩戴专业的防护目镜和实验服。"
    ),

    Exercise(
        id = "u54_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u54_s1_p1_m3_1", "必须", "bìxū", "harus wajib"),
            MatchPairItem("u54_s1_p1_m3_2", "应该", "yīnggāi", "seharusnya"),
            MatchPairItem("u54_s1_p1_m3_3", "环境", "huánjìng", "lingkungan"),
            MatchPairItem("u54_s1_p1_m3_4", "卫生", "wèishēng", "kebersihan")
        )
    ),

    Exercise(
        id = "u54_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "harus / wajib mutlak",
        sentenceWithBlank = "必须 (________)",
        targetHanzi = "必须",
        targetPinyin = "bìxū",
        correctAnswer = "bixu",
        keyboardKeys = listOf("b", "i", "x", "u", "a", "e", "o", "d", "g", "h", "j", "l"),
        audioToSpeak = "必须"
    ),

    Exercise(
        id = "u54_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita semua seharusnya aktif menjaga kebersihan lingkungan umum.",
        targetHanzi = "我们 大家 都 应该 维护 公共 卫生 。",
        targetPinyin = "Wǒmen dàjiā dōu yīnggāi wéihù gōnggòng wèishēng .",
        wordChips = listOf("我们:Wǒmen", "大家:dàjiā", "都:dōu", "应该:yīnggāi", "维护:wéihù", "公共:gōnggòng", "卫生:wèishēng", "。:."),
        correctAnswer = "我们,大家,都,应该,维护,公共,卫生,。",
        illustrationRes = 0,
        audioToSpeak = "作为集体中的一员，我们大家都应该主动维护公共环境卫生。"
    ),

    Exercise(
        id = "u54_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "作为 学生 ， 你 应该 遵守 学校 规定 。",
        targetPinyin = "Zuòwéi xuésheng , nǐ yīnggāi zūnshǒu xuéxiào guīdìng .",
        targetTranslation = "Sebagai pelajar, kamu seharusnya mematuhi peraturan sekolah.",
        correctAnswer = "Zuòwéi xuésheng , nǐ yīnggāi zūnshǒu xuéxiào guīdìng .\n作为 学生 ， 你 应该 遵守 学校 规定 。",
        options = listOf(
            "Zuòwéi xuésheng , nǐ yīnggāi zūnshǒu xuéxiào guīdìng .\n作为 学生 ， 你 应该 遵守 学校 规定 。",
            "Zuòwéi línjū , tā chángcháng cānguān gōngyuán jǐngsè .\n作为 邻居 ， 他 常常 参观 公园 景色 。",
            "Zuòwéi kèrén , tā zhǔnbèi gòumǎi xīnxiān shuǐguǒ .\n作为 客人 ， 她 准备 购买 新鲜 水果 。"
        ),
        audioToSpeak = "作为学生，你应该遵守学校规定。"
    ),

    Exercise(
        id = "u54_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "应该",
        targetPinyin = "yīnggāi",
        targetTranslation = "seharusnya",
        correctAnswer = "seharusnya",
        audioToSpeak = "应该",
        pictureOptions = listOf(
            PictureOption("u54_s1_p1_opt7_1", "seharusnya", "", R.drawable.ic_mod_correct, true),
            PictureOption("u54_s1_p1_opt7_2", "dilarang", "", R.drawable.ic_mod_forbidden, false),
            PictureOption("u54_s1_p1_opt7_3", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u54_s1_p1_opt7_4", "jam", "", R.drawable.art_time_clock, false)
        )
    ),

    Exercise(
        id = "u54_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "seharusnya / sepatutnya",
        sentenceWithBlank = "应该 (________)",
        targetHanzi = "应该",
        targetPinyin = "yīnggāi",
        correctAnswer = "yinggai",
        keyboardKeys = listOf("y", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "应该"
    ),

    Exercise(
        id = "u54_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua peserta ujian harus menyerahkan kertas tepat waktu.",
        targetHanzi = "所有 考生 必须 按时 交卷 。",
        targetPinyin = "Suǒyǒu kǎoshēng bìxū ànshí jiāojuàn .",
        wordChips = listOf("所有:Suǒyǒu", "考生:kǎoshēng", "必须:bìxū", "按时:ànshí", "交卷:jiāojuàn", "。:."),
        correctAnswer = "所有,考生,必须,按时,交卷,。",
        audioToSpeak = "所有考生必须按时交卷。"
    ),

    Exercise(
        id = "u54_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u54_s1_p1_m10_1", "必须", "bìxū", "wajib mutlak"),
            MatchPairItem("u54_s1_p1_m10_2", "应该", "yīnggāi", "sepatutnya"),
            MatchPairItem("u54_s1_p1_m10_3", "遵守", "zūnshǒu", "mematuhi"),
            MatchPairItem("u54_s1_p1_m10_4", "按时", "ànshí", "tepat waktu")
        )
    )
)

val bab54Stage1Part2Exercises = listOf(
    Exercise(
        id = "u54_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "该",
        targetPinyin = "gāi",
        targetTranslation = "sudah waktunya",
        correctAnswer = "sudah waktunya",
        audioToSpeak = "该",
        pictureOptions = listOf(
            PictureOption("u54_s1_p2_opt1_1", "sudah waktunya", "", R.drawable.art_calendar_clock, true),
            PictureOption("u54_s1_p2_opt1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u54_s1_p2_opt1_3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u54_s1_p2_opt1_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u54_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sudah pukul dua belas, kita waktunya pulang makan siang.",
        targetHanzi = "已经 十二点 了 ， 大家 该 回家 吃 午饭 了 。",
        targetPinyin = "Yǐjīng shíèrdiǎn le , dàjiā gāi huíjiā chī wǔfàn le .",
        wordChips = listOf("已经:Yǐjīng", "十二点:shíèrdiǎn", "了:le", "，:,", "大家:dàjiā", "该:gāi", "回家:huíjiā", "吃:chī", "午饭:wǔfàn", "了:le", "。:."),
        correctAnswer = "已经,十二点,了,，,大家,该,回家,吃,午饭,了,。",
        audioToSpeak = "墙上的时钟已经敲响了整整十二下，大家该收拾书包回家吃午饭了。"
    ),

    Exercise(
        id = "u54_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u54_s1_p2_m3_1", "该", "gāi", "sepatutnya / giliran"),
            MatchPairItem("u54_s1_p2_m3_2", "得", "děi", "harus / mesti"),
            MatchPairItem("u54_s1_p2_m3_3", "会议", "huìyì", "rapat pertemuan"),
            MatchPairItem("u54_s1_p2_m3_4", "休息", "xiūxi", "beristirahat")
        )
    ),

    Exercise(
        id = "u54_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sepatutnya / giliran tiba",
        sentenceWithBlank = "该 (________)",
        targetHanzi = "该",
        targetPinyin = "gāi",
        correctAnswer = "gai",
        keyboardKeys = listOf("g", "a", "i", "e", "o", "u", "b", "d", "h", "j", "l", "m"),
        audioToSpeak = "该"
    ),

    Exercise(
        id = "u54_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Besok pagi ada rapat, malam ini saya mesti istirahat awal.",
        targetHanzi = "明天 早上 有 会议 ， 我 今晚 得 早点 休息 。",
        targetPinyin = "Míngtiān zǎoshang yǒu huìyì , wǒ jīnwǎn děi zǎodiǎn xiūxi .",
        wordChips = listOf("明天:Míngtiān", "早上:zǎoshang", "有:yǒu", "会议:huìyì", "，:,", "我:wǒ", "今晚:jīnwǎn", "得:děi", "早点:zǎodiǎn", "休息:xiūxi", "。:."),
        correctAnswer = "明天,早上,有,会议,，,我,今晚,得,早点,休息,。",
        illustrationRes = 0,
        audioToSpeak = "明天清晨有跨洋国际会议，我今晚无论如何都得抓紧早点休息。"
    ),

    Exercise(
        id = "u54_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "火车 快 开 了 ， 我们 得 走 快 一点 。",
        targetPinyin = "Huǒchē kuài kāi le , wǒmen děi zǒu kuài yìdiǎn .",
        targetTranslation = "Kereta segera berangkat, kita mesti berjalan lebih cepat.",
        correctAnswer = "Huǒchē kuài kāi le , wǒmen děi zǒu kuài yìdiǎn .\n火车 快 开 了 ， 我们 得 走 快 一点 。",
        options = listOf(
            "Huǒchē kuài kāi le , wǒmen děi zǒu kuài yìdiǎn .\n火车 快 开 了 ， 我们 得 走 快 一点 。",
            "Tiānqì hěn nuǎnhuo , dàjiā xiǎng qù jiāowài sànbù .\n天气 很 暖和 ， 大家 想 去 郊外 散步 。",
            "Diànyǐng gāng jiéshù , guānzhòng zhèng mànmàn líkāi yǐngyuàn .\n电影 刚 结束 ， 观众 正 慢慢 离开 影院 。"
        ),
        audioToSpeak = "火车快开了，我们得走快一点。"
    ),

    Exercise(
        id = "u54_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "得",
        targetPinyin = "děi",
        targetTranslation = "mesti",
        correctAnswer = "mesti",
        audioToSpeak = "得",
        pictureOptions = listOf(
            PictureOption("u54_s1_p2_opt7_1", "mesti", "", R.drawable.ic_work_clipboard_task, true),
            PictureOption("u54_s1_p2_opt7_2", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u54_s1_p2_opt7_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u54_s1_p2_opt7_4", "nenek", "", R.drawable.art_fam_grandmother, false)
        )
    ),

    Exercise(
        id = "u54_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "harus / mesti (ragam lisan)",
        sentenceWithBlank = "得 (________)",
        targetHanzi = "得",
        targetPinyin = "děi",
        correctAnswer = "dei",
        keyboardKeys = listOf("d", "e", "i", "a", "o", "u", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "得"
    ),

    Exercise(
        id = "u54_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekarang tiba giliran kamu naik panggung berpidato.",
        targetHanzi = "现在 该 你 上台 演讲 了 。",
        targetPinyin = "Xiànzài gāi nǐ shàngtái yǎnjiǎng le .",
        wordChips = listOf("现在:Xiànzài", "该:gāi", "你:nǐ", "上台:shàngtái", "演讲:yǎnjiǎng", "了:le", "。:."),
        correctAnswer = "现在,该,你,上台,演讲,了,。",
        audioToSpeak = "现在该你上台演讲了。"
    ),

    Exercise(
        id = "u54_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u54_s1_p2_m10_1", "必须", "bìxū", "harus wajib"),
            MatchPairItem("u54_s1_p2_m10_2", "应该", "yīnggāi", "seharusnya"),
            MatchPairItem("u54_s1_p2_m10_3", "该", "gāi", "tiba giliran"),
            MatchPairItem("u54_s1_p2_m10_4", "得", "děi", "mesti")
        )
    )
)
