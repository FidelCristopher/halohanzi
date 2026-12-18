package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 63: Membaca, Menulis & Literasi Bahasa - STAGE 5
// =========================================================================

val bab63Stage5Part1Exercises = listOf(
    Exercise(
        id = "u63_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "者",
        targetPinyin = "zhě",
        targetTranslation = "pelaku / orang yang",
        correctAnswer = "pelaku / orang yang",
        audioToSpeak = "者",
        pictureOptions = listOf(
            PictureOption("u63_s5_p1_opt1_1", "pelaku / orang yang", "", R.drawable.art_person_murid, true),
            PictureOption("u63_s5_p1_opt1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u63_s5_p1_opt1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u63_s5_p1_opt1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u63_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak pembaca menyukai gaya penulisan buku baru ini.",
        targetHanzi = "许多 读者 都 非常 喜欢 这本 新书 的 风格",
        targetPinyin = "Xǔduō dúzhě dōu fēicháng xǐhuan zhèběn xīnshū de fēnggé",
        wordChips = listOf("许多:Xǔduō", "读者:dúzhě", "都:dōu", "非常:fēicháng", "喜欢:xǐhuan", "这本:zhèběn", "新书:xīnshū", "的:de", "风格:fēnggé"),
        correctAnswer = "许多,读者,都,非常,喜欢,这本,新书,的,风格",
        audioToSpeak = "许多读者都非常喜欢这本新书的风格。"
    ),

    Exercise(
        id = "u63_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u63_s5_p1_m3_1", "者", "zhě", "akhiran pelaku / orang"),
            MatchPairItem("u63_s5_p1_m3_2", "作家", "zuòjiā", "sastrawan / penulis"),
            MatchPairItem("u63_s5_p1_m3_3", "读者", "dúzhě", "pembaca"),
            MatchPairItem("u63_s5_p1_m3_4", "作品", "zuòpǐn", "karya tulis")
        )
    ),

    Exercise(
        id = "u63_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akhiran pelaku / orang",
        sentenceWithBlank = "者 (________)",
        targetHanzi = "者",
        targetPinyin = "zhě",
        correctAnswer = "zhe",
        keyboardKeys = listOf("z", "h", "e", "a", "i", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "者"
    ),

    Exercise(
        id = "u63_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sastrawan terkenal itu menerbitkan sebuah novel sejarah baru.",
        targetHanzi = "那位 著名 作家 出版 了 一部 新 历史 小说",
        targetPinyin = "Nàwèi zhùmíng zuòjiā chūbǎn le yíbù xīn lìshǐ xiǎoshuō",
        wordChips = listOf("那位:Nàwèi", "著名:zhùmíng", "作家:zuòjiā", "出版:chūbǎn", "了:le", "一部:yíbù", "新:xīn", "历史:lìshǐ", "小说:xiǎoshuō"),
        correctAnswer = "那位,著名,作家,出版,了,一部,新,历史,小说",
        illustrationRes = 0,
        audioToSpeak = "那位著名作家出版了一部新历史小说。"
    ),

    Exercise(
        id = "u63_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 从小 的 梦想 就是 成为 一名 优秀 作家 。",
        targetPinyin = "Tā cóngxiǎo de mèngxiǎng jiùshì chéngwéi yìmíng yōuxiù zuòjiā .",
        targetTranslation = "Sejak kecil cita-citanya adalah menjadi penulis ulung.",
        correctAnswer = "Tā cóngxiǎo de mèngxiǎng jiùshì chéngwéi yìmíng yōuxiù zuòjiā .\n他 从小 的 梦想 就是 成为 一名 优秀 作家 。",
        options = listOf(
            "Tā cóngxiǎo de mèngxiǎng jiùshì chéngwéi yìmíng yōuxiù zuòjiā .\n他 从小 的 梦想 就是 成为 一名 优秀 作家 。",
            "Tā cóngxiǎo de xíguàn jiùshì měitiān zǎoqǐ duànliàn shēntǐ .\n他 从小 的 习惯 就是 每天 早起 锻炼 身体 。",
            "Tā cóngxiǎo de àihào jiùshì zhōumò shōují lìshǐ yóupiào .\n他 从小 的 爱好 就是 周末 收集 历史 邮票 。"
        ),
        audioToSpeak = "他从小的梦想就是成为一名优秀作家。"
    ),

    Exercise(
        id = "u63_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "作家",
        targetPinyin = "zuòjiā",
        targetTranslation = "sastrawan / penulis",
        correctAnswer = "sastrawan / penulis",
        audioToSpeak = "作家",
        pictureOptions = listOf(
            PictureOption("u63_s5_p1_opt7_1", "sastrawan / penulis", "", R.drawable.art_work_gentleman, true),
            PictureOption("u63_s5_p1_opt7_2", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u63_s5_p1_opt7_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u63_s5_p1_opt7_4", "piala", "", R.drawable.art_trophy_celebration, false)
        )
    ),

    Exercise(
        id = "u63_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sastrawan / penulis",
        sentenceWithBlank = "作家 (________)",
        targetHanzi = "作家",
        targetPinyin = "zuòjiā",
        correctAnswer = "zuojia",
        keyboardKeys = listOf("z", "u", "o", "j", "i", "a", "e", "b", "d", "g", "h", "l"),
        audioToSpeak = "作家"
    ),

    Exercise(
        id = "u63_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap sukarelawan bekerja dengan penuh semangat dan tulus.",
        targetHanzi = "每位 志愿者 都 满怀 热情 地 帮助 大家",
        targetPinyin = "Měiwèi zhìyuànzhě dōu mǎnhuái rèqíng de bāngzhù dàjiā",
        wordChips = listOf("每位:Měiwèi", "志愿者:zhìyuànzhě", "都:dōu", "满怀:mǎnhuái", "热情:rèqíng", "地:de", "帮助:bāngzhù", "大家:dàjiā"),
        correctAnswer = "每位,志愿者,都,满怀,热情,地,帮助,大家",
        audioToSpeak = "每位志愿者都满怀热情地帮助大家。"
    ),

    Exercise(
        id = "u63_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u63_s5_p1_m10_1", "者", "zhě", "pelaku / orang"),
            MatchPairItem("u63_s5_p1_m10_2", "作家", "zuòjiā", "sastrawan / penulis"),
            MatchPairItem("u63_s5_p1_m10_3", "出版", "chūbǎn", "menerbitkan"),
            MatchPairItem("u63_s5_p1_m10_4", "志愿者", "zhìyuànzhě", "sukarelawan")
        )
    )
)

val bab63Stage5Part2Exercises = listOf(
    Exercise(
        id = "u63_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "作文",
        targetPinyin = "zuòwén",
        targetTranslation = "karangan / menulis esai",
        correctAnswer = "karangan / menulis esai",
        audioToSpeak = "作文",
        pictureOptions = listOf(
            PictureOption("u63_s5_p2_opt1_1", "karangan / menulis esai", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u63_s5_p2_opt1_2", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u63_s5_p2_opt1_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u63_s5_p2_opt1_4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u63_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Karangan Mandarinnya mendapat pujian hangat dari guru.",
        targetHanzi = "她 写 的 中文 作文 得到 了 老师 表扬",
        targetPinyin = "Tā xiě de Zhōngwén zuòwén dédào le lǎoshī biǎoyáng",
        wordChips = listOf("她:Tā", "写:xiě", "的:de", "中文:Zhōngwén", "作文:zuòwén", "得到:dédào", "了:le", "老师:lǎoshī", "表扬:biǎoyáng"),
        correctAnswer = "她,写,的,中文,作文,得到,了,老师,表扬",
        audioToSpeak = "她写的中文作文得到了老师表扬。"
    ),

    Exercise(
        id = "u63_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u63_s5_p2_m3_1", "作文", "zuòwén", "karangan / esai"),
            MatchPairItem("u63_s5_p2_m3_2", "作者", "zuòzhě", "pengarang / penulis"),
            MatchPairItem("u63_s5_p2_m3_3", "表扬", "biǎoyáng", "pujian / memuji"),
            MatchPairItem("u63_s5_p2_m3_4", "签名", "qiānmíng", "tanda tangan")
        )
    ),

    Exercise(
        id = "u63_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "karangan / menulis esai",
        sentenceWithBlank = "作文 (________)",
        targetHanzi = "作文",
        targetPinyin = "zuòwén",
        correctAnswer = "zuowen",
        keyboardKeys = listOf("z", "u", "o", "w", "e", "n", "a", "i", "b", "d", "g", "h"),
        audioToSpeak = "作文"
    ),

    Exercise(
        id = "u63_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di sampul buku tertulis jelas nama pengarang buku ini.",
        targetHanzi = "书 的 封面 上 清楚 地 写着 作者 姓名",
        targetPinyin = "Shū de fēngmiàn shang qīngchu de xiězhe zuòzhě xìngmíng",
        wordChips = listOf("书:Shū", "的:de", "封面:fēngmiàn", "上:shang", "清楚:qīngchu", "地:de", "写着:xiězhe", "作者:zuòzhě", "姓名:xìngmíng"),
        correctAnswer = "书,的,封面,上,清楚,地,写着,作者,姓名",
        illustrationRes = 0,
        audioToSpeak = "书的封面上清楚地写着作者姓名。"
    ),

    Exercise(
        id = "u63_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这篇 文章 的 作者 表达 了 深刻 的 看法 。",
        targetPinyin = "Zhèpiān wénzhāng de zuòzhě biǎodá le shēnkè de kànfǎ .",
        targetTranslation = "Pengarang artikel ini menyampaikan pandangan yang sangat mendalam.",
        correctAnswer = "Zhèpiān wénzhāng de zuòzhě biǎodá le shēnkè de kànfǎ .\n这篇 文章 的 作者 表达 了 深刻 的 看法 。",
        options = listOf(
            "Zhèpiān wénzhāng de zuòzhě biǎodá le shēnkè de kànfǎ .\n这篇 文章 的 作者 表达 了 深刻 的 看法 。",
            "Nàsuǒ xuéxiào de xiàozhǎng xuānbù le zhòngyào de juédìng .\n那所 学校 的 校长 宣布 了 重要 的 决定 。",
            "Zhèwèi cāntīng de chúshī tuīchū le xīnxiān de càipǐn .\n这位 餐厅 的 厨师 推出 了 新鲜 的 菜品 。"
        ),
        audioToSpeak = "这篇文章的作者表达了深刻的看法。"
    ),

    Exercise(
        id = "u63_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "作者",
        targetPinyin = "zuòzhě",
        targetTranslation = "pengarang / penulis",
        correctAnswer = "pengarang / penulis",
        audioToSpeak = "作者",
        pictureOptions = listOf(
            PictureOption("u63_s5_p2_opt7_1", "pengarang / penulis", "", R.drawable.art_person_guru, true),
            PictureOption("u63_s5_p2_opt7_2", "wajah", "", R.drawable.art_body_face, false),
            PictureOption("u63_s5_p2_opt7_3", "dua teman", "", R.drawable.art_two_friends, false),
            PictureOption("u63_s5_p2_opt7_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u63_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pengarang / penulis",
        sentenceWithBlank = "作者 (________)",
        targetHanzi = "作者",
        targetPinyin = "zuòzhě",
        correctAnswer = "zuozhe",
        keyboardKeys = listOf("z", "u", "o", "h", "e", "a", "i", "b", "d", "g", "j", "l"),
        audioToSpeak = "作者"
    ),

    Exercise(
        id = "u63_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ujian minggu ini mengharuskan menulis satu karangan pendek.",
        targetHanzi = "本周 的 考试 要求 写 一篇 中文 作文",
        targetPinyin = "Běnzhōu de kǎoshì yāoqiú xiě yìpiān Zhōngwén zuòwén",
        wordChips = listOf("本周:Běnzhōu", "的:de", "考试:kǎoshì", "要求:yāoqiú", "写:xiě", "一篇:yìpiān", "中文:Zhōngwén", "作文:zuòwén"),
        correctAnswer = "本周,的,考试,要求,写,一篇,中文,作文",
        audioToSpeak = "本周的考试要求写一篇中文作文。"
    ),

    Exercise(
        id = "u63_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u63_s5_p2_m10_1", "者", "zhě", "pelaku / orang"),
            MatchPairItem("u63_s5_p2_m10_2", "作家", "zuòjiā", "sastrawan / penulis"),
            MatchPairItem("u63_s5_p2_m10_3", "作文", "zuòwén", "karangan / esai"),
            MatchPairItem("u63_s5_p2_m10_4", "作者", "zuòzhě", "pengarang / penulis")
        )
    )
)
