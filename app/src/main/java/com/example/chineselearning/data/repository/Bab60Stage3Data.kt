package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab60Stage3Part1Exercises = listOf(
    Exercise(
        id = "u60_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "解释",
        targetPinyin = "jiěshì",
        targetTranslation = "menjelaskan",
        correctAnswer = "menjelaskan",
        audioToSpeak = "解释",
        pictureOptions = listOf(
            PictureOption("u60_s3_p1_opt1_1", "menjelaskan", "", R.drawable.art_edu_classroom, true),
            PictureOption("u60_s3_p1_opt1_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u60_s3_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u60_s3_p1_opt1_4", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u60_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong dengarkan saya menjelaskan alasan keterlambatan hari ini.",
        targetHanzi = "请 听 我 解释 今天 迟到 的 原因",
        targetPinyin = "Qǐng tīng wǒ jiěshì jīntiān chídào de yuányīn",
        wordChips = listOf("请:Qǐng", "听:tīng", "我:wǒ", "解释:jiěshì", "今天:jīntiān", "迟到:chídào", "的:de", "原因:yuányīn"),
        correctAnswer = "请,听,我,解释,今天,迟到,的,原因",
        audioToSpeak = "请听我解释今天迟到的原因。"
    ),

    Exercise(
        id = "u60_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u60_s3_p1_m3_1", "解释", "jiěshì", "menjelaskan"),
            MatchPairItem("u60_s3_p1_m3_2", "拒绝", "jùjué", "menolak"),
            MatchPairItem("u60_s3_p1_m3_3", "礼貌", "lǐmào", "sopan santun"),
            MatchPairItem("u60_s3_p1_m3_4", "清楚", "qīngchu", "jelas terang")
        )
    ),

    Exercise(
        id = "u60_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menjelaskan / menafsirkan",
        sentenceWithBlank = "解释 (________)",
        targetHanzi = "解释",
        targetPinyin = "jiěshì",
        correctAnswer = "jieshi",
        keyboardKeys = listOf("j", "i", "e", "s", "h", "a", "o", "u", "b", "d", "g", "l"),
        audioToSpeak = "解释"
    ),

    Exercise(
        id = "u60_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia dengan sopan menolak permintaan yang tidak masuk akal itu.",
        targetHanzi = "她 礼貌 地 拒绝 了 那个 不合理 请求",
        targetPinyin = "Tā lǐmào de jùjué le nàge bùhélǐ qǐngqiú",
        wordChips = listOf("她:Tā", "礼貌:lǐmào", "地:de", "拒绝:jùjué", "了:le", "那个:nàge", "不合理:bùhélǐ", "请求:qǐngqiú"),
        correctAnswer = "她,礼貌,地,拒绝,了,那个,不合理,请求",
        illustrationRes = 0,
        audioToSpeak = "她礼貌地拒绝了那个不合理请求。"
    ),

    Exercise(
        id = "u60_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 把 这个 词语 解释 得 非常 清楚",
        targetPinyin = "Lǎoshī bǎ zhège cíyǔ jiěshì de fēicháng qīngchu",
        targetTranslation = "Guru menjelaskan makna ungkapan ini dengan sangat jelas.",
        correctAnswer = "Lǎoshī bǎ zhège cíyǔ jiěshì de fēicháng qīngchu\n老师 把 这个 词语 解释 得 非常 清楚",
        options = listOf(
            "Lǎoshī bǎ zhège cíyǔ jiěshì de fēicháng qīngchu\n老师 把 这个 词语 解释 得 非常 清楚",
            "Māma bǎ kètīng fángjiān dǎsǎo de fēicháng gānjìng\n妈妈 把 客厅 房间 打扫 得 非常 干净",
            "Chúshī bǎ jīnwǎn fàncài zuò de fēicháng měiwèi\n厨师 把 今晚 饭菜 做 得 非常 美味"
        ),
        audioToSpeak = "老师把这个词语解释得非常清楚。"
    ),

    Exercise(
        id = "u60_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拒绝",
        targetPinyin = "jùjué",
        targetTranslation = "menolak",
        correctAnswer = "menolak",
        audioToSpeak = "拒绝",
        pictureOptions = listOf(
            PictureOption("u60_s3_p1_opt7_1", "menolak", "", R.drawable.art_pos_out, true),
            PictureOption("u60_s3_p1_opt7_2", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u60_s3_p1_opt7_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u60_s3_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u60_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menolak",
        sentenceWithBlank = "拒绝 (________)",
        targetHanzi = "拒绝",
        targetPinyin = "jùjué",
        correctAnswer = "jujue",
        keyboardKeys = listOf("j", "u", "e", "a", "i", "o", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "拒绝"
    ),

    Exercise(
        id = "u60_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Karena jadwal padat dia terpaksa menolak undangan tersebut.",
        targetHanzi = "由于 时间 紧张 他 只好 拒绝 邀请",
        targetPinyin = "Yóuyú shíjiān jǐnzhāng tā zhǐhǎo jùjué yāoqǐng",
        wordChips = listOf("由于:Yóuyú", "时间:shíjiān", "紧张:jǐnzhāng", "他:tā", "只好:zhǐhǎo", "拒绝:jùjué", "邀请:yāoqǐng"),
        correctAnswer = "由于,时间,紧张,他,只好,拒绝,邀请",
        audioToSpeak = "由于时间紧张，他只好拒绝邀请。"
    ),

    Exercise(
        id = "u60_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u60_s3_p1_m10_1", "解释", "jiěshì", "menjelaskan"),
            MatchPairItem("u60_s3_p1_m10_2", "拒绝", "jùjué", "menolak"),
            MatchPairItem("u60_s3_p1_m10_3", "原因", "yuányīn", "penyebab alasan"),
            MatchPairItem("u60_s3_p1_m10_4", "词语", "cíyǔ", "kosakata frasa")
        )
    )
)

val bab60Stage3Part2Exercises = listOf(
    Exercise(
        id = "u60_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "批评",
        targetPinyin = "pīpíng",
        targetTranslation = "mengkritik",
        correctAnswer = "mengkritik",
        audioToSpeak = "批评",
        pictureOptions = listOf(
            PictureOption("u60_s3_p2_opt1_1", "mengkritik", "", R.drawable.art_work_gentleman, true),
            PictureOption("u60_s3_p2_opt1_2", "musik", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u60_s3_p2_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u60_s3_p2_opt1_4", "panas", "", R.drawable.art_weather_hot, false)
        )
    ),

    Exercise(
        id = "u60_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kritik yang membangun membantu kita memperbaiki kekurangan diri.",
        targetHanzi = "善意 的 批评 能 帮助 我们 改正 缺点",
        targetPinyin = "Shànyì de pīpíng néng bāngzhù wǒmen gǎizhèng quēdiǎn",
        wordChips = listOf("善意:Shànyì", "的:de", "批评:pīpíng", "能:néng", "帮助:bāngzhù", "我们:wǒmen", "改正:gǎizhèng", "缺点:quēdiǎn"),
        correctAnswer = "善意,的,批评,能,帮助,我们,改正,缺点",
        audioToSpeak = "善意的批评能帮助我们改正缺点。"
    ),

    Exercise(
        id = "u60_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u60_s3_p2_m3_1", "批评", "pīpíng", "mengkritik / kritik"),
            MatchPairItem("u60_s3_p2_m3_2", "说明", "shuōmíng", "menjelaskan / bukti"),
            MatchPairItem("u60_s3_p2_m3_3", "缺点", "quēdiǎn", "kekurangan"),
            MatchPairItem("u60_s3_p2_m3_4", "情况", "qíngkuàng", "situasi kondisi")
        )
    ),

    Exercise(
        id = "u60_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengkritik",
        sentenceWithBlank = "批评 (________)",
        targetHanzi = "批评",
        targetPinyin = "pīpíng",
        correctAnswer = "piping",
        keyboardKeys = listOf("p", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "批评"
    ),

    Exercise(
        id = "u60_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Fakta ini membuktikan bahwa metode latihan kita sangat efektif.",
        targetHanzi = "这个 事实 说明 我们 的 方法 很 有效",
        targetPinyin = "Zhège shìshí shuōmíng wǒmen de fāngfǎ hěn yǒuxiào",
        wordChips = listOf("这个:Zhège", "事实:shìshí", "说明:shuōmíng", "我们:wǒmen", "的:de", "方法:fāngfǎ", "很:hěn", "有效:yǒuxiào"),
        correctAnswer = "这个,事实,说明,我们,的,方法,很,有效",
        illustrationRes = 0,
        audioToSpeak = "这个事实说明我们的方法很有效。"
    ),

    Exercise(
        id = "u60_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "使用 设备 前 请 仔细 阅读 说明 书",
        targetPinyin = "Shǐyòng shèbèi qián qǐng zǐxì yuèdú shuōmíng shū",
        targetTranslation = "Harap baca buku petunjuk secara teliti sebelum menggunakan alat ini.",
        correctAnswer = "Shǐyòng shèbèi qián qǐng zǐxì yuèdú shuōmíng shū\n使用 设备 前 请 仔细 阅读 说明 书",
        options = listOf(
            "Shǐyòng shèbèi qián qǐng zǐxì yuèdú shuōmíng shū\n使用 设备 前 请 仔细 阅读 说明 书",
            "Jìnrù kǎochǎng qián qǐng ànshí chūshì zhǔnkǎo zhèng\n进入 考场 前 请 按时 出示 准考 证",
            "Líkāi fángjiān qián qǐng jìde guānbì kōngtiáo dēng\n离开 房间 前 请 记得 关闭 空调 灯"
        ),
        audioToSpeak = "使用设备前请仔细阅读说明书。"
    ),

    Exercise(
        id = "u60_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "说明",
        targetPinyin = "shuōmíng",
        targetTranslation = "penjelasan",
        correctAnswer = "penjelasan",
        audioToSpeak = "说明",
        pictureOptions = listOf(
            PictureOption("u60_s3_p2_opt7_1", "penjelasan", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u60_s3_p2_opt7_2", "sekolah", "", R.drawable.art_edu_school, false),
            PictureOption("u60_s3_p2_opt7_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u60_s3_p2_opt7_4", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u60_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menjelaskan / petunjuk",
        sentenceWithBlank = "说明 (________)",
        targetHanzi = "说明",
        targetPinyin = "shuōmíng",
        correctAnswer = "shuoming",
        keyboardKeys = listOf("s", "h", "u", "o", "m", "i", "n", "g", "a", "e", "b", "d"),
        audioToSpeak = "说明"
    ),

    Exercise(
        id = "u60_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong jelaskan kondisi sebenarnya kepada ketua tim.",
        targetHanzi = "请 向 组长 说明 真实 的 情况",
        targetPinyin = "Qǐng xiàng zǔzhǎng shuōmíng zhēnshí de qíngkuàng",
        wordChips = listOf("请:Qǐng", "向:xiàng", "组长:zǔzhǎng", "说明:shuōmíng", "真实:zhēnshí", "的:de", "情况:qíngkuàng"),
        correctAnswer = "请,向,组长,说明,真实,的,情况",
        audioToSpeak = "请向组长说明真实的情况。"
    ),

    Exercise(
        id = "u60_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u60_s3_p2_m10_1", "解释", "jiěshì", "menjelaskan"),
            MatchPairItem("u60_s3_p2_m10_2", "拒绝", "jùjué", "menolak"),
            MatchPairItem("u60_s3_p2_m10_3", "批评", "pīpíng", "mengkritik"),
            MatchPairItem("u60_s3_p2_m10_4", "说明", "shuōmíng", "penjelasan")
        )
    )
)
