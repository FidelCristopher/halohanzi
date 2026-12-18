package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab61Stage5Part1Exercises = listOf(
    Exercise(
        id = "u61_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学院",
        targetPinyin = "xuéyuàn",
        targetTranslation = "fakultas akademi",
        correctAnswer = "fakultas akademi",
        audioToSpeak = "学院",
        pictureOptions = listOf(
            PictureOption("u61_s5_p1_opt1_1", "fakultas akademi", "", R.drawable.art_edu_school, true),
            PictureOption("u61_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u61_s5_p1_opt1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u61_s5_p1_opt1_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u61_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia belajar seni lukis di fakultas seni rupa ternama.",
        targetHanzi = "她 在 著名 的 艺术 学院 学习 绘画",
        targetPinyin = "Tā zài zhùmíng de yìshù xuéyuàn xuéxí huìhuà",
        wordChips = listOf("她:Tā", "在:zài", "著名:zhùmíng", "的:de", "艺术:yìshù", "学院:xuéyuàn", "学习:xuéxí", "绘画:huìhuà"),
        correctAnswer = "她,在,著名,的,艺术,学院,学习,绘画",
        audioToSpeak = "她在著名的艺术学院学习绘画。"
    ),

    Exercise(
        id = "u61_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u61_s5_p1_m3_1", "学院", "xuéyuàn", "fakultas / akademi"),
            MatchPairItem("u61_s5_p1_m3_2", "研究生", "yánjiūshēng", "mahasiswa pascasarjana"),
            MatchPairItem("u61_s5_p1_m3_3", "艺术", "yìshù", "seni rupa"),
            MatchPairItem("u61_s5_p1_m3_4", "考上", "kǎoshàng", "lulus seleksi masuk")
        )
    ),

    Exercise(
        id = "u61_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "fakultas / akademi",
        sentenceWithBlank = "学院 (________)",
        targetHanzi = "学院",
        targetPinyin = "xuéyuàn",
        correctAnswer = "xueyuan",
        keyboardKeys = listOf("x", "u", "e", "y", "a", "n", "i", "o", "b", "d", "g", "h"),
        audioToSpeak = "学院"
    ),

    Exercise(
        id = "u61_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tahun ini dia berhasil lulus ujian masuk mahasiswa pascasarjana.",
        targetHanzi = "今年 他 顺利 考上 了 研究生",
        targetPinyin = "Jīnnián tā shùnlì kǎoshàng le yánjiūshēng",
        wordChips = listOf("今年:Jīnnián", "他:tā", "顺利:shùnlì", "考上:kǎoshàng", "了:le", "研究生:yánjiūshēng"),
        correctAnswer = "今年,他,顺利,考上,了,研究生",
        illustrationRes = 0,
        audioToSpeak = "今年他顺利考上了研究生。"
    ),

    Exercise(
        id = "u61_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "研究生 们 正在 实验室 做 科研 实验",
        targetPinyin = "Yánjiūshēng men zhèngzài shíyànshì zuò kēyán shíyàn",
        targetTranslation = "Para mahasiswa pascasarjana sedang melakukan eksperimen di laboratorium.",
        correctAnswer = "Yánjiūshēng men zhèngzài shíyànshì zuò kēyán shíyàn\n研究生 们 正在 实验室 做 科研 实验",
        options = listOf(
            "Yánjiūshēng men zhèngzài shíyànshì zuò kēyán shíyàn\n研究生 们 正在 实验室 做 科研 实验",
            "Yùndòngyuán men zhèngzài tǐyùguǎn jǔxíng lánqiú juésài\n运动员 们 正在 体育馆 举行 篮球 决赛",
            "Yóukè men zhèngzài fēngjǐng qū xīnshǎng měilì rìchū\n游客 们 正在 风景 区 欣赏 美丽 日出"
        ),
        audioToSpeak = "研究生们正在实验室做科研实验。"
    ),

    Exercise(
        id = "u61_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "研究生",
        targetPinyin = "yánjiūshēng",
        targetTranslation = "pascasarjana",
        correctAnswer = "pascasarjana",
        audioToSpeak = "研究生",
        pictureOptions = listOf(
            PictureOption("u61_s5_p1_opt7_1", "pascasarjana", "", R.drawable.art_person_murid, true),
            PictureOption("u61_s5_p1_opt7_2", "kantor", "", R.drawable.art_work_office, false),
            PictureOption("u61_s5_p1_opt7_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u61_s5_p1_opt7_4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u61_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mahasiswa pascasarjana",
        sentenceWithBlank = "研究生 (________)",
        targetHanzi = "研究生",
        targetPinyin = "yánjiūshēng",
        correctAnswer = "yanjiusheng",
        keyboardKeys = listOf("y", "a", "n", "j", "i", "u", "s", "h", "e", "g", "o", "b"),
        audioToSpeak = "研究生"
    ),

    Exercise(
        id = "u61_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Fakultas Bahasa Asing memiliki banyak mahasiswa internasional.",
        targetHanzi = "外语 学院 有 很多 国际 留学生",
        targetPinyin = "Wàiyǔ xuéyuàn yǒu hěnduō guójì liúxuéshēng",
        wordChips = listOf("外语:Wàiyǔ", "学院:xuéyuàn", "有:yǒu", "很多:hěnduō", "国际:guójì", "留学生:liúxuéshēng"),
        correctAnswer = "外语,学院,有,很多,国际,留学生",
        audioToSpeak = "外语学院有很多国际留学生。"
    ),

    Exercise(
        id = "u61_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u61_s5_p1_m10_1", "学院", "xuéyuàn", "fakultas akademi"),
            MatchPairItem("u61_s5_p1_m10_2", "研究生", "yánjiūshēng", "pascasarjana"),
            MatchPairItem("u61_s5_p1_m10_3", "实验", "shíyàn", "eksperimen"),
            MatchPairItem("u61_s5_p1_m10_4", "绘画", "huìhuà", "melukis")
        )
    )
)

val bab61Stage5Part2Exercises = listOf(
    Exercise(
        id = "u61_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "院长",
        targetPinyin = "yuànzhǎng",
        targetTranslation = "dekan",
        correctAnswer = "dekan",
        audioToSpeak = "院长",
        pictureOptions = listOf(
            PictureOption("u61_s5_p2_opt1_1", "dekan", "", R.drawable.art_work_gentleman, true),
            PictureOption("u61_s5_p2_opt1_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u61_s5_p2_opt1_3", "tiket", "", R.drawable.art_tour_flight_ticket, false),
            PictureOption("u61_s5_p2_opt1_4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),

    Exercise(
        id = "u61_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dekan menyampaikan pidato penyambutan pada upacara wisuda.",
        targetHanzi = "院长 在 毕业 典礼 上 发表 讲话",
        targetPinyin = "Yuànzhǎng zài bìyè diǎnlǐ shang fābiǎo jiǎnghuà",
        wordChips = listOf("院长:Yuànzhǎng", "在:zài", "毕业:bìyè", "典礼:diǎnlǐ", "上:shang", "发表:fābiǎo", "讲话:jiǎnghuà"),
        correctAnswer = "院长,在,毕业,典礼,上,发表,讲话",
        audioToSpeak = "院长在毕业典礼上发表讲话。"
    ),

    Exercise(
        id = "u61_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u61_s5_p2_m3_1", "院长", "yuànzhǎng", "dekan / kepala institut"),
            MatchPairItem("u61_s5_p2_m3_2", "专业", "zhuānyè", "jurusan / profesional"),
            MatchPairItem("u61_s5_p2_m3_3", "典礼", "diǎnlǐ", "upacara seremoni"),
            MatchPairItem("u61_s5_p2_m3_4", "计算机", "jìsuànjī", "komputer")
        )
    ),

    Exercise(
        id = "u61_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dekan / kepala akademi",
        sentenceWithBlank = "院长 (________)",
        targetHanzi = "院长",
        targetPinyin = "yuànzhǎng",
        correctAnswer = "yuanzhang",
        keyboardKeys = listOf("y", "u", "a", "n", "z", "h", "g", "e", "i", "o", "b", "d"),
        audioToSpeak = "院长"
    ),

    Exercise(
        id = "u61_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jurusan kuliahnya adalah ilmu komputer dan kecerdasan buatan.",
        targetHanzi = "她 在 大学 学 的 专业 是 计算机",
        targetPinyin = "Tā zài dàxué xué de zhuānyè shì jìsuànjī",
        wordChips = listOf("她:Tā", "在:zài", "大学:dàxué", "学:xué", "的:de", "专业:zhuānyè", "是:shì", "计算机:jìsuànjī"),
        correctAnswer = "她,在,大学,学,的,专业,是,计算机",
        illustrationRes = 0,
        audioToSpeak = "她在大学学的专业是计算机。"
    ),

    Exercise(
        id = "u61_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "选择 大学 专业 时 要 结合 个人 兴趣",
        targetPinyin = "Xuǎnzé dàxué zhuānyè shí yào jiéhé gèrén xìngqù",
        targetTranslation = "Saat memilih jurusan kuliah kita harus mempertimbangkan minat sendiri.",
        correctAnswer = "Xuǎnzé dàxué zhuānyè shí yào jiéhé gèrén xìngqù\n选择 大学 专业 时 要 结合 个人 兴趣",
        options = listOf(
            "Xuǎnzé dàxué zhuānyè shí yào jiéhé gèrén xìngqù\n选择 大学 专业 时 要 结合 个人 兴趣",
            "Zhǔnbèi chūguó lǚyóu shí yào tíqián bànlǐ qiānzhèng\n准备 出国 旅游 时 要 提前 办理 签证",
            "Cānjiā tǐyù bǐsài shí yào yángé zūnshǒu guīzé\n参加 体育 比赛 时 要 严格 遵守 规则"
        ),
        audioToSpeak = "选择大学专业时要结合个人兴趣。"
    ),

    Exercise(
        id = "u61_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "专业",
        targetPinyin = "zhuānyè",
        targetTranslation = "jurusan profesional",
        correctAnswer = "jurusan profesional",
        audioToSpeak = "专业",
        pictureOptions = listOf(
            PictureOption("u61_s5_p2_opt7_1", "jurusan profesional", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u61_s5_p2_opt7_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u61_s5_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u61_s5_p2_opt7_4", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u61_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jurusan / profesional",
        sentenceWithBlank = "专业 (________)",
        targetHanzi = "专业",
        targetPinyin = "zhuānyè",
        correctAnswer = "zhuanye",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "y", "e", "i", "o", "b", "d", "g"),
        audioToSpeak = "专业"
    ),

    Exercise(
        id = "u61_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dekan mendorong para mahasiswa agar giat menekuni bidang jurusannya.",
        targetHanzi = "院长 鼓励 同学 们 认真 学好 专业",
        targetPinyin = "Yuànzhǎng gǔlì tóngxué men rènzhēn xuéhǎo zhuānyè",
        wordChips = listOf("院长:Yuànzhǎng", "鼓励:gǔlì", "同学:tóngxué", "们:men", "认真:rènzhēn", "学好:xuéhǎo", "专业:zhuānyè"),
        correctAnswer = "院长,鼓励,同学,们,认真,学好,专业",
        audioToSpeak = "院长鼓励同学们认真学好专业。"
    ),

    Exercise(
        id = "u61_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u61_s5_p2_m10_1", "毕业", "bìyè", "lulus kuliah"),
            MatchPairItem("u61_s5_p2_m10_2", "教授", "jiàoshòu", "profesor"),
            MatchPairItem("u61_s5_p2_m10_3", "院长", "yuànzhǎng", "dekan"),
            MatchPairItem("u61_s5_p2_m10_4", "专业", "zhuānyè", "jurusan")
        )
    )
)
